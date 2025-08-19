package org.dromara.iot.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.iot.domain.vo.ArtifactsRecordsVo;
import org.dromara.iot.domain.bo.ArtifactsRecordsBo;
import org.dromara.iot.service.IArtifactsRecordsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 下载记录
 * 前端访问路由地址为:/iot/artifacts/records
 *
 * @author Polaris
 * @date 2025-08-19
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/artifacts/records")
public class ArtifactsRecordsController extends BaseController {

    private final IArtifactsRecordsService artifactsRecordsService;

    /**
     * 查询下载记录列表
     */
    @SaCheckPermission("iot:records:list")
    @GetMapping("/list")
    public TableDataInfo<ArtifactsRecordsVo> list(ArtifactsRecordsBo bo, PageQuery pageQuery) {
        return artifactsRecordsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出下载记录列表
     */
    @SaCheckPermission("iot:records:export")
    @Log(title = "下载记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ArtifactsRecordsBo bo, HttpServletResponse response) {
        List<ArtifactsRecordsVo> list = artifactsRecordsService.queryList(bo);
        ExcelUtil.exportExcel(list, "下载记录", ArtifactsRecordsVo.class, response);
    }

    /**
     * 获取下载记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("iot:records:query")
    @GetMapping("/{id}")
    public R<ArtifactsRecordsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(artifactsRecordsService.queryById(id));
    }

    /**
     * 新增下载记录
     */
    @SaCheckPermission("iot:records:add")
    @Log(title = "下载记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ArtifactsRecordsBo bo) {
        return toAjax(artifactsRecordsService.insertByBo(bo));
    }

    /**
     * 修改下载记录
     */
    @SaCheckPermission("iot:records:edit")
    @Log(title = "下载记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ArtifactsRecordsBo bo) {
        return toAjax(artifactsRecordsService.updateByBo(bo));
    }

    /**
     * 删除下载记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("iot:records:remove")
    @Log(title = "下载记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(artifactsRecordsService.deleteWithValidByIds(List.of(ids), true));
    }
}

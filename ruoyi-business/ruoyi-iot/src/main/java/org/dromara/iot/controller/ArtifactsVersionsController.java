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
import org.dromara.iot.domain.vo.ArtifactsVersionsVo;
import org.dromara.iot.domain.bo.ArtifactsVersionsBo;
import org.dromara.iot.service.IArtifactsVersionsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 软件软件版本
 * 前端访问路由地址为:/iot/artifacts/versions
 *
 * @author Polaris
 * @date 2025-08-19
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/artifacts/versions")
public class ArtifactsVersionsController extends BaseController {

    private final IArtifactsVersionsService artifactsVersionsService;

    /**
     * 查询软件软件版本列表
     */
    @SaCheckPermission("iot:versions:list")
    @GetMapping("/list")
    public TableDataInfo<ArtifactsVersionsVo> list(ArtifactsVersionsBo bo, PageQuery pageQuery) {
        return artifactsVersionsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出软件软件版本列表
     */
    @SaCheckPermission("iot:versions:export")
    @Log(title = "软件软件版本", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ArtifactsVersionsBo bo, HttpServletResponse response) {
        List<ArtifactsVersionsVo> list = artifactsVersionsService.queryList(bo);
        ExcelUtil.exportExcel(list, "软件软件版本", ArtifactsVersionsVo.class, response);
    }

    /**
     * 获取软件软件版本详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("iot:versions:query")
    @GetMapping("/{id}")
    public R<ArtifactsVersionsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(artifactsVersionsService.queryById(id));
    }

    /**
     * 新增软件软件版本
     */
    @SaCheckPermission("iot:versions:add")
    @Log(title = "软件软件版本", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ArtifactsVersionsBo bo) {
        return toAjax(artifactsVersionsService.insertByBo(bo));
    }

    /**
     * 修改软件软件版本
     */
    @SaCheckPermission("iot:versions:edit")
    @Log(title = "软件软件版本", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ArtifactsVersionsBo bo) {
        return toAjax(artifactsVersionsService.updateByBo(bo));
    }

    /**
     * 删除软件软件版本
     *
     * @param ids 主键串
     */
    @SaCheckPermission("iot:versions:remove")
    @Log(title = "软件软件版本", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(artifactsVersionsService.deleteWithValidByIds(List.of(ids), true));
    }
}

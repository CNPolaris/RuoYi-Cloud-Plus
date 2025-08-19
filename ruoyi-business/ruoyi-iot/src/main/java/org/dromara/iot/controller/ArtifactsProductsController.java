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
import org.dromara.iot.domain.vo.ArtifactsProductsVo;
import org.dromara.iot.domain.bo.ArtifactsProductsBo;
import org.dromara.iot.service.IArtifactsProductsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 软件产品
 * 前端访问路由地址为:/iot/artifacts/products
 *
 * @author Polaris
 * @date 2025-08-19
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/artifacts/products")
public class ArtifactsProductsController extends BaseController {

    private final IArtifactsProductsService artifactsProductsService;

    /**
     * 查询软件产品列表
     */
    @SaCheckPermission("iot:products:list")
    @GetMapping("/list")
    public TableDataInfo<ArtifactsProductsVo> list(ArtifactsProductsBo bo, PageQuery pageQuery) {
        return artifactsProductsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出软件产品列表
     */
    @SaCheckPermission("iot:products:export")
    @Log(title = "软件产品", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ArtifactsProductsBo bo, HttpServletResponse response) {
        List<ArtifactsProductsVo> list = artifactsProductsService.queryList(bo);
        ExcelUtil.exportExcel(list, "软件产品", ArtifactsProductsVo.class, response);
    }

    /**
     * 获取软件产品详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("iot:products:query")
    @GetMapping("/{id}")
    public R<ArtifactsProductsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(artifactsProductsService.queryById(id));
    }

    /**
     * 新增软件产品
     */
    @SaCheckPermission("iot:products:add")
    @Log(title = "软件产品", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ArtifactsProductsBo bo) {
        return toAjax(artifactsProductsService.insertByBo(bo));
    }

    /**
     * 修改软件产品
     */
    @SaCheckPermission("iot:products:edit")
    @Log(title = "软件产品", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ArtifactsProductsBo bo) {
        return toAjax(artifactsProductsService.updateByBo(bo));
    }

    /**
     * 删除软件产品
     *
     * @param ids 主键串
     */
    @SaCheckPermission("iot:products:remove")
    @Log(title = "软件产品", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(artifactsProductsService.deleteWithValidByIds(List.of(ids), true));
    }
}

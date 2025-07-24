package org.dromara.iot.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaCheckRole;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.core.constant.TenantConstants;
import org.dromara.iot.domain.vo.IotModelVo;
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
import org.dromara.iot.domain.bo.IotModelBo;
import org.dromara.iot.service.IIotModelService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 载具型号
 * 前端访问路由地址为:/iot/model
 *
 * @author Polaris
 * @date 2025-07-23
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/model")
public class IotModelController extends BaseController {

    private final IIotModelService iotModelService;

    /**
     * 查询载具型号列表
     */
    @SaCheckPermission("iot:model:list")
    @GetMapping("/list")
    public TableDataInfo<IotModelVo> list(IotModelBo bo, PageQuery pageQuery) {
        return iotModelService.queryPageList(bo, pageQuery);
    }

    @SaCheckPermission("iot:model:list")
    @GetMapping("/selectList")
    public R<List<IotModelVo>> selectList() {
        return R.ok(iotModelService.selectList());
    }

    /**
     * 导出载具型号列表
     */
    @SaCheckRole(TenantConstants.SUPER_ADMIN_ROLE_KEY)
    @SaCheckPermission("iot:model:export")
    @Log(title = "载具型号", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IotModelBo bo, HttpServletResponse response) {
        List<IotModelVo> list = iotModelService.queryList(bo);
        ExcelUtil.exportExcel(list, "载具型号", IotModelVo.class, response);
    }

    /**
     * 获取载具型号详细信息
     *
     * @param id 主键
     */
    @SaCheckRole(TenantConstants.SUPER_ADMIN_ROLE_KEY)
    @SaCheckPermission("iot:model:query")
    @GetMapping("/{id}")
    public R<IotModelVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(iotModelService.queryById(id));
    }

    /**
     * 新增载具型号
     */
    @SaCheckRole(TenantConstants.SUPER_ADMIN_ROLE_KEY)
    @SaCheckPermission("iot:model:add")
    @Log(title = "载具型号", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated @RequestBody IotModelBo bo) {
        return toAjax(iotModelService.insertByBo(bo));
    }

    /**
     * 修改载具型号
     */
    @SaCheckRole(TenantConstants.SUPER_ADMIN_ROLE_KEY)
    @SaCheckPermission("iot:model:edit")
    @Log(title = "载具型号", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IotModelBo bo) {
        return toAjax(iotModelService.updateByBo(bo));
    }

    /**
     * 删除载具型号
     *
     * @param ids 主键串
     */
    @SaCheckRole(TenantConstants.SUPER_ADMIN_ROLE_KEY)
    @SaCheckPermission("iot:model:remove")
    @Log(title = "载具型号", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(iotModelService.deleteWithValidByIds(List.of(ids), true));
    }

    @SaCheckRole(TenantConstants.SUPER_ADMIN_ROLE_KEY)
    @SaCheckPermission("iot:model:edit")
    @Log(title = "型号管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/changeStatus")
    public R<Void> changeStatus(@RequestBody IotModelBo bo) {
        return toAjax(iotModelService.updateModelStatus(bo.getId(), bo.getStatus()));
    }
}

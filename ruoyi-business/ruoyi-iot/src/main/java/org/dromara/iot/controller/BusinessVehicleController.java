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
import org.dromara.iot.domain.vo.BusinessVehicleVo;
import org.dromara.iot.domain.bo.BusinessVehicleBo;
import org.dromara.iot.service.IBusinessVehicleService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 载具管理
 * 前端访问路由地址为:/business/vehicle
 *
 * @author Polaris
 * @date 2025-07-23
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/vehicle")
public class BusinessVehicleController extends BaseController {

    private final IBusinessVehicleService businessVehicleService;

    /**
     * 查询载具管理列表
     */
    @SaCheckPermission("business:vehicle:list")
    @GetMapping("/list")
    public TableDataInfo<BusinessVehicleVo> list(BusinessVehicleBo bo, PageQuery pageQuery) {
        return businessVehicleService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出载具管理列表
     */
    @SaCheckPermission("business:vehicle:export")
    @Log(title = "载具管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BusinessVehicleBo bo, HttpServletResponse response) {
        List<BusinessVehicleVo> list = businessVehicleService.queryList(bo);
        ExcelUtil.exportExcel(list, "载具管理", BusinessVehicleVo.class, response);
    }

    /**
     * 获取载具管理详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("business:vehicle:query")
    @GetMapping("/{id}")
    public R<BusinessVehicleVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(businessVehicleService.queryById(id));
    }

    /**
     * 新增载具管理
     */
    @SaCheckPermission("business:vehicle:add")
    @Log(title = "载具管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BusinessVehicleBo bo) {
        return toAjax(businessVehicleService.insertByBo(bo));
    }

    /**
     * 修改载具管理
     */
    @SaCheckPermission("business:vehicle:edit")
    @Log(title = "载具管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BusinessVehicleBo bo) {
        return toAjax(businessVehicleService.updateByBo(bo));
    }

    /**
     * 删除载具管理
     *
     * @param ids 主键串
     */
    @SaCheckPermission("business:vehicle:remove")
    @Log(title = "载具管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(businessVehicleService.deleteWithValidByIds(List.of(ids), true));
    }
}

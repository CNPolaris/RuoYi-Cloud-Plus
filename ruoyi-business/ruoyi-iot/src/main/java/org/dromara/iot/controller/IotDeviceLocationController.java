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
import org.dromara.iot.service.IIotDeviceLocationService;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.iot.domain.vo.IotDeviceLocationVo;
import org.dromara.iot.domain.bo.IotDeviceLocationBo;
/**
 * 历史轨迹
 * 前端访问路由地址为:/iot/deviceLocation
 *
 * @author Polaris
 * @date 2025-08-06
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/deviceLocation")
public class IotDeviceLocationController extends BaseController {

    private final IIotDeviceLocationService iotDeviceLocationService;

    /**
     * 查询历史轨迹列表
     */
    @SaCheckPermission("iot:deviceLocation:list")
    @GetMapping("/list")
    public TableDataInfo<IotDeviceLocationVo> list(IotDeviceLocationBo bo, PageQuery pageQuery) {
        return iotDeviceLocationService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出历史轨迹列表
     */
    @SaCheckPermission("iot:deviceLocation:export")
    @Log(title = "历史轨迹", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IotDeviceLocationBo bo, HttpServletResponse response) {
        List<IotDeviceLocationVo> list = iotDeviceLocationService.queryList(bo);
        ExcelUtil.exportExcel(list, "历史轨迹", IotDeviceLocationVo.class, response);
    }

    /**
     * 获取历史轨迹详细信息
     *
     * @param locationId 主键
     */
    @SaCheckPermission("iot:deviceLocation:query")
    @GetMapping("/{locationId}")
    public R<IotDeviceLocationVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("locationId") Long locationId) {
        return R.ok(iotDeviceLocationService.queryById(locationId));
    }

    /**
     * 新增历史轨迹
     */
    @SaCheckPermission("iot:deviceLocation:add")
    @Log(title = "历史轨迹", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IotDeviceLocationBo bo) {
        return toAjax(iotDeviceLocationService.insertByBo(bo));
    }

    /**
     * 修改历史轨迹
     */
    @SaCheckPermission("iot:deviceLocation:edit")
    @Log(title = "历史轨迹", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IotDeviceLocationBo bo) {
        return toAjax(iotDeviceLocationService.updateByBo(bo));
    }

    /**
     * 删除历史轨迹
     *
     * @param locationIds 主键串
     */
    @SaCheckPermission("iot:deviceLocation:remove")
    @Log(title = "历史轨迹", businessType = BusinessType.DELETE)
    @DeleteMapping("/{locationIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("locationIds") Long[] locationIds) {
        return toAjax(iotDeviceLocationService.deleteWithValidByIds(List.of(locationIds), true));
    }
}

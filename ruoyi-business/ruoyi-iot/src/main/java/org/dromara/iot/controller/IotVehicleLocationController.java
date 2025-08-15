package org.dromara.iot.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.iot.domain.bo.LocationHistoryBo;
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
import org.dromara.iot.domain.vo.IotVehicleLocationVo;
import org.dromara.iot.domain.bo.IotVehicleLocationBo;
import org.dromara.iot.service.IIotVehicleLocationService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 历史轨迹
 * 前端访问路由地址为:/iot/vehicleLocation
 *
 * @author Polaris
 * @date 2025-08-06
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/vehicleLocation")
public class IotVehicleLocationController extends BaseController {

    private final IIotVehicleLocationService iotVehicleLocationService;

    /**
     * 查询历史轨迹列表
     */
    @SaCheckPermission("iot:vehicleLocation:list")
    @GetMapping("/list")
    public TableDataInfo<IotVehicleLocationVo> list(IotVehicleLocationBo bo, PageQuery pageQuery) {
        return iotVehicleLocationService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出历史轨迹列表
     */
    @SaCheckPermission("iot:vehicleLocation:export")
    @Log(title = "历史轨迹", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IotVehicleLocationBo bo, HttpServletResponse response) {
        List<IotVehicleLocationVo> list = iotVehicleLocationService.queryList(bo);
        ExcelUtil.exportExcel(list, "历史轨迹", IotVehicleLocationVo.class, response);
    }

    /**
     * 获取历史轨迹详细信息
     *
     * @param locationId 主键
     */
    @SaCheckPermission("iot:vehicleLocation:query")
    @GetMapping("/{locationId}")
    public R<IotVehicleLocationVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("locationId") Long locationId) {
        return R.ok(iotVehicleLocationService.queryById(locationId));
    }

    /**
     * 新增历史轨迹
     */
    @SaCheckPermission("iot:vehicleLocation:add")
    @Log(title = "历史轨迹", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IotVehicleLocationBo bo) {
        return toAjax(iotVehicleLocationService.insertByBo(bo));
    }

    /**
     * 修改历史轨迹
     */
    @SaCheckPermission("iot:vehicleLocation:edit")
    @Log(title = "历史轨迹", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IotVehicleLocationBo bo) {
        return toAjax(iotVehicleLocationService.updateByBo(bo));
    }

    /**
     * 删除历史轨迹
     *
     * @param locationIds 主键串
     */
    @SaCheckPermission("iot:vehicleLocation:remove")
    @Log(title = "历史轨迹", businessType = BusinessType.DELETE)
    @DeleteMapping("/{locationIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("locationIds") Long[] locationIds) {
        return toAjax(iotVehicleLocationService.deleteWithValidByIds(List.of(locationIds), true));
    }

    /**
     * 获取时间片内的轨迹总数
     * @param locationHistoryBo
     * @return
     */
    @SaCheckPermission("iot:vehicleLocation:list")
    @GetMapping("/segment/count")
    public R<Long> getLocationCountSegment(LocationHistoryBo locationHistoryBo) {

        Long count = iotVehicleLocationService.selectLocationCount(locationHistoryBo);
        return R.ok("count", count);
    }

    /**
     * 获取制定时间片段内的轨迹
     * @param locationHistoryBo
     * @return
     */
    @SaCheckPermission("iot:vehicleLocation:list")
    @GetMapping("/segment")
    public R<List<IotVehicleLocationVo>> getLocationSegment(LocationHistoryBo locationHistoryBo) {
        return R.ok(iotVehicleLocationService.selectLocationList(locationHistoryBo));
    }
}

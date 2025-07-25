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
import org.dromara.iot.domain.vo.IotBrokerVo;
import org.dromara.iot.domain.bo.IotBrokerBo;
import org.dromara.iot.service.IIotBrokerService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * MQTTBroker
 * 前端访问路由地址为:/iot/broker
 *
 * @author Polaris
 * @date 2025-07-25
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/broker")
public class IotBrokerController extends BaseController {

    private final IIotBrokerService iotBrokerService;

    /**
     * 查询MQTTBroker列表
     */
    @SaCheckPermission("iot:broker:list")
    @GetMapping("/list")
    public TableDataInfo<IotBrokerVo> list(IotBrokerBo bo, PageQuery pageQuery) {
        return iotBrokerService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出MQTTBroker列表
     */
    @SaCheckPermission("iot:broker:export")
    @Log(title = "MQTTBroker", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IotBrokerBo bo, HttpServletResponse response) {
        List<IotBrokerVo> list = iotBrokerService.queryList(bo);
        ExcelUtil.exportExcel(list, "MQTTBroker", IotBrokerVo.class, response);
    }

    /**
     * 获取MQTTBroker详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("iot:broker:query")
    @GetMapping("/{id}")
    public R<IotBrokerVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(iotBrokerService.queryById(id));
    }

    /**
     * 新增MQTTBroker
     */
    @SaCheckPermission("iot:broker:add")
    @Log(title = "MQTTBroker", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IotBrokerBo bo) {
        return toAjax(iotBrokerService.insertByBo(bo));
    }

    /**
     * 修改MQTTBroker
     */
    @SaCheckPermission("iot:broker:edit")
    @Log(title = "MQTTBroker", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IotBrokerBo bo) {
        return toAjax(iotBrokerService.updateByBo(bo));
    }

    /**
     * 删除MQTTBroker
     *
     * @param ids 主键串
     */
    @SaCheckPermission("iot:broker:remove")
    @Log(title = "MQTTBroker", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(iotBrokerService.deleteWithValidByIds(List.of(ids), true));
    }
}

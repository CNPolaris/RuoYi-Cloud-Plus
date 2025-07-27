package org.dromara.broker.controller;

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
import org.dromara.broker.domain.vo.IotBrokerLogVo;
import org.dromara.broker.domain.bo.IotBrokerLogBo;
import org.dromara.broker.service.IIotBrokerLogService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * Broker日志
 * 前端访问路由地址为:/iot/event
 *
 * @author Polaris
 * @date 2025-07-27
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/event")
public class IotBrokerLogController extends BaseController {

    private final IIotBrokerLogService iotBrokerLogService;

    /**
     * 查询Broker日志列表
     */
    @SaCheckPermission("iot:event:list")
    @GetMapping("/list")
    public TableDataInfo<IotBrokerLogVo> list(IotBrokerLogBo bo, PageQuery pageQuery) {
        return iotBrokerLogService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出Broker日志列表
     */
    @SaCheckPermission("iot:event:export")
    @Log(title = "Broker日志", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IotBrokerLogBo bo, HttpServletResponse response) {
        List<IotBrokerLogVo> list = iotBrokerLogService.queryList(bo);
        ExcelUtil.exportExcel(list, "Broker日志", IotBrokerLogVo.class, response);
    }

    /**
     * 获取Broker日志详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("iot:event:query")
    @GetMapping("/{id}")
    public R<IotBrokerLogVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(iotBrokerLogService.queryById(id));
    }

    /**
     * 新增Broker日志
     */
    @Log(title = "Broker日志", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IotBrokerLogBo bo) {
        return toAjax(iotBrokerLogService.insertByBo(bo));
    }

    /**
     * 修改Broker日志
     */
    @SaCheckPermission("iot:event:edit")
    @Log(title = "Broker日志", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IotBrokerLogBo bo) {
        return toAjax(iotBrokerLogService.updateByBo(bo));
    }

    /**
     * 删除Broker日志
     *
     * @param ids 主键串
     */
    @SaCheckPermission("iot:event:remove")
    @Log(title = "Broker日志", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(iotBrokerLogService.deleteWithValidByIds(List.of(ids), true));
    }
}

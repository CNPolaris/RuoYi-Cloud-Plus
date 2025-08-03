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
import org.dromara.broker.domain.vo.IotBrokerMsgVo;
import org.dromara.broker.domain.bo.IotBrokerMsgBo;
import org.dromara.broker.service.IIotBrokerMsgService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 数据中心
 * 前端访问路由地址为:/iot/brokerMsg
 *
 * @author Poalris
 * @date 2025-08-03
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/brokerMsg")
public class IotBrokerMsgController extends BaseController {

    private final IIotBrokerMsgService iotBrokerMsgService;

    /**
     * 查询数据中心列表
     */
    @SaCheckPermission("iot:brokerMsg:list")
    @GetMapping("/list")
    public TableDataInfo<IotBrokerMsgVo> list(IotBrokerMsgBo bo, PageQuery pageQuery) {
        return iotBrokerMsgService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出数据中心列表
     */
    @SaCheckPermission("iot:brokerMsg:export")
    @Log(title = "数据中心", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IotBrokerMsgBo bo, HttpServletResponse response) {
        List<IotBrokerMsgVo> list = iotBrokerMsgService.queryList(bo);
        ExcelUtil.exportExcel(list, "数据中心", IotBrokerMsgVo.class, response);
    }

    /**
     * 获取数据中心详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("iot:brokerMsg:query")
    @GetMapping("/{id}")
    public R<IotBrokerMsgVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(iotBrokerMsgService.queryById(id));
    }

    /**
     * 新增数据中心
     */
    @SaCheckPermission("iot:brokerMsg:add")
    @Log(title = "数据中心", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IotBrokerMsgBo bo) {
        return toAjax(iotBrokerMsgService.insertByBo(bo));
    }

    /**
     * 修改数据中心
     */
    @SaCheckPermission("iot:brokerMsg:edit")
    @Log(title = "数据中心", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IotBrokerMsgBo bo) {
        return toAjax(iotBrokerMsgService.updateByBo(bo));
    }

    /**
     * 删除数据中心
     *
     * @param ids 主键串
     */
    @SaCheckPermission("iot:brokerMsg:remove")
    @Log(title = "数据中心", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(iotBrokerMsgService.deleteWithValidByIds(List.of(ids), true));
    }
}

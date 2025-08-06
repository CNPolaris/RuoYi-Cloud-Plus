package org.dromara.iot.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.springframework.beans.factory.annotation.Value;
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
import org.dromara.iot.domain.vo.IotVehicleVo;
import org.dromara.iot.domain.bo.IotVehicleBo;
import org.dromara.iot.service.IIotVehicleService;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Credentials;
import okhttp3.Response;
import java.io.IOException;
/**
 * 载具管理
 * 前端访问路由地址为:/iot/vehicle
 *
 * @author Polaris
 * @date 2025-07-23
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/vehicle")
public class IotVehicleController extends BaseController {

    private final IIotVehicleService businessVehicleService;

    @Value("${emqx.host}")
    private String emqxHost;

    @Value("${emqx.port}")
    private Integer emqxPort;

    @Value("${emqx.api-key}")
    private String emqxApiKey;

    @Value("emqx.secret-key")
    private String emqxSecretKey;

    /**
     * 查询载具管理列表
     */
    @SaCheckPermission("iot:vehicle:list")
    @GetMapping("/list")
    public TableDataInfo<IotVehicleVo> list(IotVehicleBo bo, PageQuery pageQuery) {
        return businessVehicleService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出载具管理列表
     */
    @SaCheckPermission("iot:vehicle:export")
    @Log(title = "载具管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IotVehicleBo bo, HttpServletResponse response) {
        List<IotVehicleVo> list = businessVehicleService.queryList(bo);
        ExcelUtil.exportExcel(list, "载具管理", IotVehicleVo.class, response);
    }

    /**
     * 获取载具管理详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("iot:vehicle:query")
    @GetMapping("/{id}")
    public R<IotVehicleVo> getInfo(@NotNull(message = "主键不能为空")
                                   @PathVariable("id") Long id) {
        return R.ok(businessVehicleService.queryById(id));
    }

    /**
     * 新增载具管理
     */
    @SaCheckPermission("iot:vehicle:add")
    @Log(title = "载具管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated @RequestBody IotVehicleBo bo) {
        return toAjax(businessVehicleService.insertByBo(bo));
    }

    /**
     * 修改载具管理
     */
    @SaCheckPermission("iot:vehicle:edit")
    @Log(title = "载具管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IotVehicleBo bo) {
        return toAjax(businessVehicleService.updateByBo(bo));
    }

    /**
     * 删除载具管理
     *
     * @param ids 主键串
     */
    @SaCheckPermission("iot:vehicle:remove")
    @Log(title = "载具管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(businessVehicleService.deleteWithValidByIds(List.of(ids), true));
    }

    /**
     * 踢出载具连接
     *
     * @param clientId 主键
     */
    @SaCheckPermission("iot:vehicle:remove")
    @Log(title = "载具管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/deny/{id}")
    public R<Void> denyVehicle(@NotEmpty(message = "clientId不能为空")
                               @PathVariable("id") String clientId) {
        try {
            OkHttpClient client = new OkHttpClient();
            Request request = new Request.Builder()
                .url("http://{host}:{port}/api/v5/clients/{clientid}".replace("{host}", emqxHost).replace("{port}", emqxPort.toString()).replace("{clientid}", clientId))
                .header("Content-Type", "application/json")
                .header("Authorization", Credentials.basic(emqxApiKey, emqxSecretKey))
                .delete()
                .build();
            Response response = client.newCall(request).execute();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return R.ok();
    }

    @SaCheckPermission("iot:vehicle:edit")
    @Log(title = "载具管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/changeStatus")
    public R<Void> changeStatus(@RequestBody IotVehicleBo vehicleBo) {
        return toAjax(businessVehicleService.updateVehicleStatus(vehicleBo.getId(), vehicleBo.getMmsi(), vehicleBo.getStatus()));
    }
}

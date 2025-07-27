package org.dromara.iot.dubbo;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboService;
import org.dromara.common.core.constant.Constants;
import org.dromara.iot.api.RemoteVehicleService;
import org.dromara.iot.api.domain.bo.RemoteEventInfoBo;
import org.dromara.iot.domain.IotVehicle;
import org.dromara.iot.mapper.IotVehicleMapper;
import org.dromara.iot.service.IIotVehicleService;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
@DubboService
public class RemoteVehicleServiceImpl implements RemoteVehicleService {

    private final IotVehicleMapper vehicleMapper;

    @Override
    public Boolean updateVehicleOnline(RemoteEventInfoBo bo) {
        IotVehicle iotVehicle = vehicleMapper.selectOne(new LambdaQueryWrapper<IotVehicle>()
            .eq(IotVehicle::getMmsi, bo.getClientId()));
        if(iotVehicle == null) {
            return false;
        }
        iotVehicle.setOnLine(Constants.SUCCESS);
        vehicleMapper.updateById(iotVehicle);
        return true;
    }

    @Override
    public Boolean updateVehicleOffline(RemoteEventInfoBo bo) {
        IotVehicle iotVehicle = vehicleMapper.selectOne(new LambdaQueryWrapper<IotVehicle>()
            .eq(IotVehicle::getMmsi, bo.getClientId()));
        if(iotVehicle == null) {
            return false;
        }
        iotVehicle.setOnLine(Constants.FAIL);
        vehicleMapper.updateById(iotVehicle);
        return true;
    }
}

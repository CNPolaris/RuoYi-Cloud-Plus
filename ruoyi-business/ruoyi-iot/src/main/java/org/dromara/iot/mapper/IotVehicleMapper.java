package org.dromara.iot.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.dromara.iot.domain.IotVehicle;
import org.dromara.iot.domain.vo.IotVehicleVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.Collection;

/**
 * 载具管理Mapper接口
 *
 * @author Polaris
 * @date 2025-07-23
 */
public interface IotVehicleMapper extends BaseMapperPlus<IotVehicle, IotVehicleVo> {

    @Select("SELECT vehicle.*, ib.api_key as api_key, ib.secret_key as secret_key, ib.status as broker_status, ib.valid_time_start as valid_time_start, ib.valid_time_end as valid_time_end, m.model_name as model_name " +
        "FROM iot_vehicle vehicle " +
        "LEFT JOIN iot_broker ib on vehicle.mmsi = ib.mmsi " +
        "LEFT JOIN iot_model m on vehicle.model_id = m.id " +
    "${ew.getCustomSqlSegment}")
    Page<IotVehicleVo> selectVehicleByQuery(@Param("page") Page<IotVehicle> page,  @Param(Constants.WRAPPER) QueryWrapper<IotVehicleVo> queryWrapper);
}

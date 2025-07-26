package org.dromara.iot.dubbo;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboService;
import org.dromara.common.core.constant.Constants;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.iot.api.RemoteBrokerService;
import org.dromara.iot.domain.IotBroker;
import org.dromara.iot.mapper.IotBrokerMapper;
import org.springframework.stereotype.Service;

/**
 * EMQX网桥服务
 */
@RequiredArgsConstructor
@Service
@DubboService
public class RemoteBrokerServiceImpl implements RemoteBrokerService {
    private final IotBrokerMapper iotBrokerMapper;

    @Override
    public Boolean brokerAuth(String mmsi, String apiKey, String secretKey) {

        QueryWrapper<IotBroker> wrapper = Wrappers.query();
        wrapper.eq("mmsi", mmsi)
            .eq("status", Constants.SUCCESS)
            .eq(StringUtils.isNotBlank(apiKey), "api_key", apiKey)
            .eq(StringUtils.isNotBlank(secretKey), "secret_key", secretKey);
        IotBroker iotBroker = iotBrokerMapper.selectOne(wrapper);
        return iotBroker != null;
    }

    //    TODO: 实现增加登录验证日志
}

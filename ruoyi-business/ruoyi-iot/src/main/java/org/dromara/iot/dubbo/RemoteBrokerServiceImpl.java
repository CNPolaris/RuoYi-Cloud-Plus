package org.dromara.iot.dubbo;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboService;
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

    /**
     * Broker网关认证
     *
     * @param clientId
     * @param username
     * @param password
     * @return 认证结果 true：成功 false：失败
     */
    @Override
    public Boolean brokerAuth(String clientId, String username, String password) {

        QueryWrapper<IotBroker> wrapper = Wrappers.query();
        wrapper.eq("client_id", clientId)
        .eq(StringUtils.isNotBlank(username), "username", username)
            .eq(StringUtils.isNotBlank(password), "password", password);
        IotBroker iotBroker = iotBrokerMapper.selectOne(wrapper);
        return iotBroker != null;
    }
}

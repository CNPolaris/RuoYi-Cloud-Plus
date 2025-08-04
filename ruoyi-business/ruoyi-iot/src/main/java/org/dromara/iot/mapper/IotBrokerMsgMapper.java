package org.dromara.iot.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.iot.domain.IotBrokerMsg;
import org.dromara.iot.domain.vo.IotBrokerMsgVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.apache.ibatis.annotations.Mapper;
/**
 * 数据中心Mapper接口
 *
 * @author Poalris
 * @date 2025-08-03
 */

@Mapper
@DS("sharding")
public interface IotBrokerMsgMapper extends BaseMapperPlus<IotBrokerMsg, IotBrokerMsgVo> {

}

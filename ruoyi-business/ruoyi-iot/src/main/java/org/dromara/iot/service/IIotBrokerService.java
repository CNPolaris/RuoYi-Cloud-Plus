package org.dromara.iot.service;

import org.dromara.iot.domain.IotBroker;
import org.dromara.iot.domain.vo.IotBrokerVo;
import org.dromara.iot.domain.bo.IotBrokerBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * MQTTBrokerService接口
 *
 * @author Polaris
 * @date 2025-07-25
 */
public interface IIotBrokerService {

    /**
     * 查询MQTTBroker
     *
     * @param id 主键
     * @return MQTTBroker
     */
    IotBrokerVo queryById(Long id);

    /**
     * 分页查询MQTTBroker列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return MQTTBroker分页列表
     */
    TableDataInfo<IotBrokerVo> queryPageList(IotBrokerBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的MQTTBroker列表
     *
     * @param bo 查询条件
     * @return MQTTBroker列表
     */
    List<IotBrokerVo> queryList(IotBrokerBo bo);

    /**
     * 新增MQTTBroker
     *
     * @param bo MQTTBroker
     * @return 是否新增成功
     */
    Boolean insertByBo(IotBrokerBo bo);

    /**
     * 修改MQTTBroker
     *
     * @param bo MQTTBroker
     * @return 是否修改成功
     */
    Boolean updateByBo(IotBrokerBo bo);

    /**
     * 校验并批量删除MQTTBroker信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}

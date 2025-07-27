package org.dromara.broker.service;

import org.dromara.broker.domain.IotBrokerLog;
import org.dromara.broker.domain.vo.IotBrokerLogVo;
import org.dromara.broker.domain.bo.IotBrokerLogBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * Broker日志Service接口
 *
 * @author Polaris
 * @date 2025-07-27
 */
public interface IIotBrokerLogService {

    /**
     * 查询Broker日志
     *
     * @param id 主键
     * @return Broker日志
     */
    IotBrokerLogVo queryById(Long id);

    /**
     * 分页查询Broker日志列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return Broker日志分页列表
     */
    TableDataInfo<IotBrokerLogVo> queryPageList(IotBrokerLogBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的Broker日志列表
     *
     * @param bo 查询条件
     * @return Broker日志列表
     */
    List<IotBrokerLogVo> queryList(IotBrokerLogBo bo);

    /**
     * 新增Broker日志
     *
     * @param bo Broker日志
     * @return 是否新增成功
     */
    Boolean insertByBo(IotBrokerLogBo bo);

    /**
     * 修改Broker日志
     *
     * @param bo Broker日志
     * @return 是否修改成功
     */
    Boolean updateByBo(IotBrokerLogBo bo);

    /**
     * 校验并批量删除Broker日志信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}

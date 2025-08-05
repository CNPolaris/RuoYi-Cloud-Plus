package org.dromara.iot.service;

import org.dromara.iot.domain.IotBrokerMsg;
import org.dromara.iot.domain.vo.IotBrokerMsgVo;
import org.dromara.iot.domain.bo.IotBrokerMsgBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 数据中心Service接口
 *
 * @author Poalris
 * @date 2025-08-03
 */
public interface IIotBrokerMsgService {

    /**
     * 查询数据中心
     *
     * @param id 主键
     * @return 数据中心
     */
    IotBrokerMsgVo queryById(Long id);

    /**
     * 分页查询数据中心列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 数据中心分页列表
     */
    TableDataInfo<IotBrokerMsgVo> queryPageList(IotBrokerMsgBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的数据中心列表
     *
     * @param bo 查询条件
     * @return 数据中心列表
     */
    List<IotBrokerMsgVo> queryList(IotBrokerMsgBo bo);

    /**
     * 新增数据中心
     *
     * @param bo 数据中心
     * @return 是否新增成功
     */
    Boolean insertByBo(IotBrokerMsgBo bo);

    Boolean insertBatchByBoList(List<IotBrokerMsgBo> boList);
    /**
     * 修改数据中心
     *
     * @param bo 数据中心
     * @return 是否修改成功
     */
    Boolean updateByBo(IotBrokerMsgBo bo);

    /**
     * 校验并批量删除数据中心信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}

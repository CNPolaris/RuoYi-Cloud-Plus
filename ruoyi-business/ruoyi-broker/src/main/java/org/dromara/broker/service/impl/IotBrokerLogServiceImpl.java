package org.dromara.broker.service.impl;

import org.dromara.broker.constant.BrokerConstants;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.dromara.broker.domain.bo.IotBrokerLogBo;
import org.dromara.broker.domain.vo.IotBrokerLogVo;
import org.dromara.broker.domain.IotBrokerLog;
import org.dromara.broker.mapper.IotBrokerLogMapper;
import org.dromara.broker.service.IIotBrokerLogService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * Broker日志Service业务层处理
 *
 * @author Polaris
 * @date 2025-07-27
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class IotBrokerLogServiceImpl implements IIotBrokerLogService {

    private final IotBrokerLogMapper baseMapper;

    /**
     * 查询Broker日志
     *
     * @param id 主键
     * @return Broker日志
     */
    @Override
    public IotBrokerLogVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询Broker日志列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return Broker日志分页列表
     */
    @Override
    public TableDataInfo<IotBrokerLogVo> queryPageList(IotBrokerLogBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IotBrokerLog> lqw = buildQueryWrapper(bo);
        Page<IotBrokerLogVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的Broker日志列表
     *
     * @param bo 查询条件
     * @return Broker日志列表
     */
    @Override
    public List<IotBrokerLogVo> queryList(IotBrokerLogBo bo) {
        LambdaQueryWrapper<IotBrokerLog> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IotBrokerLog> buildQueryWrapper(IotBrokerLogBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IotBrokerLog> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(IotBrokerLog::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getClientId()), IotBrokerLog::getClientId, bo.getClientId());
        lqw.like(StringUtils.isNotBlank(bo.getUsername()), IotBrokerLog::getUsername, bo.getUsername());
        lqw.like(StringUtils.isNotBlank(bo.getPeerName()), IotBrokerLog::getPeerName, bo.getPeerName());
        lqw.eq(bo.getLogTime() != null, IotBrokerLog::getLogTime, bo.getLogTime());
        lqw.eq(StringUtils.isNotBlank(bo.getCostTime()), IotBrokerLog::getCostTime, bo.getCostTime());
        lqw.eq(StringUtils.isNotBlank(bo.getEventType()), IotBrokerLog::getEventType, bo.getEventType());
        return lqw;
    }

    /**
     * 新增Broker日志
     *
     * @param bo Broker日志
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IotBrokerLogBo bo) {
        IotBrokerLog add = MapstructUtils.convert(bo, IotBrokerLog.class);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改Broker日志
     *
     * @param bo Broker日志
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IotBrokerLogBo bo) {
        IotBrokerLog update = MapstructUtils.convert(bo, IotBrokerLog.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IotBrokerLog entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除Broker日志信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }
}

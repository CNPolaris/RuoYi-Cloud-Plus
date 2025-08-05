package org.dromara.iot.service.impl;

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
import org.dromara.iot.domain.bo.IotBrokerMsgBo;
import org.dromara.iot.domain.vo.IotBrokerMsgVo;
import org.dromara.iot.domain.IotBrokerMsg;
import org.dromara.iot.mapper.IotBrokerMsgMapper;
import org.dromara.iot.service.IIotBrokerMsgService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 数据中心Service业务层处理
 *
 * @author Poalris
 * @date 2025-08-03
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class IotBrokerMsgServiceImpl implements IIotBrokerMsgService {

    private final IotBrokerMsgMapper baseMapper;

    /**
     * 查询数据中心
     *
     * @param id 主键
     * @return 数据中心
     */
    @Override
    public IotBrokerMsgVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询数据中心列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 数据中心分页列表
     */
    @Override
    public TableDataInfo<IotBrokerMsgVo> queryPageList(IotBrokerMsgBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IotBrokerMsg> lqw = buildQueryWrapper(bo);
        lqw.select(IotBrokerMsg::getMmsi, IotBrokerMsg::getMsg, IotBrokerMsg::getTopic, IotBrokerMsg::getTimestamp);
        Page<IotBrokerMsgVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的数据中心列表
     *
     * @param bo 查询条件
     * @return 数据中心列表
     */
    @Override
    public List<IotBrokerMsgVo> queryList(IotBrokerMsgBo bo) {
        LambdaQueryWrapper<IotBrokerMsg> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IotBrokerMsg> buildQueryWrapper(IotBrokerMsgBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IotBrokerMsg> lqw = Wrappers.lambdaQuery();
        if (bo.getMmsi() != null) {
            lqw.eq(IotBrokerMsg::getMmsi, bo.getMmsi());
        }
//        if(bo.getStartTime() != null) {
//            lqw.ge(IotBrokerMsg::getTimestamp, bo.getStartTime().getTime());
//        }
//        if(bo.getEndTime() != null) {
//            lqw.le(IotBrokerMsg::getTimestamp, bo.getEndTime().getTime());
//        }
        lqw.eq(StringUtils.isNotBlank(bo.getTopic()), IotBrokerMsg::getTopic, bo.getTopic());
        lqw.eq(StringUtils.isNotBlank(bo.getMsg()), IotBrokerMsg::getMsg, bo.getMsg());
        lqw.eq(bo.getTimestamp() != null, IotBrokerMsg::getTimestamp, bo.getTimestamp());
        return lqw;
    }

    /**
     * 新增数据中心
     *
     * @param bo 数据中心
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IotBrokerMsgBo bo) {
        IotBrokerMsg add = MapstructUtils.convert(bo, IotBrokerMsg.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean insertBatchByBoList(List<IotBrokerMsgBo> boList) {
        List<IotBrokerMsg> iotBrokerMsgs = MapstructUtils.convert(boList, IotBrokerMsg.class);
        boolean flag = baseMapper.insertBatch(iotBrokerMsgs);
        return flag;
    }

    /**
     * 修改数据中心
     *
     * @param bo 数据中心
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IotBrokerMsgBo bo) {
        IotBrokerMsg update = MapstructUtils.convert(bo, IotBrokerMsg.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IotBrokerMsg entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除数据中心信息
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

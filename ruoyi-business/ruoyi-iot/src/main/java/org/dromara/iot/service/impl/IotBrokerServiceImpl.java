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
import org.dromara.iot.domain.bo.IotBrokerBo;
import org.dromara.iot.domain.vo.IotBrokerVo;
import org.dromara.iot.domain.IotBroker;
import org.dromara.iot.mapper.IotBrokerMapper;
import org.dromara.iot.service.IIotBrokerService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * MQTTBrokerService业务层处理
 *
 * @author Polaris
 * @date 2025-07-25
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class IotBrokerServiceImpl implements IIotBrokerService {

    private final IotBrokerMapper baseMapper;

    /**
     * 查询MQTTBroker
     *
     * @param id 主键
     * @return MQTTBroker
     */
    @Override
    public IotBrokerVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询MQTTBroker列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return MQTTBroker分页列表
     */
    @Override
    public TableDataInfo<IotBrokerVo> queryPageList(IotBrokerBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IotBroker> lqw = buildQueryWrapper(bo);
        Page<IotBrokerVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的MQTTBroker列表
     *
     * @param bo 查询条件
     * @return MQTTBroker列表
     */
    @Override
    public List<IotBrokerVo> queryList(IotBrokerBo bo) {
        LambdaQueryWrapper<IotBroker> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IotBroker> buildQueryWrapper(IotBrokerBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IotBroker> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(IotBroker::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getMmsi()), IotBroker::getMmsi, bo.getMmsi());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), IotBroker::getStatus, bo.getStatus());
        lqw.eq(bo.getValidTimeStart() != null, IotBroker::getValidTimeStart, bo.getValidTimeStart());
        lqw.eq(bo.getValidTimeEnd() != null, IotBroker::getValidTimeEnd, bo.getValidTimeEnd());
        return lqw;
    }

    /**
     * 新增MQTTBroker
     *
     * @param bo MQTTBroker
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IotBrokerBo bo) {
        IotBroker add = MapstructUtils.convert(bo, IotBroker.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改MQTTBroker
     *
     * @param bo MQTTBroker
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IotBrokerBo bo) {
        IotBroker update = MapstructUtils.convert(bo, IotBroker.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IotBroker entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除MQTTBroker信息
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

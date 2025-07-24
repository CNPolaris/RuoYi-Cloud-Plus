package org.dromara.iot.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.dromara.common.core.constant.SystemConstants;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.iot.domain.vo.IotModelVo;
import org.springframework.stereotype.Service;
import org.dromara.iot.domain.bo.IotModelBo;
import org.dromara.iot.domain.IotModel;
import org.dromara.iot.mapper.IotModelMapper;
import org.dromara.iot.service.IIotModelService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 载具型号Service业务层处理
 *
 * @author Polaris
 * @date 2025-07-23
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class IotModelServiceImpl implements IIotModelService {

    private final IotModelMapper baseMapper;

    /**
     * 查询载具型号
     *
     * @param id 主键
     * @return 载具型号
     */
    @Override
    public IotModelVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询载具型号列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 载具型号分页列表
     */
    @Override
    public TableDataInfo<IotModelVo> queryPageList(IotModelBo bo, PageQuery pageQuery) {
        Page<IotModelVo> page = baseMapper.selectPageModelList(pageQuery.build(), this.buildQueryWrapper(bo));
        return TableDataInfo.build(page);
    }

    /**
     * 查询符合条件的载具型号列表
     *
     * @param bo 查询条件
     * @return 载具型号列表
     */
    @Override
    public List<IotModelVo> queryList(IotModelBo bo) {
        LambdaQueryWrapper<IotModel> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    /**
     * 查询启用的型号列表
     *
     * @return
     */
    @Override
    public List<IotModelVo> selectList() {
        return baseMapper.selectVoList(new LambdaQueryWrapper<IotModel>()
            .eq(IotModel::getStatus, SystemConstants.NORMAL)
        );
    }

    private LambdaQueryWrapper<IotModel> buildQueryWrapper(IotModelBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IotModel> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(IotModel::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getModelName()), IotModel::getModelName, bo.getModelName());
        lqw.eq(StringUtils.isNotBlank(bo.getModelDesc()), IotModel::getModelDesc, bo.getModelDesc());
        lqw.eq(StringUtils.isNotBlank(bo.getModelType()), IotModel::getModelType, bo.getModelType());
        return lqw;
    }

    /**
     * 新增载具型号
     *
     * @param bo 载具型号
     * @return 是否新增成功
     */
    @Override
    public int insertByBo(IotModelBo bo) {
        IotModel add = MapstructUtils.convert(bo, IotModel.class);
        validEntityBeforeSave(add);
        int rows = baseMapper.insert(add);
        if (rows > 0) {
            bo.setId(add.getId());
        }
        return rows;
    }

    /**
     * 修改载具型号
     *
     * @param bo 载具型号
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IotModelBo bo) {
        IotModel update = MapstructUtils.convert(bo, IotModel.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IotModel entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除载具型号信息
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

    /**
     * 修改型号状态
     *
     * @param modelId 型号ID
     * @param status 状态
     * @return 结果
     */
    @Override
    public int updateModelStatus(Long modelId, String status) {
        return baseMapper.update(null,
            new LambdaUpdateWrapper<IotModel>()
                .set(IotModel::getStatus, status)
                .eq(IotModel::getId, modelId)
            );
    }
}

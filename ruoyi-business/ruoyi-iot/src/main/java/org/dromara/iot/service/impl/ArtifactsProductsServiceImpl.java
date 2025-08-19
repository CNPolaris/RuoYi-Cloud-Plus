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
import org.dromara.iot.domain.bo.ArtifactsProductsBo;
import org.dromara.iot.domain.vo.ArtifactsProductsVo;
import org.dromara.iot.domain.ArtifactsProducts;
import org.dromara.iot.mapper.ArtifactsProductsMapper;
import org.dromara.iot.service.IArtifactsProductsService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 软件产品Service业务层处理
 *
 * @author Polaris
 * @date 2025-08-19
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ArtifactsProductsServiceImpl implements IArtifactsProductsService {

    private final ArtifactsProductsMapper baseMapper;

    /**
     * 查询软件产品
     *
     * @param id 主键
     * @return 软件产品
     */
    @Override
    public ArtifactsProductsVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询软件产品列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 软件产品分页列表
     */
    @Override
    public TableDataInfo<ArtifactsProductsVo> queryPageList(ArtifactsProductsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ArtifactsProducts> lqw = buildQueryWrapper(bo);
        Page<ArtifactsProductsVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的软件产品列表
     *
     * @param bo 查询条件
     * @return 软件产品列表
     */
    @Override
    public List<ArtifactsProductsVo> queryList(ArtifactsProductsBo bo) {
        LambdaQueryWrapper<ArtifactsProducts> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ArtifactsProducts> buildQueryWrapper(ArtifactsProductsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ArtifactsProducts> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ArtifactsProducts::getId);
        lqw.like(StringUtils.isNotBlank(bo.getName()), ArtifactsProducts::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getDescription()), ArtifactsProducts::getDescription, bo.getDescription());
        lqw.eq(StringUtils.isNotBlank(bo.getLogoUrl()), ArtifactsProducts::getLogoUrl, bo.getLogoUrl());
        lqw.eq(StringUtils.isNotBlank(bo.getHomepageUrl()), ArtifactsProducts::getHomepageUrl, bo.getHomepageUrl());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), ArtifactsProducts::getStatus, bo.getStatus());
        return lqw;
    }

    /**
     * 新增软件产品
     *
     * @param bo 软件产品
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ArtifactsProductsBo bo) {
        ArtifactsProducts add = MapstructUtils.convert(bo, ArtifactsProducts.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改软件产品
     *
     * @param bo 软件产品
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ArtifactsProductsBo bo) {
        ArtifactsProducts update = MapstructUtils.convert(bo, ArtifactsProducts.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ArtifactsProducts entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除软件产品信息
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

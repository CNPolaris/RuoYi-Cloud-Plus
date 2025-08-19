package org.dromara.iot.service;

import org.dromara.iot.domain.ArtifactsProducts;
import org.dromara.iot.domain.vo.ArtifactsProductsVo;
import org.dromara.iot.domain.bo.ArtifactsProductsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 软件产品Service接口
 *
 * @author Polaris
 * @date 2025-08-19
 */
public interface IArtifactsProductsService {

    /**
     * 查询软件产品
     *
     * @param id 主键
     * @return 软件产品
     */
    ArtifactsProductsVo queryById(Long id);

    /**
     * 分页查询软件产品列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 软件产品分页列表
     */
    TableDataInfo<ArtifactsProductsVo> queryPageList(ArtifactsProductsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的软件产品列表
     *
     * @param bo 查询条件
     * @return 软件产品列表
     */
    List<ArtifactsProductsVo> queryList(ArtifactsProductsBo bo);

    /**
     * 新增软件产品
     *
     * @param bo 软件产品
     * @return 是否新增成功
     */
    Boolean insertByBo(ArtifactsProductsBo bo);

    /**
     * 修改软件产品
     *
     * @param bo 软件产品
     * @return 是否修改成功
     */
    Boolean updateByBo(ArtifactsProductsBo bo);

    /**
     * 校验并批量删除软件产品信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}

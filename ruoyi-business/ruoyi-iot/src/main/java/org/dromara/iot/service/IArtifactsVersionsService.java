package org.dromara.iot.service;

import org.dromara.iot.domain.ArtifactsVersions;
import org.dromara.iot.domain.vo.ArtifactsVersionsVo;
import org.dromara.iot.domain.bo.ArtifactsVersionsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 软件软件版本Service接口
 *
 * @author Polaris
 * @date 2025-08-19
 */
public interface IArtifactsVersionsService {

    /**
     * 查询软件软件版本
     *
     * @param id 主键
     * @return 软件软件版本
     */
    ArtifactsVersionsVo queryById(Long id);

    /**
     * 分页查询软件软件版本列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 软件软件版本分页列表
     */
    TableDataInfo<ArtifactsVersionsVo> queryPageList(ArtifactsVersionsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的软件软件版本列表
     *
     * @param bo 查询条件
     * @return 软件软件版本列表
     */
    List<ArtifactsVersionsVo> queryList(ArtifactsVersionsBo bo);

    /**
     * 新增软件软件版本
     *
     * @param bo 软件软件版本
     * @return 是否新增成功
     */
    Boolean insertByBo(ArtifactsVersionsBo bo);

    /**
     * 修改软件软件版本
     *
     * @param bo 软件软件版本
     * @return 是否修改成功
     */
    Boolean updateByBo(ArtifactsVersionsBo bo);

    /**
     * 校验并批量删除软件软件版本信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}

package org.dromara.iot.service;

import org.dromara.iot.domain.vo.IotModelVo;
import org.dromara.iot.domain.bo.IotModelBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 载具型号Service接口
 *
 * @author Polaris
 * @date 2025-07-23
 */
public interface IIotModelService {

    /**
     * 查询载具型号
     *
     * @param id 主键
     * @return 载具型号
     */
    IotModelVo queryById(Long id);

    /**
     * 分页查询载具型号列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 载具型号分页列表
     */
    TableDataInfo<IotModelVo> queryPageList(IotModelBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的载具型号列表
     *
     * @param bo 查询条件
     * @return 载具型号列表
     */
    List<IotModelVo> queryList(IotModelBo bo);

    /**
     * 查询启用的型号列表
     *
     * @return
     */
    List<IotModelVo> selectList();
    /**
     * 新增载具型号
     *
     * @param bo 载具型号
     * @return 是否新增成功
     */
    int insertByBo(IotModelBo bo);

    /**
     * 修改载具型号
     *
     * @param bo 载具型号
     * @return 是否修改成功
     */
    Boolean updateByBo(IotModelBo bo);

    /**
     * 校验并批量删除载具型号信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 修改型号状态
     * @param modelId 型号ID
     * @param status 状态
     * @return 结果
     */
    int updateModelStatus(Long modelId, String status);
}

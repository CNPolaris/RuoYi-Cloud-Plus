package org.dromara.iot.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;
import org.dromara.iot.domain.IotModel;
import org.dromara.iot.domain.vo.IotModelVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

/**
 * 载具型号Mapper接口
 *
 * @author Polaris
 * @date 2025-07-23
 */
public interface IotModelMapper extends BaseMapperPlus<IotModel, IotModelVo> {

    default Page<IotModelVo> selectPageModelList(Page<IotModel> page, Wrapper<IotModel> queryWrapper) {
        return this.selectVoPage(page, queryWrapper);
    }
}

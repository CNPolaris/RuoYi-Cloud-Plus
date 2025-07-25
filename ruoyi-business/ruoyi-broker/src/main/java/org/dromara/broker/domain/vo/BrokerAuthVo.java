package org.dromara.broker.domain.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import lombok.Data;

import java.io.Serializable;

/**
 * EMQX验证结果
 *
 * @author polaris
 * @version 1.0.0
 * @create 2025-07-25 09:19
 **/

@Data
@ExcelIgnoreUnannotated
public class BrokerAuthVo implements Serializable {
    private String result;
    private Boolean is_superuser;
}

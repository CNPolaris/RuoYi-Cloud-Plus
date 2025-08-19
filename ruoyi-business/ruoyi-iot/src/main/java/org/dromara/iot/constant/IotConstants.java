package org.dromara.iot.constant;

/**
 * EMQX常量信息
 *
 * @author polaris
 * @version 1.0.0
 * @create 2025-07-25 09:12
 **/
public interface IotConstants {

    /**
     * 认证通过
     */
    String ALLOW = "allow";
    /**
     * 拒绝认证
     */
    String DENY = "deny";

    /**
     * 忽略
     */
    String IGNORE = "ignore";
    /**
     * EMQX事件
     */
    String EVENT_CONNECTED = "0";
    String EVENT_DISCONNECTED = "1";
    String EVENT_AUTHORIZED = "2";
}

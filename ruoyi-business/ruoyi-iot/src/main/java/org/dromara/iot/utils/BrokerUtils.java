package org.dromara.iot.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import java.security.SecureRandom;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
/**
 * @author polaris
 * @version 1.0.0
 * @create 2025-07-25 10:45
 **/

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class BrokerUtils {
    // 定义安全随机数生成器
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    // 可用字符集（排除易混淆字符）
    private static final String ALLOWED_CHARS =
        "23456789" +             // 排除0,1
            "ABCDEFGHJKLMNPQRSTUVWXYZ" + // 大写字母排除I,O
            "abcdefghjkmnpqrstuvwxyz";   // 小写字母排除i,l,o

    /**
     * 生成11位安全连接密钥
     * @return 11位密钥字符串
     */
    public static String generateConnectionKey() {
        return IntStream.range(0, 11)
            .mapToObj(i -> {
                int randomIndex = SECURE_RANDOM.nextInt(ALLOWED_CHARS.length());
                return String.valueOf(ALLOWED_CHARS.charAt(randomIndex));
            })
            .collect(Collectors.joining());
    }
}

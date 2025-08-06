package org.dromara.iot.utils;

import java.util.Random;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * MMSI工具
 *
 * @author polaris
 * @version 1.0.0
 * @create 2025-07-25 08:37
 **/

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class MMSIUtils {
    private static final Random RANDOM = new Random();
    // 定义常用的MID范围(使用测试MID范围)
    private static final int[] COMMON_MIDS = {990, 991, 992, 993, 994, 995, 996, 997, 998};

    private static Pattern pattern = Pattern.compile("^/[^/]+/([^/]+)");

    public static Long getMMSIFromTopic(String content, int groupIndex) {
        Matcher matcher = pattern.matcher(content);
        if (matcher.find()) {
            return Long.valueOf(matcher.group(groupIndex));
        }
        return null;
    }

    /**
     * 生成随机的船舶MMSI代码
     * @return 符合ITU规范的9位MMSI字符串
     */
    public static Long generateRandomMMSI() {
        // 从常用MID中随机选择一个
        int mid = COMMON_MIDS[RANDOM.nextInt(COMMON_MIDS.length)];
        // 生成6位随机数作为设备标识
        int deviceId = 100000 + RANDOM.nextInt(900000);
        return Long.valueOf(String.format("%03d%06d", mid, deviceId));
    }

    /**
     * 生成指定MID的船舶MMSI代码
     * @param mid 三位数字的船舶识别码(MID)
     * @return 符合ITU规范的9位MMSI字符串
     * @throws IllegalArgumentException 如果MID不是三位数
     */
    public static Long generateMMSIWithMID(int mid) {
        if (mid < 100 || mid > 999) {
            throw new IllegalArgumentException("MID必须是三位数字(100-999)");
        }
        // 生成6位随机数作为设备标识
        int deviceId = 100000 + RANDOM.nextInt(900000);
        return Long.valueOf(String.format("%03d%06d", mid, deviceId));
    }

    /**
     * 验证MMSI代码格式
     * @param mmsi 待验证的MMSI字符串
     * @return 如果格式正确返回true，否则返回false
     */
    public static boolean validateMMSI(String mmsi) {
        if (mmsi == null || mmsi.length() != 9) {
            return false;
        }
        try {
            long mmsiNumber = Long.parseLong(mmsi);
            // 检查是否为9位数字
            return mmsiNumber >= 100000000L && mmsiNumber <= 999999999L;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * 从MMSI中提取船舶识别码(MID)
     * @param mmsi 船舶MMSI代码
     * @return MID值，如果格式不正确返回-1
     */
    public static int extractMID(String mmsi) {
        if (!validateMMSI(mmsi)) {
            return -1;
        }
        return Integer.parseInt(mmsi.substring(0, 3));
    }

}

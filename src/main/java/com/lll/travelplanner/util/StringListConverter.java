package com.lll.travelplanner.util;

import java.util.*;
import java.util.stream.Collectors;

public class StringListConverter {

    private static final String DELIMITER = ";";

    /**
     * 将 List<String> 转换为 "a;b;c" 格式的字符串
     *
     * @param list 输入列表，可为 null 或包含 null/空字符串
     * @return 以分号分隔的字符串，若输入为空则返回空字符串 ""
     */
    public static String listToString(List<String> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        return list.stream()
                .filter(Objects::nonNull)           // 过滤 null
                .map(String::trim)                  // 去除前后空格
                .filter(s -> !s.isEmpty())          // 过滤空字符串
                .distinct()                         // 可选：去重（根据需求决定是否保留）
                .collect(Collectors.joining(DELIMITER));
    }

    /**
     * 将 "a;b;c" 格式的字符串转换为 List<String>
     *
     * @param str 输入字符串，可为 null 或 ""
     * @return 非 null 的 List，可能为空列表
     */
    public static List<String> stringToList(String str) {
        if (str == null || str.trim().isEmpty()) {
            return new ArrayList<>();
        }
        return Arrays.stream(str.split(DELIMITER))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .distinct()                         // 可选：去重
                .collect(Collectors.toList());
    }

}

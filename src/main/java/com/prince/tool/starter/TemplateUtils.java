package com.prince.tool.starter;

import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TemplateUtils {

    public String capitalize(String str) {
        return StringUtils.capitalize(str);
    }

    public String uncapitalize(String str) {
        return StringUtils.uncapitalize(str);
    }

    public String getCurrentDate() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    public String getCurrentYear() {
        return String.valueOf(LocalDateTime.now().getYear());
    }

    public String packageToPath(String packageName) {
        return packageName.replace('.', '/');
    }
}
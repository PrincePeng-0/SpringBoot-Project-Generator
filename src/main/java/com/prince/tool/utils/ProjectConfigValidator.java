package com.prince.tool.utils;
import com.prince.tool.model.ProjectConfig;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.regex.Pattern;

@Component
public class ProjectConfigValidator {

    private static final Pattern PROJECT_NAME_PATTERN = Pattern.compile("^[a-zA-Z][a-zA-Z0-9_-]*$");
    private static final Pattern PACKAGE_PATTERN = Pattern.compile("^[a-zA-Z][a-zA-Z0-9_]*(\\.[a-zA-Z][a-zA-Z0-9_]*)*$");

    public ValidationResult validate(ProjectConfig config) {
        ValidationResult result = new ValidationResult();

        // 验证项目名称
        if (!StringUtils.hasText(config.getProjectName())) {
            result.addError("projectName", "项目名称不能为空");
        } else if (!PROJECT_NAME_PATTERN.matcher(config.getProjectName()).matches()) {
            result.addError("projectName", "项目名称只能包含字母、数字、下划线和连字符，且必须以字母开头");
        }

        // 验证包名
        if (!StringUtils.hasText(config.getBasePackage())) {
            result.addError("basePackage", "基础包名不能为空");
        } else if (!PACKAGE_PATTERN.matcher(config.getBasePackage()).matches()) {
            result.addError("basePackage", "包名格式不正确");
        }

        // 验证模块
        if (config.getModules() == null || config.getModules().isEmpty()) {
            result.addError("modules", "至少需要配置一个模块");
        } else {
            for (int i = 0; i < config.getModules().size(); i++) {
                var module = config.getModules().get(i);
                if (!StringUtils.hasText(module.getName())) {
                    result.addError("modules[" + i + "].name", "模块名称不能为空");
                }
                if (!StringUtils.hasText(module.getType())) {
                    result.addError("modules[" + i + "].type", "模块类型不能为空");
                }
            }
        }

        return result;
    }

    public static class ValidationResult {
        private boolean valid = true;
        private java.util.Map<String, String> errors = new java.util.HashMap<>();

        public void addError(String field, String message) {
            errors.put(field, message);
            valid = false;
        }

        public boolean isValid() {
            return valid;
        }

        public java.util.Map<String, String> getErrors() {
            return errors;
        }

        public String getErrorMessage() {
            return String.join(", ", errors.values());
        }
    }
}
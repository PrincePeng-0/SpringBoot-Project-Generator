package com.prince.tool.service;
import com.prince.tool.model.ProjectConfig;
import com.prince.tool.starter.ProjectGenerator;
import com.prince.tool.utils.GenerationResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProjectGeneratorService {

    private final ProjectGenerator projectGenerator;

    public GenerationResult generateSpringBootProject(ProjectConfig config) {
        try {
            log.info("开始生成SpringBoot项目: {}", config.getProjectName());

            // 验证配置
            validateConfig(config);

            // 生成项目
            GenerationResult result = projectGenerator.generateProject(config);

            log.info("项目生成完成: {}", config.getProjectName());
            return result;

        } catch (Exception e) {
            log.error("项目生成服务异常", e);
            return GenerationResult.failure("项目生成服务异常", e.getMessage());
        }
    }

    private void validateConfig(ProjectConfig config) {
        // 验证项目名称
        if (config.getProjectName() == null || config.getProjectName().trim().isEmpty()) {
            throw new IllegalArgumentException("项目名称不能为空");
        }

        // 验证包名
        if (config.getBasePackage() == null || config.getBasePackage().trim().isEmpty()) {
            throw new IllegalArgumentException("基础包名不能为空");
        }

        // 验证模块
        if (config.getModules() == null || config.getModules().isEmpty()) {
            throw new IllegalArgumentException("至少需要配置一个模块");
        }

        // 验证Java版本
        if (!isValidJavaVersion(config.getJavaVersion())) {
            throw new IllegalArgumentException("不支持的Java版本: " + config.getJavaVersion());
        }
    }

    private boolean isValidJavaVersion(String javaVersion) {
        // 支持常见的Java版本
        return javaVersion != null &&
                (javaVersion.equals("8") || javaVersion.equals("11") ||
                        javaVersion.equals("17") || javaVersion.equals("21"));
    }
}
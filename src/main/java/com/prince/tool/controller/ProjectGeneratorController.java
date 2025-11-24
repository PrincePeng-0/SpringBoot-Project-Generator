package com.prince.tool.controller;

import com.prince.tool.model.ModuleConfig;
import com.prince.tool.model.ProjectConfig;
import com.prince.tool.service.ProjectGeneratorService;
import com.prince.tool.utils.GenerationResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/generator")
@RequiredArgsConstructor
public class ProjectGeneratorController {

    private final ProjectGeneratorService projectGeneratorService;

    @PostMapping("/project")
    public ResponseEntity<GenerationResult> generateProject(
            @Valid @RequestBody ProjectConfig config) {
        log.info("接收到项目生成请求: {}", config.getProjectName());

        GenerationResult result = projectGeneratorService.generateSpringBootProject(config);

        if (result.isSuccess()) {
            return ResponseEntity.ok(result);
        } else {
            return ResponseEntity.badRequest().body(result);
        }
    }

    @PostMapping("/project/quick")
    public ResponseEntity<GenerationResult> generateQuickProject(
            @RequestBody Map<String, String> request) {
        try {
            String projectName = request.get("projectName");
            String basePackage = request.get("basePackage");

            if (projectName == null || basePackage == null) {
                return ResponseEntity.badRequest()
                        .body(GenerationResult.failure("项目名称和包名不能为空"));
            }

            ProjectConfig config = createQuickConfig(projectName, basePackage);
            GenerationResult result = projectGeneratorService.generateSpringBootProject(config);

            return ResponseEntity.ok(result);

        } catch (Exception e) {
            log.error("快速生成项目失败", e);
            return ResponseEntity.badRequest()
                    .body(GenerationResult.failure("快速生成项目失败", e.getMessage()));
        }
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        return ResponseEntity.ok(Map.of(
                "status", "UP",
                "service", "SpringBoot Project Generator",
                "version", "1.0.0",
                "javaVersion", System.getProperty("java.version"),
                "timestamp", java.time.LocalDateTime.now()
        ));
    }

    private ProjectConfig createQuickConfig(String projectName, String basePackage) {
        ProjectConfig config = new ProjectConfig();
        config.setProjectName(projectName);
        config.setBasePackage(basePackage);
        config.setJavaVersion("17");
        config.setSpringBootVersion("3.2.0");
        config.setIncludeDemo(true);

        // 创建默认模块
        java.util.List<ModuleConfig> modules = java.util.Arrays.asList(
                createModule("core", "core", "核心模块"),
                createModule("web", "web", "Web接口模块"),
                createModule("service", "service", "业务服务模块"),
                createModule("repository", "repository", "数据访问模块")
        );
        config.setModules(modules);

        return config;
    }

    private ModuleConfig createModule(String name, String type, String description) {
        ModuleConfig module = new ModuleConfig();
        module.setName(name);
        module.setType(type);
        module.setDescription(description);
        module.setGenerateDemo(true);
        return module;
    }
}

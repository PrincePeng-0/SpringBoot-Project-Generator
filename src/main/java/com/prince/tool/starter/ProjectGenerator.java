package com.prince.tool.starter;

import com.prince.tool.model.*;
import com.prince.tool.utils.GenerationResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProjectGenerator {

    private final TemplateEngine templateEngine;

    public GenerationResult generateProject(ProjectConfig config) {
        try {
            String baseDir = "./generated-projects/" + config.getProjectName();
            createDirectory(baseDir);

            // 生成项目结构
            generateProjectStructure(config, baseDir);

            // 生成配置文件
            generateConfigurationFiles(config, baseDir);

            // 生成构建脚本
            generateBuildScripts(config, baseDir);

            log.info("项目生成成功: {}", baseDir);
            return GenerationResult.success(baseDir);

        } catch (Exception e) {
            log.error("项目生成失败", e);
            return GenerationResult.failure(e.getMessage());
        }
    }

    private void generateProjectStructure(ProjectConfig config, String baseDir) throws Exception {
        // 生成父POM
        generateParentPom(config, baseDir);

        // 生成.gitignore
        generateGitignore(config, baseDir);

        // 生成各模块
        for (ModuleConfig module : config.getModules()) {
            generateModule(config, module, baseDir);
        }
    }

    private void generateParentPom(ProjectConfig config, String baseDir) throws Exception {
        Map<String, Object> model = new HashMap<>();
        model.put("config", config);

        String content = templateEngine.render("pom/parent-pom.ftl", model);
        writeFile(baseDir + "/pom.xml", content);
    }

    private void generateModule(ProjectConfig config, ModuleConfig module, String baseDir) throws Exception {
        String moduleDir = baseDir + "/" + module.getName();
        createDirectory(moduleDir);

        // 生成模块POM
        generateModulePom(config, module, moduleDir);

        // 生成源码目录
        createSourceDirectories(moduleDir);

        // 生成示例代码
        if (module.isGenerateDemo()) {
            generateDemoCode(config, module, moduleDir);
        }
    }

    private void generateModulePom(ProjectConfig config, ModuleConfig module, String moduleDir) throws Exception {
        Map<String, Object> model = new HashMap<>();
        model.put("config", config);
        model.put("module", module);

        String content = templateEngine.render("pom/module-pom.ftl", model);
        writeFile(moduleDir + "/pom.xml", content);
    }

    private void createSourceDirectories(String moduleDir) throws Exception {
        String[] dirs = {
                "src/main/java",
                "src/main/resources",
                "src/test/java",
                "src/test/resources"
        };

        for (String dir : dirs) {
            createDirectory(moduleDir + "/" + dir);
        }
    }

    private void generateDemoCode(ProjectConfig config, ModuleConfig module, String moduleDir) throws Exception {
        String packageDir = moduleDir + "/src/main/java/" +
                config.getBasePackage().replace('.', '/') + "/" +
                module.getPackagePath();
        createDirectory(packageDir);

        switch (module.getType()) {
            case "web", "api" -> generateWebCode(config, module, packageDir);
            case "service", "business" -> generateServiceCode(config, module, packageDir);
            case "repository", "dao" -> generateRepositoryCode(config, module, packageDir);
            case "core", "common" -> generateCoreCode(config, module, packageDir);
            case "domain", "model" -> generateDomainCode(config, module, packageDir);
        }
    }

    private void generateWebCode(ProjectConfig config, ModuleConfig module, String packageDir) throws Exception {
        // 生成Controller
        Map<String, Object> model = createTemplateModel(config, module);

        String controllerContent = templateEngine.render("java/DemoController.java.ftl", model);
        writeFile(packageDir + "/controller/DemoController.java", controllerContent);

        // 生成DTO
        String dtoContent = templateEngine.render("java/DemoRequest.java.ftl", model);
        writeFile(packageDir + "/dto/DemoRequest.java", dtoContent);

    }

    private void generateServiceCode(ProjectConfig config, ModuleConfig module, String packageDir) throws Exception {
        Map<String, Object> model = createTemplateModel(config, module);

        String serviceContent = templateEngine.render("java/DemoService.java.ftl", model);
        writeFile(packageDir + "/service/DemoService.java", serviceContent);

//        String serviceImplContent = templateEngine.render("java/DemoServiceImpl.java.ftl", model);
//        writeFile(packageDir + "/service/impl/DemoServiceImpl.java", serviceImplContent);
    }

    private void generateRepositoryCode(ProjectConfig config, ModuleConfig module, String packageDir) throws Exception {
        Map<String, Object> model = createTemplateModel(config, module);

        if (config.getDatabase() != null && config.getDatabase().isEnableJpa()) {
            String repositoryContent = templateEngine.render("java/DemoRepository.java.ftl", model);
            writeFile(packageDir + "/repository/DemoRepository.java", repositoryContent);
        }
    }

    private void generateCoreCode(ProjectConfig config, ModuleConfig module, String packageDir) throws Exception {
        Map<String, Object> model = createTemplateModel(config, module);

        // 生成主应用类
        String appContent = templateEngine.render("java/Application.java.ftl", model);
        writeFile(packageDir + "/Application.java", appContent);
    }

    private void generateDomainCode(ProjectConfig config, ModuleConfig module, String packageDir) throws Exception {
        Map<String, Object> model = createTemplateModel(config, module);

        String entityContent = templateEngine.render("java/DemoEntity.java.ftl", model);
        writeFile(packageDir + "/entity/DemoEntity.java", entityContent);

    }

    private void generateConfigurationFiles(ProjectConfig config, String baseDir) throws Exception {
        String webModule = findWebModule(config);
        String resourcesDir = baseDir + "/" + webModule + "/src/main/resources";
        createDirectory(resourcesDir);

        Map<String, Object> model = createTemplateModel(config, null);

        // 生成application.yml
        String appYmlContent = templateEngine.render("config/application.yml.ftl", model);
        writeFile(resourcesDir + "/application.yml", appYmlContent);

        // 生成日志配置
        String logbackContent = templateEngine.render("other/logback-spring.xml.ftl", model);
        writeFile(resourcesDir + "/logback-spring.xml", logbackContent);
    }

    private void generateBuildScripts(ProjectConfig config, String baseDir) throws Exception {
        Map<String, Object> model = createTemplateModel(config, null);
//
//        // 生成Dockerfile
//        String dockerfileContent = templateEngine.render("Dockerfile.ftl", model);
//        writeFile(baseDir + "/Dockerfile", dockerfileContent);
//
//        // 生成docker-compose.yml
//        String dockerComposeContent = templateEngine.render("docker-compose.yml.ftl", model);
//        writeFile(baseDir + "/docker-compose.yml", dockerComposeContent);
//
//        // 生成启动脚本
//        String startupScriptContent = templateEngine.render("startup.sh.ftl", model);
//        writeFile(baseDir + "/startup.sh", startupScriptContent);

        // 生成README
        String readmeContent = templateEngine.render("other/README.md.ftl", model);
        writeFile(baseDir + "/README.md", readmeContent);
    }

    private void generateGitignore(ProjectConfig config, String baseDir) throws Exception {
        Map<String, Object> model = createTemplateModel(config, null);
        String content = templateEngine.render("other/gitignore.ftl", model);
        writeFile(baseDir + "/.gitignore", content);
    }

    private Map<String, Object> createTemplateModel(ProjectConfig config, ModuleConfig module) {
        Map<String, Object> model = new HashMap<>();
        model.put("config", config);
        model.put("module", module);
        model.put("utils", new TemplateUtils());
        return model;
    }

    private String findWebModule(ProjectConfig config) {
        return config.getModules().stream()
                .filter(m -> "web".equals(m.getType()) || "api".equals(m.getType()))
                .findFirst()
                .map(ModuleConfig::getName)
                .orElse(config.getModules().get(0).getName());
    }

    private void createDirectory(String path) throws Exception {
        Files.createDirectories(Paths.get(path));
    }

    private void writeFile(String filePath, String content) throws Exception {
        Path path = Paths.get(filePath);
        Files.createDirectories(path.getParent());
        Files.writeString(path, content);
    }
}
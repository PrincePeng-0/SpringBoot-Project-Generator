package com.prince.tool.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

@Data
public class ProjectConfig implements Serializable {
    @Serial
    private static final long serialVersionUID = 7987699L;
    @NotBlank(message = "项目名称不能为空")
    private String projectName;

    @NotBlank(message = "基础包名不能为空")
    private String basePackage;

    private String javaVersion = "17";
    private String springBootVersion = "3.2.0";

    @Valid
    @NotNull(message = "模块配置不能为空")
    private List<ModuleConfig> modules;

    private DatabaseConfig database;
    private boolean includeDemo = true;

    // 构建信息
    private BuildConfig build;

    // 依赖配置
    private DependenciesConfig dependencies;
}

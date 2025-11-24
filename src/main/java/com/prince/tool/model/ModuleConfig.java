package com.prince.tool.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class ModuleConfig implements Serializable {

    @Serial
    private static final long serialVersionUID = 696868L;
    @NotBlank(message = "模块名称不能为空")
    private String name;

    @NotBlank(message = "模块类型不能为空")
    private String type; // core, web, service, repository, api, etc.

    private String description;
    private boolean generateDemo = true;

    public String getPackagePath() {
        return name.replace("-", "").toLowerCase();
    }

}

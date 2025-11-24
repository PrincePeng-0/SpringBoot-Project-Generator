package ${config.basePackage}.${module.packagePath}.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class DemoRequest {

    @NotBlank(message = "名称不能为空")
    private String name;

    private String description;
}
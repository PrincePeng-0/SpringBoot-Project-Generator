package com.prince.tool.utils;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class GenerationResult {
    private boolean success;
    private String message;
    private String projectPath;
    private LocalDateTime generateTime;
    private List<String> generatedFiles;
    private String errorDetails;

    // 私有构造器
    private GenerationResult(boolean success, String message, String projectPath,
                             List<String> generatedFiles, String errorDetails) {
        this.success = success;
        this.message = message;
        this.projectPath = projectPath;
        this.generateTime = LocalDateTime.now();
        this.generatedFiles = generatedFiles;
        this.errorDetails = errorDetails;
    }

    // 成功结果
    public static GenerationResult success(String projectPath) {
        return new GenerationResult(true, "项目生成成功", projectPath, null, null);
    }

    public static GenerationResult success(String projectPath, List<String> generatedFiles) {
        return new GenerationResult(true, "项目生成成功", projectPath, generatedFiles, null);
    }

    // 失败结果
    public static GenerationResult failure(String errorMessage) {
        return new GenerationResult(false, "项目生成失败", null, null, errorMessage);
    }

    public static GenerationResult failure(String errorMessage, String errorDetails) {
        return new GenerationResult(false, errorMessage, null, null, errorDetails);
    }

    public boolean hasError() {
        return !success;
    }
}

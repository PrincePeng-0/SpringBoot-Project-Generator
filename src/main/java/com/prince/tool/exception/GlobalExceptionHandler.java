package com.prince.tool.exception;
import com.prince.tool.utils.GenerationResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.validation.ConstraintViolationException;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<GenerationResult> handleValidationExceptions(MethodArgumentNotValidException ex) {
        String errorMessage = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining(", "));

        log.warn("参数验证失败: {}", errorMessage);

        GenerationResult result = GenerationResult.failure("参数验证失败", errorMessage);
        return ResponseEntity.badRequest().body(result);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<GenerationResult> handleConstraintViolationException(ConstraintViolationException ex) {
        String errorMessage = ex.getConstraintViolations()
                .stream()
                .map(violation -> violation.getPropertyPath() + ": " + violation.getMessage())
                .collect(Collectors.joining(", "));

        log.warn("参数约束违反: {}", errorMessage);

        GenerationResult result = GenerationResult.failure("参数约束违反", errorMessage);
        return ResponseEntity.badRequest().body(result);
    }

    @ExceptionHandler(ProjectGenerationException.class)
    public ResponseEntity<GenerationResult> handleProjectGenerationException(ProjectGenerationException ex) {
        log.error("项目生成异常", ex);

        GenerationResult result = GenerationResult.failure(ex.getMessage(), ex.getDetails());
        return ResponseEntity.badRequest().body(result);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<GenerationResult> handleGenericException(Exception ex) {
        log.error("系统异常", ex);

        GenerationResult result = GenerationResult.failure("系统内部错误", ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(result);
    }
}
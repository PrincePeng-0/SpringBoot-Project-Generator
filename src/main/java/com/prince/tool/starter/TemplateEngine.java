package com.prince.tool.starter;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.ui.freemarker.FreeMarkerTemplateUtils;

import java.io.IOException;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class TemplateEngine {

    private final Configuration freemarkerConfig;

    public String render(String templateName, Map<String, Object> model) throws IOException, TemplateException {
        try {
            Template template = freemarkerConfig.getTemplate(templateName);
            return FreeMarkerTemplateUtils.processTemplateIntoString(template, model);
        } catch (IOException e) {
            throw new IOException("模板文件未找到: " + templateName + ", 请确保模板文件在 classpath:/templates/ 目录下", e);
        }
    }

    public String renderWithPath(String templatePath, Map<String, Object> model) throws IOException, TemplateException {
        return render(templatePath, model);
    }
}
package ${config.basePackage}.${module.packagePath}.service;

import org.springframework.stereotype.Service;

@Service
public class DemoService {

    public String process(String input) {
        return "Processed: " + input;
    }

    public String businessLogic(String data) {
        // Add your business logic here
        return "Business result for: " + data;
    }
}
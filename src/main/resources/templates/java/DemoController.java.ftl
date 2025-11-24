package ${config.basePackage}.${module.packagePath}.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/demo")
@RequiredArgsConstructor
public class DemoController {

    @GetMapping
    public String hello() {
        return "Hello from ${config.projectName}!";
    }

    @GetMapping("/{id}")
    public String getById(@PathVariable String id) {
        return "Get by id: " + id;
    }

    @PostMapping
    public String create(@RequestBody String data) {
        log.info("Create data: {}", data);
        return "Created: " + data;
    }

    @PutMapping("/{id}")
    public String update(@PathVariable String id, @RequestBody String data) {
        return "Updated " + id + " with: " + data;
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        return "Deleted: " + id;
    }
}
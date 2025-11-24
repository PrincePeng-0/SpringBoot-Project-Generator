package com.prince.tool.model;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

@Data
public class DependenciesConfig implements Serializable {
    @Serial
    private static final long serialVersionUID = 564534L;

    private boolean includeSecurity = false;
    private boolean includeRedis = false;
    private boolean includeKafka = false;
    private boolean includeElasticsearch = false;
    private boolean includeSwagger = true;
    private List<String> customDependencies;
}

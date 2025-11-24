package com.prince.tool.model;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class BuildConfig implements Serializable {

    @Serial
    private static final long serialVersionUID = 78675L;

    private String encoding = "UTF-8";
    private String mavenVersion = "3.8.1";
    private boolean skipTests = true;
    private String packaging = "jar";
}

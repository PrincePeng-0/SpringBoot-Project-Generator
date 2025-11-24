package com.prince.tool.model;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class DatabaseConfig implements Serializable {

    @Serial
    private static final long serialVersionUID = 787689687L;

    private String url;
    private String username;
    private String password;
    private String driverClassName = "com.mysql.cj.jdbc.Driver";
    private String databaseType = "mysql";
    private String jpaVersion = "3.1.0";

    // 是否启用JPA
    private boolean enableJpa = true;

    // 是否启用MyBatis
    private boolean enableMybatis = false;

}

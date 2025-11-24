spring:
  application:
    name: ${config.projectName}
  <#if config.database??>
  datasource:
    url: ${config.database.url!"jdbc:mysql://localhost:3306/testdb"}
    username: ${config.database.username!"root"}
    password: ${config.database.password!"password"}
    driver-class-name: ${config.database.driverClassName!"com.mysql.cj.jdbc.Driver"}

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        dialect: org.hibernate.dialect.MySQLDialect
        format_sql: true
  </#if>

server:
  port: 8080
  servlet:
    context-path: /

springdoc:
  api-docs:
    path: /v3/api-docs
  swagger-ui:
    path: /swagger-ui.html

logging:
  level:
    ${config.basePackage}: DEBUG
    org.hibernate.SQL: DEBUG
  pattern:
    console: "%d{yyyy-MM-dd HH:mm:ss} - %logger{36} - %msg%n"
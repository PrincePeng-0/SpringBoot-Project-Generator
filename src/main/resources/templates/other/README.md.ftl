# ${config.projectName}

SpringBoot ${config.springBootVersion} 项目

## 项目信息

- **项目名称**: ${config.projectName}
- **包名**: ${config.basePackage}
- **Java版本**: ${config.javaVersion}
- **SpringBoot版本**: ${config.springBootVersion}
- **生成时间**: ${utils.getCurrentDate()}

## 项目结构
${config.projectName}/
├── pom.xml
<#list config.modules as module>
├── ${module.name}/
│ ├── src/main/java/
│ ├── src/main/resources/
│ └── pom.xml
</#list>

## 模块说明

<#list config.modules as module>
### ${module.name} 模块
- **类型**: ${module.type}
- **描述**: ${module.description!""}

</#list>

## 快速开始

### 1. 编译项目
```bash
mvn clean compile
2. 运行项目
bash
mvn spring-boot:run
3. 访问应用
应用地址: http://localhost:8080
<#if config.dependencies?? && config.dependencies.includeSwagger>

Swagger文档: http://localhost:8080/swagger-ui.html
</#if>

数据库配置
<#if config.database??>

数据库URL: ${config.database.url}

用户名: ${config.database.username}

驱动: ${config.database.driverClassName}
</#if>

开发指南
添加新功能
在对应模块中创建相关类

遵循分层架构原则

添加单元测试

打包部署
bash
mvn clean package
java -jar target/${config.projectName}-1.0.0.jar
此项目由 SpringBoot Generator 生成

text

### gitignore.ftl
```ftl
# Compiled class file
*.class

# Log file
*.log

# BlueJ files
*.ctxt

# Mobile Tools for Java (J2ME)
.mtj.tmp/

# Package Files #
*.jar
*.war
*.nar
*.ear
*.zip
*.tar.gz
*.rar

# virtual machine crash logs, see http://www.java.com/en/download/help/error_hotspot.xml
hs_err_pid*

# IDE files
.idea/
*.iws
*.iml
*.ipr
.classpath
.project
.settings/
bin/
*.tmp
*.temp
*.diff

# Maven
target/
pom.xml.tag
pom.xml.releaseBackup
pom.xml.versionsBackup
pom.xml.next
release.properties
dependency-reduced-pom.xml
buildNumber.properties
.mvn/timing.properties
.mvn/wrapper/maven-wrapper.jar

# OS
.DS_Store
Thumbs.db

# Logs
logs/
*.log.*

# Database
*.db
*.sqlite

# Application
application-dev.yml
application-prod.yml

# Docker
docker-compose.override.yml
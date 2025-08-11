spring:
  application:
    name: ${projectName}
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver
    url: ${url}
    username: ${username}
    password: ${password}

server:
  port: 8080
  servlet:
    context-path: /api

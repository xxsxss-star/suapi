# Suapi 项目

## 基础功能

- Spring Boot 2.7.0（贼新）
- Spring MVC
- MySQL 驱动
- MyBatis
- MyBatis Plus
- Spring Session Redis 分布式登录
- Spring AOP
- Apache Commons Lang3 工具类
- Lombok 注解
- Swagger + Knife4j 接口文档
- Spring Boot 调试工具和项目处理器
- 全局请求响应拦截器（记录日志）1
- 全局异常处理器 1
- 自定义错误码 1
- 封装通用响应类 1
- 示例用户注册、登录、搜索功能
- 示例单元测试类
- 示例 SQL（用户表）

访问 localhost:7529/api/doc.html 就能在线调试接口了

## 接口的增删改查
- Controller主要通过已有的post增删改查的代码修改
- Service主要通过mybatis-plus的代码生成即可

##  接口上线下线、接口发布、在线调用接口和注册分布ak和sk
还有模拟接口和待完善的SDK

## 接口和用户表的增删改查
- 后期接口调用次数并发问题需要优化 
- spring cloud gateway详细教程，还有官方文档
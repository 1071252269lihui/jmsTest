# 项目说明

这是一个 Spring 与 ActiveMQ JMS 整合的消息队列示例项目。

## 项目架构

### 两种实现方式

1. **原生 JMS API** (`com.lihui.activemp` 包)
   - `JmsProducer.java` - 消息生产者
   - `JmsConsumer.java` - 消息消费者

2. **Spring 整合方式** (`com.lihui.annotation.activemq` 包)
   - `JmsMessageProducer.java` - 使用 JmsTemplate 发送消息
   - `JmsMessageListener.java` - 实现 MessageListener 接口
   - `QueueDestinationConfig.java` - Queue 配置类
   - `JmsMessageProducerTest.java` - 测试类

## 技术栈

- Java 8
- Spring 4.2.4
- ActiveMQ 5.7.0
- Spring JMS

## 配置文件

- `src/main/resources/applicactionContextCofig.xml` - Spring 核心配置
  - ActiveMQ 连接工厂
  - JmsTemplate (Queue/Topic)
  - JMS 监听器容器

## 消息队列

- `lihui` - 原生 JMS 示例队列
- `lihui02ling` - Spring 整合示例队列

## 运行要求

- ActiveMQ 服务运行在 `tcp://localhost:61616`
- 默认用户名/密码：admin/admin

## 代码规范

- 注释使用中文
- 日志使用 SLF4J
- Spring 组件使用 `@Component`、`@Configuration`、`@Bean` 注解
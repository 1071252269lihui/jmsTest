# jmsTest

Spring 与 ActiveMQ JMS 整合实现的消息队列示例项目。

## 项目简介

本项目演示了两种使用 ActiveMQ 的方式：

1. **原生 JMS API 方式** - 直接使用 ActiveMQ 的 ConnectionFactory、Session、MessageProducer/Consumer
2. **Spring 整合方式** - 使用 Spring JmsTemplate 和注解驱动的消息监听器

## 技术栈

- **Java 8** - JDK 版本
- **Spring 4.2.4** - Spring Framework
- **ActiveMQ 5.7.0** - Apache ActiveMQ 消息中间件
- **Spring JMS** - Spring 对 JMS 的整合支持
- **JUnit 4.12** - 单元测试框架
- **Log4j/SLF4J** - 日志框架

## 项目结构

```
jmsTest/
├── pom.xml                          # Maven 配置文件
├── src/main/java/
│   ├── com/lihui/activemp/          # 原生 JMS API 实现
│   │   ├── JmsProducer.java         # 消息生产者（原生方式）
│   │   └ JmsConsumer.java           # 消息消费者（原生方式）
│   └── com/lihui/annotation/activemq/  # Spring 注解方式实现
│       ├── JmsMessageProducer.java      # Spring 消息生产者
│       ├── JmsMessageListener.java      # Spring 消息监听器
│       ├── JmsMessageProducerTest.java  # 单元测试类
│       └── QueueDestinationConfig.java  # Queue 目的地配置
├── src/main/resources/
│   ├── applicactionContextCofig.xml    # Spring 配置文件
│   └ log4j.properties                  # 日志配置
└── src/main/webapp/WEB-INF/
    └ web.xml                            # Web 应用配置
```

## 核心功能

### 1. 原生 JMS API 方式

**JmsProducer.java** - 消息生产者
- 使用 `ActiveMQConnectionFactory` 创建连接
- 创建 Session（支持事务）
- 发送 10 条文本消息到队列 "lihui"

**JmsConsumer.java** - 消息消费者
- 使用 `ActiveMQConnectionFactory` 创建连接
- 从队列 "lihui" 接收消息
- 使用 `receive()` 方法阻塞式接收

### 2. Spring 整合方式

**配置文件 (applicactionContextCofig.xml)**
- ActiveMQ 连接工厂配置（tcp://localhost:61616）
- Spring CachingConnectionFactory 包装
- JmsTemplate 配置（Queue 和 Topic 两种模式）
- JMS 监听器容器配置

**JmsMessageProducer.java**
- 使用 `@Component` 注解
- 通过 `@Autowired` 注入 JmsTemplate
- 发送 100 条消息到队列 "lihui02ling"

**JmsMessageListener.java**
- 实现 `MessageListener` 接口
- 使用 `@Component` 注解
- 自动监听队列 "lihui02ling" 的消息

**QueueDestinationConfig.java**
- 使用 `@Configuration` 和 `@Bean` 注解
- 配置 Queue 目的地

## 运行方式

### 前置条件

1. 安装并启动 ActiveMQ 服务（默认端口 61616）
2. ActiveMQ 默认用户名/密码：admin/admin

### 运行原生 JMS 示例

```bash
# 运行生产者
mvn exec:java -Dexec.mainClass="com.lihui.activemp.JmsProducer"

# 运行消费者
mvn exec:java -Dexec.mainClass="com.lihui.activemp.JmsConsumer"
```

### 运行 Spring 整合示例

```bash
# 运行测试（发送消息）
mvn test -Dtest=JmsMessageProducerTest
```

## 消息队列配置

| 队列名称 | 使用方式 | 描述 |
|---------|---------|------|
| lihui | 原生 JMS | 原生 API 示例队列 |
| lihui02ling | Spring 整合 | Spring 注解方式队列 |

## 关键配置说明

### ActiveMQ 连接

```xml
<amq:connectionFactory id="amqConnetctionFactory"
    brokerURL="tcp://localhost:61616"
    userName="admin"
    password="admin"/>
```

### Session 确认模式

- `Session.AUTO_ACKNOWLEDGE` - 自动确认，客户端无需额外工作
- `Session.CLIENT_ACKNOWLEDGE` - 客户端确认，需调用 `message.acknowledge()`

## 依赖说明

| 依赖 | 版本 | 作用 |
|-----|------|------|
| spring-jms | 4.2.4 | Spring JMS 整合 |
| activemq-core | 5.7.0 | ActiveMQ 核心 |
| activemq-pool | 5.7.0 | ActiveMQ 连接池 |
| xbean-spring | 3.18 | Spring XML 扩展支持 |

## 学习要点

1. JMS 基础概念：ConnectionFactory、Connection、Session、Destination、MessageProducer/Consumer
2. Spring JmsTemplate 的使用
3. Spring 注解驱动的消息监听器配置
4. Queue（点对点）与 Topic（发布订阅）两种模式
5. JMS 事务和消息确认机制

## 注意事项

- ActiveMQ 服务需在本地运行（localhost:61616）
- 默认队列名称：lihui、lihui02ling
- 日志文件输出到 D:/log4j/ 目录（需确保目录存在）
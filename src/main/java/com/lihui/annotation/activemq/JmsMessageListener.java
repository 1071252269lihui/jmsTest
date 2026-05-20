package com.lihui.annotation.activemq;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.MessageListener;
import javax.jms.TextMessage;

/**
 * JMS 消息监听器
 * 监听队列消息并处理
 */
@Component
public class JmsMessageListener implements MessageListener {

    private static final Logger logger = LoggerFactory.getLogger(JmsMessageListener.class);

    @Override
    public void onMessage(Message message) {
        if (message instanceof TextMessage) {
            TextMessage textMessage = (TextMessage) message;
            try {
                logger.info("Consumed message: {}", textMessage.getText());
            } catch (JMSException e) {
                logger.error("Failed to get text from message", e);
            }
        } else if (message != null) {
            logger.warn("Received non-TextMessage: {}", message.getClass().getName());
        }
    }
}

//package com.siven.wiki.rocketmq;
//
//import com.siven.wiki.websocket.WebSocketServer;
//import org.apache.rocketmq.common.message.MessageExt;
//import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
//import org.apache.rocketmq.spring.core.RocketMQListener;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.stereotype.Service;
//
//import javax.annotation.Resource;
//
//@Service
//@RocketMQMessageListener(consumerGroup = "default", topic = "VOTE_TOPIC")  // 消费者组
//public class VoteTopicConsumer implements RocketMQListener<MessageExt> {
//
//    private static final Logger LOG = LoggerFactory.getLogger(VoteTopicConsumer.class);
//
//    @Resource
//    public WebSocketServer webSocketServer;
//
//    @Override
//    public void onMessage(MessageExt messageExt) {
//        byte[] body = messageExt.getBody();
//         String message = new String(body);
//        LOG.info("ROCKETMQ收到消息：{}", message);
//
//        // 将消息发送到前端
//        webSocketServer.sendInfo(message);
//    }
//}

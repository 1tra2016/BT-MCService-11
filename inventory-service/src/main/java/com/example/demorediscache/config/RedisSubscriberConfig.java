package com.example.demorediscache.config;

import com.example.demorediscache.service.AlertSubscriber;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.listener.PatternTopic;
import org.springframework.data.redis.listener.RedisMessageListenerContainer;
import org.springframework.data.redis.listener.adapter.MessageListenerAdapter;

@Configuration
public class RedisSubscriberConfig {

    @Bean
    MessageListenerAdapter listenerAdapter(
            AlertSubscriber subscriber
    ){
        return new MessageListenerAdapter(
                subscriber,
                "receive"
        );
    }

    @Bean
    RedisMessageListenerContainer container(
            RedisConnectionFactory factory,
            MessageListenerAdapter adapter
    ){
        RedisMessageListenerContainer container = new RedisMessageListenerContainer();
        container.setConnectionFactory(factory);
        container.addMessageListener(
                adapter,
                new PatternTopic("pharmacy-alerts")
        );
        return container;
    }

}
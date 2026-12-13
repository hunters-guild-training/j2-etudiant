package com.hunters.guild.hunterGuild.service;

import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Fourni : les objets voyagent en JSON. À part du Héraut, sinon Spring détecte un cycle au démarrage. */
@Configuration
public class Messagerie {

    @Bean
    MessageConverter enJson() {
        return new JacksonJsonMessageConverter();
    }
}

package com.rs.money.vpos;

import com.rs.money.vpos.config.AsyncSyncConfiguration;
import com.rs.money.vpos.config.EmbeddedElasticsearch;
import com.rs.money.vpos.config.EmbeddedKafka;
import com.rs.money.vpos.config.EmbeddedSQL;
import com.rs.money.vpos.config.JacksonConfiguration;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Base composite annotation for integration tests.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@SpringBootTest(classes = { VposApp.class, JacksonConfiguration.class, AsyncSyncConfiguration.class })
@EmbeddedElasticsearch
@EmbeddedSQL
@EmbeddedKafka
public @interface IntegrationTest {}

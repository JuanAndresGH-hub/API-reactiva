package com.tuorg.recetasapi.config;

import io.r2dbc.spi.ConnectionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.r2dbc.connection.init.*;

@Configuration
public class R2dbcInitConfig {
    @Bean
    ConnectionFactoryInitializer initializer(ConnectionFactory cf) {
        var i = new ConnectionFactoryInitializer();
        i.setConnectionFactory(cf);
        var pop = new CompositeDatabasePopulator();
        pop.addPopulators(new ResourceDatabasePopulator(
                new org.springframework.core.io.ClassPathResource("schema.sql")));
        i.setDatabasePopulator(pop);
        return i;
    }
}

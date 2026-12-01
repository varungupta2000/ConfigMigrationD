package com.pinelabs.instore.configMigration.config.database;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.persistence.EntityManagerFactory;
import javax.sql.DataSource;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(entityManagerFactoryRef = "plutusEntityManagerFactory",
        transactionManagerRef = "plutusTransactionManager",
        basePackages = {"com.pinelabs.instore.configMigration.repository.plutus"})
public class PlutusDBConfig {
    @Bean(name = "plutusDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.plutusdb")
    public DataSource dataSource() {
        return DataSourceBuilder.create().build();
    }

    @Bean(name = "plutusEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean plutusEntityManagerFactory(
            EntityManagerFactoryBuilder builder, @Qualifier("plutusDataSource") DataSource dataSource) {
        return builder.dataSource(dataSource)
                .packages("com.pinelabs.instore.configMigration.repository.plutus.entity")
                .persistenceUnit("plutus")
                .build();
    }

    @Bean(name = "plutusTransactionManager")
    public PlatformTransactionManager plutusTransactionManager(
            @Qualifier("plutusEntityManagerFactory") EntityManagerFactory plutusEntityManagerFactory) {
        return new JpaTransactionManager(plutusEntityManagerFactory);
    }
}

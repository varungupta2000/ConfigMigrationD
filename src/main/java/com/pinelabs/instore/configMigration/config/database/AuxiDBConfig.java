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
@EnableJpaRepositories(entityManagerFactoryRef = "auxiEntityManagerFactory",
        transactionManagerRef = "auxiTransactionManager",
        basePackages = {"com.pinelabs.instore.configMigration.repository.auxi"})
public class AuxiDBConfig {
    @Bean(name = "auxiDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.auxidb")
    public DataSource dataSource() {
        return DataSourceBuilder.create().build();
    }

    @Bean(name = "auxiEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean auxiEntityManagerFactory(
            EntityManagerFactoryBuilder builder, @Qualifier("auxiDataSource") DataSource dataSource) {
        return builder.dataSource(dataSource)
                .packages("com.pinelabs.instore.configMigration.repository.auxi.entity")
                .persistenceUnit("auxi")
                .build();
    }

    @Bean(name = "auxiTransactionManager")
    public PlatformTransactionManager auxiTransactionManager(
            @Qualifier("auxiEntityManagerFactory") EntityManagerFactory auxiEntityManagerFactory) {
        return new JpaTransactionManager(auxiEntityManagerFactory);
    }
}

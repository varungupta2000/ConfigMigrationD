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
@EnableJpaRepositories(entityManagerFactoryRef = "masterAppEntityManagerFactory",
        transactionManagerRef = "masterAppTransactionManager",
        basePackages = {"com.pinelabs.instore.configMigration.repository.masterapp"})
public class MasterAppDBConfig {

    @Bean(name = "masterAppDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.masterappdb")
    public DataSource dataSource() {
        return DataSourceBuilder.create().build();
    }

    @Bean(name = "masterAppEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean masterAppEntityManagerFactory(
            EntityManagerFactoryBuilder builder, @Qualifier("masterAppDataSource") DataSource dataSource) {
        return builder.dataSource(dataSource)
                .packages("com.pinelabs.instore.configMigration.repository.masterapp.entity")
                .persistenceUnit("masterapp")
                .build();
    }

    @Bean(name = "masterAppTransactionManager")
    public PlatformTransactionManager masterAppTransactionManager(
            @Qualifier("masterAppEntityManagerFactory") EntityManagerFactory masterAppEntityManagerFactory) {
        return new JpaTransactionManager(masterAppEntityManagerFactory);
    }
}

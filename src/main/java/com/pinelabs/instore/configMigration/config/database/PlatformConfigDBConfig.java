package com.pinelabs.instore.configMigration.config.database;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.persistence.EntityManagerFactory;
import javax.sql.DataSource;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(entityManagerFactoryRef = "platformConfigEntityManagerFactory",
        transactionManagerRef = "platformConfigTransactionManager",
        basePackages = {"com.pinelabs.instore.configMigration.repository.platformConfig"})
public class PlatformConfigDBConfig {
    @Primary
    @Bean(name = "platformConfigDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.platformconfigdb")
    public DataSource dataSource() {
        return DataSourceBuilder.create().build();
    }

    @Primary
    @Bean(name = "platformConfigEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean platformConfigEntityManagerFactory(
            EntityManagerFactoryBuilder builder, @Qualifier("platformConfigDataSource") DataSource dataSource) {
        return builder.dataSource(dataSource)
                .packages("com.pinelabs.instore.configMigration.repository.platformConfig.entity")
                .persistenceUnit("platformconfig")
                .build();
    }

    @Primary
    @Bean(name = "platformConfigTransactionManager")
    public PlatformTransactionManager platformConfigTransactionManager(
            @Qualifier("platformConfigEntityManagerFactory") EntityManagerFactory platformConfigEntityManagerFactory) {
        return new JpaTransactionManager(platformConfigEntityManagerFactory);
    }

}

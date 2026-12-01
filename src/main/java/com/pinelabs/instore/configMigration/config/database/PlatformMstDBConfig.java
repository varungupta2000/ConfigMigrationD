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
@EnableJpaRepositories(entityManagerFactoryRef = "platformMstEntityManagerFactory",
        transactionManagerRef = "platformMstTransactionManager",
        basePackages = {"com.pinelabs.instore.configMigration.repository.platformmst"})
public class PlatformMstDBConfig {

    @Bean(name = "platformMstDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.platformmstdb")
    public DataSource dataSource() {
        return DataSourceBuilder.create().build();
    }

    @Bean(name = "platformMstEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean platformMstEntityManagerFactory(
            EntityManagerFactoryBuilder builder, @Qualifier("platformMstDataSource") DataSource dataSource) {
        return builder.dataSource(dataSource)
                .packages("com.pinelabs.instore.configMigration.repository.platformmst.entity")
                .persistenceUnit("platformmst")
                .build();
    }

    @Bean(name = "platformMstTransactionManager")
    public PlatformTransactionManager platformMstTransactionManager(
            @Qualifier("platformMstEntityManagerFactory") EntityManagerFactory platformMstEntityManagerFactory) {
        return new JpaTransactionManager(platformMstEntityManagerFactory);
    }
}

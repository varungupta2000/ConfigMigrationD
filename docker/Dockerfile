FROM eclipse-temurin:11-jdk
ARG ACTIVE_PROFILE=prod
ENV ENV_ACTIVE_PROFILE=$ACTIVE_PROFILE
ENV TZ=Asia/Kolkata
WORKDIR /usr/src
COPY build/libs/Instore_ConfigMigrationD-1.0.2.jar /usr/src/
COPY docker/application-${ENV_ACTIVE_PROFILE}.properties /usr/src/
COPY docker/log4j2.xml /usr/src/
COPY docker/dqrsyncdata.txt /usr/src/
CMD ["java", "-jar", "-Dspring.profiles.active=${ENV_ACTIVE_PROFILE}", "-Djasypt.encryptor.password=p!neL@bs", "-Dlogging.config=/usr/src/log4j2.xml", "-Dspring.config.location=/usr/src/application-${ENV_ACTIVE_PROFILE}.properties", "/usr/src/Instore_ConfigMigrationD-1.0.2.jar"]

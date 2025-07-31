# sber_ku_integration

Репозиторий с учебными примерами для курса "Интеграция микросервисов на Java"

## Запуск Базы Данных
База данных одна на все проекты, используется postgresql версии 16.2.
Исходно в контейнере, но можно свою поднять отдельно

Контейнер описан в docker-compose.yaml, параметры в .env

Запуск
    
    docker-compose up -d

База проливается с помощью maven:liquibase-plugin
    
    ./run_liquibase_on_db.sh

Если Windows - то можно взять строку 

    mvn org.liquibase:liquibase-maven-plugin:update \
    -Dliquibase.url="${DB_URL}&currentSchema=${DB_SCHEMA}" \
    -Dliquibase.changeLogFile=src/main/resources/db/changelog.xml \
    -Dliquibase.username="${DB_USER}" \
    -Dliquibase.password="${DB_PASS}" \
    -Dliquibase.driver=org.postgresql.Driver

и заполнить параметрами из .env
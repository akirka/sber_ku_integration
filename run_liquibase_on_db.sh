#!/usr/bin/env sh

CWD=$(pwd)

# load variables from .env file
echo "Loading env variables"
export $(cat ./.env | grep -v ^# | xargs) >/dev/null

echo "=========================="
echo "Run liquibase for DB"
echo "=========================="
cd "${CWD}/sample-db-migration"
mvn org.liquibase:liquibase-maven-plugin:update \
-Dliquibase.url="${DB_URL}&currentSchema=${DB_SCHEMA}" \
-Dliquibase.changeLogFile=src/main/resources/db/changelog.xml \
-Dliquibase.username="${DB_USER}" \
-Dliquibase.password="${DB_PASS}" \
-Dliquibase.driver=org.postgresql.Driver
echo "=========================="
echo "Completed liquibase for DB"
echo "=========================="
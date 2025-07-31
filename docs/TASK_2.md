# Задача 2. Генерация API

## Создание контракта   
Сделать файл users.yaml с описанием получения информации о пользователе по user/info
Удобно использовать создание файла нужного формата из IDE и дальше детализировать

! Можно использовать уже готовый users_api.yaml

## Подключить генерацию
В mvn проекта добавить библиотеки:

    <dependency>
        <groupId>jakarta.validation</groupId>
        <artifactId>jakarta.validation-api</artifactId>
        <version>3.1.1</version>
    </dependency>

    <dependency>
        <groupId>io.swagger.core.v3</groupId>
        <artifactId>swagger-annotations</artifactId>
        <version>2.2.34</version>
    </dependency>

И плагин

    <plugin>
        <groupId>org.openapitools</groupId>
        <artifactId>openapi-generator-maven-plugin</artifactId>
        <!-- RELEASE_VERSION -->
        <version>7.14.0</version>
        <!-- /RELEASE_VERSION -->
        <executions>
            <execution>
                <goals>
                    <goal>generate</goal>
                </goals>
                <configuration>
                    <inputSpec>${project.basedir}/src/main/resources/api/users_api.yaml</inputSpec>
                    <generatorName>spring</generatorName>
                    <apiPackage>ru.itvitality.api</apiPackage>
                    <modelPackage>ru.itvitality.model</modelPackage>
                    <configOptions>
                        <sourceFolder>src/gen/java/main</sourceFolder>
                        <useSpringBoot3>true</useSpringBoot3>
                        <useTags>true</useTags>
                        <interfaceOnly>true</interfaceOnly>
                        <dateLibrary>java8</dateLibrary>
                        <documentationProvider>none</documentationProvider>
                        <skipDefaultInterface>true</skipDefaultInterface>
                        <openApiNullable>false</openApiNullable>
                        <requestMappingMode>none</requestMappingMode>
                        <serializableModel>false</serializableModel>
                        <useResponseEntity>false</useResponseEntity>
                        <containerDefaultToNull>true</containerDefaultToNull>
                    </configOptions>
                </configuration>
            </execution>
        </executions>
    </plugin>

## Реализация
Найти сгенеренный код, сделать для него реализацию. 
Пользователя брать из SecurityContext
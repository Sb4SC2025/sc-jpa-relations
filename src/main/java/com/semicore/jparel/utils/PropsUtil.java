package com.semicore.jparel.utils;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource("classpath:scecom.properties") // Specify the properties file to load
public class PropsUtil {
    @Value("${scecom.app.name}") // Injecting application name from properties file
    // using SPEL - Spring Expression Language
    private String applicationName;

    @Value("${scecom.app.version:0.0.0}") // Injecting application version from properties file
    private String applicationVersion;
    @Value("${scecom.app.description}") // Injecting application description from properties file
    private String applicationDescription;
    @Value("${scecom.message:dummy-message}") // Injecting a custom message from properties file
    private String message;


    public String getApplicationName() {
        return applicationName;
    }

    public void setApplicationName(String applicationName) {
        this.applicationName = applicationName;
    }

    public String getApplicationVersion() {
        return applicationVersion;
    }

    public void setApplicationVersion(String applicationVersion) {
        this.applicationVersion = applicationVersion;
    }

    public String getApplicationDescription() {
        return applicationDescription;
    }

    public void setApplicationDescription(String applicationDescription) {
        this.applicationDescription = applicationDescription;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

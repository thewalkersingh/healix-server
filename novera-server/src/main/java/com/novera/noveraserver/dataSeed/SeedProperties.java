package com.novera.noveraserver.dataSeed;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "app.seed")
@Getter
@Setter
public class SeedProperties {
	
	private boolean students;
	private boolean teachers;
	private boolean courses;
	
}
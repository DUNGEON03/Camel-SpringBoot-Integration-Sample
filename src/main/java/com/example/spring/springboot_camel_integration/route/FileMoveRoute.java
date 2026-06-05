package com.example.spring.springboot_camel_integration.route;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class FileMoveRoute extends RouteBuilder{

	@Override
	public void configure() throws Exception {
		from("file:Z:\\EclipseWorkspace\\FileMove")
		.log("Processing file :${file:name}")
		.to("file:Z:\\EclipseWorkspace\\FileMove\\DestionationFolder");
	}

}

package com.example.spring.springboot_camel_integration.controller;

import org.apache.camel.ProducerTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/files")
public class FileMoveController {

	@Autowired
	private ProducerTemplate producerTemplate ;
	
	@PostMapping("/move")
	public String moveFile() {
		producerTemplate.sendBody("file:Z:\\EclipseWorkspace\\FileMove", "Moving Sample Content");
		return "Files Moved to the destination folder";
	}
}

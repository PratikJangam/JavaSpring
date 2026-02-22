package com.pratik.module1Introduction;

import com.pratik.module1Introduction.Impl.EmailNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {

	//@Autowired
//	final NotificationService notificationServiceObj; // Dependency Injection (Field Injection)
//
//	public Module1IntroductionApplication(NotificationService notificationServiceObj){
//		this.notificationServiceObj = notificationServiceObj; // Constructor DI -- Preferred
//	}

	public static void main(String[] args) {

		SpringApplication.run(Module1IntroductionApplication.class, args);
	}

	@Autowired
	Map<String, NotificationService> notificationServiceMap =  new HashMap<>();

	@Override
	public void run(String... args) throws Exception {
		//notificationServiceObj.send("hello");

		for (var notificationService: notificationServiceMap.entrySet()){
			System.out.println(notificationService.getKey());
			notificationService.getValue().send(" Hello");
		}

	}
}

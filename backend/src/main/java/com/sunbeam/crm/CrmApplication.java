package com.sunbeam.crm;

import com.sunbeam.crm.entity.Role;
import com.sunbeam.crm.entity.Users;
import com.sunbeam.crm.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
@EnableAsync
public class CrmApplication {

	public static void main(String[] args) {
		SpringApplication.run(CrmApplication.class, args);
	}

	// @Bean
	// CommandLineRunner init(UserRepository repo, PasswordEncoder encoder) {
	// 	return args -> {
	// 		if(repo.findByEmail("jui@gmail.com").isEmpty()) {
	// 			Users admin = new Users();
	// 			admin.setEmail("jui@gmail.com");
	// 			admin.setPassword(encoder.encode("jui005"));
	// 			admin.setRole(Role.ADMIN);
	// 			repo.save(admin);
	// 		}
	// 	};
	// }



}


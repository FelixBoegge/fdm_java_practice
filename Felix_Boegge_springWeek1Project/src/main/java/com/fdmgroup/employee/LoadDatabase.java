package com.fdmgroup.employee;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.fdmgroup.employee.model.Employee;
import com.fdmgroup.employee.repository.EmployeeRepository;

@Configuration
public class LoadDatabase {

	@Bean
	CommandLineRunner initDatabase(EmployeeRepository repo) {
		DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		return args -> {
			Employee emp1 = new Employee("Lukas", "Bögge", LocalDate.parse("11-04-2020", format), "55 Rue du Faubourg Saint-Honore");
			Employee emp2 = new Employee("Yasmym", "Rodrigues", LocalDate.parse("13-06-2019", format), "Beco da Lapa 18");
			Employee emp3 = new Employee("Felix", "Bögge", LocalDate.parse("08-12-2021", format), "1167 Sunset Bv.");
			Employee emp4 = new Employee("Rob", "Stark", LocalDate.parse("15-07-2022", format), "Winterfell");
			
			repo.save(emp1);
			repo.save(emp2);
			repo.save(emp3);
			repo.save(emp4);
		};
	}
}

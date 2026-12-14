package com.example.employeemanagement;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
		"spring.datasource.url=jdbc:h2:mem:employee_management",
		"spring.sql.init.mode=never",
		"spring.jpa.hibernate.ddl-auto=create-drop"
})
class EmployeeManagementApplicationTests {

	@Test
	void contextLoads() {
	}

}

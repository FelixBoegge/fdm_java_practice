package com.fdmgroup.employee.controller;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.fdmgroup.employee.model.Employee;
import com.fdmgroup.employee.service.EmployeeService;

@SpringBootTest
@AutoConfigureMockMvc
class EmployeeControllerTest {
	
	@Autowired EmployeeController employeeController;
	@Autowired MockMvc mockMvc;
	
	// mock dependencies
	@MockBean EmployeeService mockService;
	@MockBean Employee mockEmployee;
	@MockBean List<Employee> mockEmployeeList;
	
	//----------------------------------------------------------------------------------------------------------------
	// test if correct service is called for given request
	@Test
	void test_GETrequestToShowEmployees_callsListAllFromService() throws Exception {
		mockMvc.perform(MockMvcRequestBuilders.get("/show-employees"));
		verify(mockService).listAll();
	}
	
	@Test
	void test_POSTrequestToSubmitNewEmloyee_callsAddEmployeeFromService() throws Exception {
		mockMvc.perform(MockMvcRequestBuilders.post("/submit-new-employee").flashAttr("employee", mockEmployee));
		verify(mockService).addEmployee(mockEmployee);
	}
	
	@Test
	void test_GETrequestToDeleteEmployee_callsDeleteEmployeeWithCorrectIDFromService() throws Exception {
		mockMvc.perform(MockMvcRequestBuilders.get("/delete-employee").param("id", "1000"));
		verify(mockService).deleteEmployee(1000);
	}
	
	@Test
	void test_POSTrequestToSubmitEditedEmployee_callsUpdateEmployeeWithCorrectEmployeeFromService() throws Exception {
		mockMvc.perform(MockMvcRequestBuilders.post("/submit-edit-employee").flashAttr("employee", mockEmployee));
		verify(mockService).updateEmployee(mockEmployee);
	}
	
	@Test
	void test_POSTrequestToShowEmployeesWithAddress_callsFindByAddressFromService() throws Exception {
		mockMvc.perform(MockMvcRequestBuilders.post("/search-by-address").param("address", "someAddress"));
		verify(mockService).findByAddress("someAddress");
	}
	
	@Test
	void test_POSTrequestToShowEmployeesWithFullName_callsFindByFullNameFromService() throws Exception {
		mockMvc.perform(MockMvcRequestBuilders.post("/search-by-fullName").param("fullName", "someFullName"));
		verify(mockService).findByFullName("someFullName");
	}
	
	//----------------------------------------------------------------------------------------------------------------
	// test if the correct page is displayed for a given request
	@Test
	void test_GETrequestToShowEmployees_displaysShowEmployeesPage() throws Exception {
		mockMvc.perform(MockMvcRequestBuilders.get("/show-employees"))
			.andExpect(MockMvcResultMatchers
					.view()
					.name("showEmployees"));
	}
	
	@Test
	void test_GETrequestToShowAddEmployeeForm_displaysAddEmployeePage() throws Exception {
		mockMvc.perform(MockMvcRequestBuilders.get("/add-employee"))
			.andExpect(MockMvcResultMatchers
					.view()
					.name("addEmployee"));
	}
	
	@Test
	void test_GETrequestToShowEditEmployeeForm_displaysEditEmployeePage() throws Exception {
		when(mockService.getEmployee(1000)).thenReturn(mockEmployee);
		mockMvc.perform(MockMvcRequestBuilders.get("/edit-employee").param("id", "1000"))
				.andExpect(MockMvcResultMatchers
					.view()
					.name("editEmployee"));
	}
	
	@Test
	void test_POSTrequestToHandleSubmitNewEmployee_RedirectsToShowEmployees_whenAddEmployeeSuccessfully() throws Exception {
		when(mockService.addEmployee(mockEmployee)).thenReturn(mockEmployee);
		mockMvc.perform(MockMvcRequestBuilders.post("/submit-new-employee")
				.flashAttr("employee", mockEmployee))
				.andExpect(MockMvcResultMatchers
						.view()
						.name("redirect:/show-employees"));
	}
	
	@Test
	void test_POSTrequestToHandleSubmitEditedEmployee_RedirectsToShowEmployees_whenEditEmployeeSuccessfully() throws Exception {
		when(mockService.updateEmployee(mockEmployee)).thenReturn(mockEmployee);
		mockMvc.perform(MockMvcRequestBuilders.post("/submit-edit-employee")
				.flashAttr("employee", mockEmployee))
				.andExpect(MockMvcResultMatchers
						.view()
						.name("redirect:/show-employees"));
	}

}

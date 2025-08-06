package com.example.demo.controller;

import com.example.demo.dto.EmployeePojo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
class EmployeeControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreateAndGetEmployee() throws Exception {
        EmployeePojo pojo = new EmployeePojo(null, "Test User", "test@example.com", "IT");
        String json = objectMapper.writeValueAsString(pojo);
        // Create employee
        mockMvc.perform(MockMvcRequestBuilders.post("/api/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.name").value("Test User"));
        // Get all employees
        mockMvc.perform(MockMvcRequestBuilders.get("/api/employees"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].name").value("Test User"));
    }

    @Test
    void testGetEmployeeById_NotFound() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/employees/999"))
                .andExpect(MockMvcResultMatchers.status().isNotFound());
    }

    @Test
    void testSearchEmployees() throws Exception {
        // Add employee
        EmployeePojo pojo = new EmployeePojo(null, "Search User", "search@example.com", "HR");
        String json = objectMapper.writeValueAsString(pojo);
        mockMvc.perform(MockMvcRequestBuilders.post("/api/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(MockMvcResultMatchers.status().isOk());
        // Search by name
        mockMvc.perform(MockMvcRequestBuilders.get("/api/employees/search?name=Search User"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.content[0].name").value("Search User"));
    }

    @Test
    void testUpdateEmployee() throws Exception {
        // Create employee
        EmployeePojo pojo = new EmployeePojo(null, "Update User", "update@example.com", "IT");
        String json = objectMapper.writeValueAsString(pojo);
        String response = mockMvc.perform(MockMvcRequestBuilders.post("/api/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andReturn().getResponse().getContentAsString();
        EmployeePojo created = objectMapper.readValue(response, EmployeePojo.class);
        // Update employee
        created.setName("Updated Name");
        String updatedJson = objectMapper.writeValueAsString(created);
        mockMvc.perform(MockMvcRequestBuilders.put("/api/employees/" + created.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(updatedJson))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.name").value("Updated Name"));
    }

    @Test
    void testDeleteEmployee() throws Exception {
        // Create employee
        EmployeePojo pojo = new EmployeePojo(null, "Delete User", "delete@example.com", "IT");
        String json = objectMapper.writeValueAsString(pojo);
        String response = mockMvc.perform(MockMvcRequestBuilders.post("/api/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andReturn().getResponse().getContentAsString();
        EmployeePojo created = objectMapper.readValue(response, EmployeePojo.class);
        // Delete employee
        mockMvc.perform(MockMvcRequestBuilders.delete("/api/employees/" + created.getId()))
                .andExpect(MockMvcResultMatchers.status().isNoContent());
        // Verify deletion
        mockMvc.perform(MockMvcRequestBuilders.get("/api/employees/" + created.getId()))
                .andExpect(MockMvcResultMatchers.status().isNotFound());
    }
}

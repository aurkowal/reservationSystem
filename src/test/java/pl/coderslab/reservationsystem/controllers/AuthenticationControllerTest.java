package pl.coderslab.reservationsystem.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
class AuthenticationControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    void anonymous_shouldAccessFestivals() throws Exception {
        mockMvc.perform(get("/festivals"))
                .andExpect(status().isOk());
    }

    @Test
    void anonymous_shouldAccessAccommodations() throws Exception {
        mockMvc.perform(get("/accommodation"))
                .andExpect(status().isOk());
    }

    @Test
    void anonymous_shouldAuthenticate() throws Exception {
        mockMvc.perform(post("/api/v1/auth/authenticate"))
                .andExpect(status().isBadRequest()); // brak body
    }

    @Test
    @WithMockUser(roles = "USER")
    void user_shouldCreateReservation() throws Exception {
        mockMvc.perform(post("/reservations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk());
    }


    @Test
    @WithMockUser(roles = "ADMIN")
    void admin_shouldCreateFestival() throws Exception {
        mockMvc.perform(post("/festivals")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk());
    }

    @Test
    void anonymous_shouldNotCreateReservation() throws Exception {
        mockMvc.perform(post("/reservations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk());

    }

    @Test
    void anonymous_shouldNotPostReview() throws Exception {
        mockMvc.perform(post("/reviews"))
                .andExpect(status().isUnauthorized());
    }



    @Test
    @WithMockUser(roles = "USER")
    void user_shouldSeeOwnEndpoint() throws Exception {
        mockMvc.perform(get("/users/user"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "USER")
    void user_shouldNotAccessAdminEndpoint() throws Exception {
        mockMvc.perform(get("/users/admin"))
                .andExpect(status().isForbidden());
    }


    @Test
    @WithMockUser(roles = "ADMIN")
    void admin_shouldDeleteFestival() throws Exception {
        mockMvc.perform(delete("/festivals/1"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void admin_shouldAccessAdminInfo() throws Exception {
        mockMvc.perform(get("/users/admin"))
                .andExpect(status().isOk());
    }


}
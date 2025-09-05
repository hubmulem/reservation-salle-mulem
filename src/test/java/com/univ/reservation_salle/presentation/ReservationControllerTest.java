package com.univ.reservation_salle.presentation;

import com.univ.reservation_salle.service.ReservationService;
import com.univ.reservation_salle.service.SalleService;
import com.univ.reservation_salle.service.UtilisateurService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.mock;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ReservationController.class)
class ReservationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @TestConfiguration
    static class TestConfig {
        @Bean
        ReservationService reservationService() {
            return mock(ReservationService.class);
        }

        @Bean
        UtilisateurService utilisateurService() {
            return mock(UtilisateurService.class);
        }

        @Bean
        SalleService salleService() {
            return mock(SalleService.class);
        }
    }

    @Test
    void testListReservations() throws Exception {
        mockMvc.perform(get("/reservations"))
                .andExpect(status().isOk());
    }
}

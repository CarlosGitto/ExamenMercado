package org.example.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.dto.MutantRequest;
import org.example.dto.StatsResponse;
import org.example.service.MutantService;
import org.example.service.StatsService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class MutantControllerTest {

    private MockMvc mockMvc;
    private MutantService mutantService;
    private StatsService statsService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        mutantService = mock(MutantService.class);
        statsService = mock(StatsService.class);

        MutantController controller = new MutantController(mutantService, statsService);

        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void testMutantReturns200() throws Exception {
        when(mutantService.process(any())).thenReturn(true);

        MutantRequest req = new MutantRequest(List.of("AAAA", "CCCC", "TTTT", "GGGG"));

        mockMvc.perform(post("/mutant")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk());
    }

    @Test
    void testHumanReturns403() throws Exception {
        when(mutantService.process(any())).thenReturn(false);

        MutantRequest req = new MutantRequest(List.of(
                "ATGCGA",
                "CAGTGC",
                "TTATTT",
                "AGACGG",
                "GCGTCA",
                "TCACTG"));

        mockMvc.perform(post("/mutant")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isForbidden());
    }

    @Test
    void testInvalidInputReturns400() throws Exception {
        // matriz no NxN -> violación de @ValidDna
        MutantRequest req = new MutantRequest(List.of("ATGC", "CAGT", "TTATG"));

        mockMvc.perform(post("/mutant")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testStatsReturns200() throws Exception {
        when(statsService.getStats())
                .thenReturn(new StatsResponse(40, 100, 0.4));

        mockMvc.perform(get("/stats"))
                .andExpect(status().isOk());
    }
}

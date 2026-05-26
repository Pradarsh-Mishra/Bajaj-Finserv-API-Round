package com.bajaj.bfhl.service;

import com.bajaj.bfhl.dto.BFHLRequestDTO;
import com.bajaj.bfhl.dto.BFHLResponseDTO;
import com.bajaj.bfhl.service.impl.BFHLServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

public class BFHLServiceTests {

    private BFHLService bfhlService;

    @BeforeEach
    public void setUp() {
        bfhlService = new BFHLServiceImpl();
    }

    @Test
    public void testExampleA() {
        BFHLRequestDTO request = new BFHLRequestDTO(Arrays.asList("a", "1", "334", "4", "R", "$"));
        BFHLResponseDTO response = bfhlService.processData(request);

        assertTrue(response.getIs_success());
        assertEquals("pradarsh_kumar_mishra_15092003", response.getUser_id());
        assertEquals("pradarsh.kumar@xyz.com", response.getEmail());
        assertEquals("21BCE10223", response.getRoll_number());
        
        assertEquals(Arrays.asList("1"), response.getOdd_numbers());
        assertEquals(Arrays.asList("334", "4"), response.getEven_numbers());
        assertEquals(Arrays.asList("A", "R"), response.getAlphabets());
        assertEquals(Arrays.asList("$"), response.getSpecial_characters());
        assertEquals("339", response.getSum());
        assertEquals("Ra", response.getConcat_string());
    }

    @Test
    public void testExampleC() {
        BFHLRequestDTO request = new BFHLRequestDTO(Arrays.asList("A", "ABCD", "DOE"));
        BFHLResponseDTO response = bfhlService.processData(request);

        assertTrue(response.getIs_success());
        assertTrue(response.getOdd_numbers().isEmpty());
        assertTrue(response.getEven_numbers().isEmpty());
        assertEquals(Arrays.asList("A", "ABCD", "DOE"), response.getAlphabets());
        assertTrue(response.getSpecial_characters().isEmpty());
        assertEquals("0", response.getSum());
        assertEquals("EoDdCbAa", response.getConcat_string());
    }

    @Test
    public void testEdgeCasesAndLargeNumbers() {
        BFHLResponseDTO nullResponse = bfhlService.processData(null);
        assertFalse(nullResponse.getIs_success());

        BFHLRequestDTO request = new BFHLRequestDTO(Arrays.asList("  999999999999999999999999999999999999999  ", "2", "  #  "));
        BFHLResponseDTO response = bfhlService.processData(request);

        assertTrue(response.getIs_success());
        assertEquals(Arrays.asList("999999999999999999999999999999999999999"), response.getOdd_numbers());
        assertEquals(Arrays.asList("2"), response.getEven_numbers());
        assertEquals(Arrays.asList("#"), response.getSpecial_characters());
        assertEquals("1000000000000000000000000000000000000001", response.getSum());
    }
}

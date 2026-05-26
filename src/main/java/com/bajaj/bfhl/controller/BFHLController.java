package com.bajaj.bfhl.controller;

import com.bajaj.bfhl.dto.BFHLRequestDTO;
import com.bajaj.bfhl.dto.BFHLResponseDTO;
import com.bajaj.bfhl.service.BFHLService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;

@RestController
@RequestMapping("/bfhl")
@CrossOrigin(origins = "*")
public class BFHLController {

    private final BFHLService bfhlService;

    public BFHLController(BFHLService bfhlService) {
        this.bfhlService = bfhlService;
    }

    @PostMapping
    public ResponseEntity<BFHLResponseDTO> processRequest(@RequestBody(required = false) BFHLRequestDTO request) {
        try {
            BFHLResponseDTO result = bfhlService.processData(request);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            BFHLResponseDTO errorResponse = new BFHLResponseDTO();
            errorResponse.setIs_success(false);
            errorResponse.setUser_id("pradarsh_kumar_mishra_15092003");
            errorResponse.setEmail("pradarsh.kumar@xyz.com");
            errorResponse.setRoll_number("21BCE10223");
            errorResponse.setOdd_numbers(Collections.emptyList());
            errorResponse.setEven_numbers(Collections.emptyList());
            errorResponse.setAlphabets(Collections.emptyList());
            errorResponse.setSpecial_characters(Collections.emptyList());
            errorResponse.setSum("0");
            errorResponse.setConcat_string("");
            return ResponseEntity.ok(errorResponse);
        }
    }
}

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
    public ResponseEntity<BFHLResponseDTO> processRequest(
            @RequestBody(required = false) BFHLRequestDTO request) {

        try {
            return ResponseEntity.ok(bfhlService.processData(request));

        } catch (Exception ex) {

            BFHLResponseDTO response = new BFHLResponseDTO();

            response.setIs_success(false);
            response.setUser_id("pradarsh_kumar_mishra_15092003");
            response.setEmail("pradarsh.kumar@xyz.com");
            response.setRoll_number("21BCE10223");

            response.setOdd_numbers(Collections.emptyList());
            response.setEven_numbers(Collections.emptyList());
            response.setAlphabets(Collections.emptyList());
            response.setSpecial_characters(Collections.emptyList());

            response.setSum("0");
            response.setConcat_string("");

            return ResponseEntity.ok(response);
        }
    }
}

package com.bajaj.bfhl.service.impl;

import com.bajaj.bfhl.dto.BFHLRequestDTO;
import com.bajaj.bfhl.dto.BFHLResponseDTO;
import com.bajaj.bfhl.service.BFHLService;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class BFHLServiceImpl implements BFHLService {

    @Override
    public BFHLResponseDTO processData(BFHLRequestDTO requestDTO) {
        BFHLResponseDTO response = new BFHLResponseDTO();
        
        response.setUser_id("pradarsh_kumar_mishra_15092003");
        response.setEmail("pradarsh.kumar@xyz.com");
        response.setRoll_number("21BCE10223");

        if (requestDTO == null || requestDTO.getData() == null) {
            response.setIs_success(false);
            response.setOdd_numbers(Collections.emptyList());
            response.setEven_numbers(Collections.emptyList());
            response.setAlphabets(Collections.emptyList());
            response.setSpecial_characters(Collections.emptyList());
            response.setSum("0");
            response.setConcat_string("");
            return response;
        }

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        BigInteger runningSum = BigInteger.ZERO;
        StringBuilder alphabetBuilder = new StringBuilder();

        for (String s : requestDTO.getData()) {
            if (s == null) {
                continue;
            }
            
            for (int i = 0; i < s.length(); i++) {
                char ch = s.charAt(i);
                if (Character.isLetter(ch)) {
                    alphabetBuilder.append(ch);
                }
            }

            String trimmed = s.trim();
            if (trimmed.isEmpty()) {
                continue;
            }

            if (isNumeric(trimmed)) {
                BigInteger val = new BigInteger(trimmed);
                if (val.mod(BigInteger.TWO).equals(BigInteger.ZERO)) {
                    evenNumbers.add(trimmed);
                } else {
                    oddNumbers.add(trimmed);
                }
                runningSum = runningSum.add(val);
            } else if (isAlphabetic(trimmed)) {
                alphabets.add(trimmed.toUpperCase());
            } else if (isSpecialCharacter(trimmed)) {
                specialCharacters.add(trimmed);
            }
        }

        String combined = alphabetBuilder.toString();
        String reversed = new StringBuilder(combined).reverse().toString();
        StringBuilder alternatingCaps = new StringBuilder();
        for (int i = 0; i < reversed.length(); i++) {
            char ch = reversed.charAt(i);
            if (i % 2 == 0) {
                alternatingCaps.append(Character.toUpperCase(ch));
            } else {
                alternatingCaps.append(Character.toLowerCase(ch));
            }
        }

        response.setIs_success(true);
        response.setOdd_numbers(oddNumbers);
        response.setEven_numbers(evenNumbers);
        response.setAlphabets(alphabets);
        response.setSpecial_characters(specialCharacters);
        response.setSum(runningSum.toString());
        response.setConcat_string(alternatingCaps.toString());

        return response;
    }

    private boolean isNumeric(String s) {
        return s.matches("^[+-]?\\d+$");
    }

    private boolean isAlphabetic(String s) {
        return s.matches("^[a-zA-Z]+$");
    }

    private boolean isSpecialCharacter(String s) {
        return s.matches("^[^a-zA-Z0-9]+$");
    }
}

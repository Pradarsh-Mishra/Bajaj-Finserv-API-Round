package com.bajaj.bfhl.service;

import com.bajaj.bfhl.dto.BFHLRequestDTO;
import com.bajaj.bfhl.dto.BFHLResponseDTO;

public interface BFHLService {
    BFHLResponseDTO processData(BFHLRequestDTO requestDTO);
}

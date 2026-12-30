
package com.aiwize.finance.service;

import java.util.List;

import com.aiwize.finance.dto.request.EmiScheduleRequestDTO;
import com.aiwize.finance.dto.response.EmiScheduleResponseDTO;

public interface EmiScheduleService {

    EmiScheduleResponseDTO createEmiSchedule(
            EmiScheduleRequestDTO requestDTO);

    List<EmiScheduleResponseDTO> getAllEmiSchedules();

    EmiScheduleResponseDTO getEmiScheduleById(Long emiId);

    EmiScheduleResponseDTO updateEmiSchedule(
            Long emiId, EmiScheduleRequestDTO requestDTO);

    void deleteEmiSchedule(Long emiId);

    List<EmiScheduleResponseDTO> getEmiSchedulesByLoanId(Long loanId);
}

package com.smartward.smartward.dto;

import lombok.Data;
import java.util.List;

@Data
public class EligibilityResponse {

    private String recommendedWard;

    private Integer coveredDays;

    private Integer extraDays;

    private Boolean fullyCovered;

    private List<String> alternativeFullyCoveredWards;

    private Double wardDailyCost;
private Double insuranceDailyLimit;
private Double patientDailyPayable;
}
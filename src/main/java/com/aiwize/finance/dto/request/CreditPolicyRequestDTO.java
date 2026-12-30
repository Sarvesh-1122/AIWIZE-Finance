
package com.aiwize.finance.dto.request;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CreditPolicyRequestDTO {

    @NotBlank(message = "Policy name is required")
    @Size(max = 100)
    private String policyName;

    @NotBlank(message = "Policy code is required")
    @Size(max = 30)
    private String policyCode;

    @NotNull(message = "Minimum loan amount is required")
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal minLoanAmount;

    @NotNull(message = "Maximum loan amount is required")
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal maxLoanAmount;

    @NotNull(message = "Interest rate is required")
    @DecimalMin("0.0")
    @DecimalMax("100.0")
    private BigDecimal interestRate;

    @NotNull(message = "Minimum credit score is required")
    @Min(300)
    private Integer minCreditScore;

    @NotNull(message = "Maximum tenure is required")
    @Min(1)
    private Integer maxTenureMonths;

    private Boolean active = true;

    public CreditPolicyRequestDTO() {
    }

    public String getPolicyName() {
        return policyName;
    }

    public void setPolicyName(String policyName) {
        this.policyName = policyName;
    }

    public String getPolicyCode() {
        return policyCode;
    }

    public void setPolicyCode(String policyCode) {
        this.policyCode = policyCode;
    }

    public BigDecimal getMinLoanAmount() {
        return minLoanAmount;
    }

    public void setMinLoanAmount(BigDecimal minLoanAmount) {
        this.minLoanAmount = minLoanAmount;
    }

    public BigDecimal getMaxLoanAmount() {
        return maxLoanAmount;
    }

    public void setMaxLoanAmount(BigDecimal maxLoanAmount) {
        this.maxLoanAmount = maxLoanAmount;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }

    public Integer getMinCreditScore() {
        return minCreditScore;
    }

    public void setMinCreditScore(Integer minCreditScore) {
        this.minCreditScore = minCreditScore;
    }

    public Integer getMaxTenureMonths() {
        return maxTenureMonths;
    }

    public void setMaxTenureMonths(Integer maxTenureMonths) {
        this.maxTenureMonths = maxTenureMonths;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}

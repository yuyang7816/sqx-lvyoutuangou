package com.sqx.travel.policy.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author chengming
 * @since 2025/12/18
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RuleWithDeadline {

    private LocalDateTime deadline;
    private BigDecimal amount;
}

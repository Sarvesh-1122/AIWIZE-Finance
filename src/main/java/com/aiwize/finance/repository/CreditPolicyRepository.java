
package com.aiwize.finance.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aiwize.finance.entity.CreditPolicy;

@Repository
public interface CreditPolicyRepository extends JpaRepository<CreditPolicy, Long> {

    boolean existsByPolicyCode(String policyCode);

}

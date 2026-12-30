
package com.aiwize.finance.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aiwize.finance.entity.Branch;

@Repository
public interface BranchRepository extends JpaRepository<Branch, Long> {

}

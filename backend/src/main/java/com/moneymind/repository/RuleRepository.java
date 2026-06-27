package com.moneymind.repository;

import com.moneymind.entity.Rule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RuleRepository extends JpaRepository<Rule, Long> {
    List<Rule> findByIsActiveTrueOrderByPriorityDesc();
    List<Rule> findByConditionType(String conditionType);
}

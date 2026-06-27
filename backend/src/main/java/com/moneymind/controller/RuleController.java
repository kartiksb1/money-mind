package com.moneymind.controller;

import com.moneymind.entity.Rule;
import com.moneymind.repository.RuleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/rules")
@RequiredArgsConstructor
public class RuleController {

    private final RuleRepository ruleRepository;

    @GetMapping
    public ResponseEntity<List<Rule>> getAllRules() {
        return ResponseEntity.ok(ruleRepository.findAll());
    }

    @GetMapping("/active")
    public ResponseEntity<List<Rule>> getActiveRules() {
        return ResponseEntity.ok(ruleRepository.findByIsActiveTrueOrderByPriorityDesc());
    }

    @PostMapping
    public ResponseEntity<Rule> createRule(@RequestBody Rule rule) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ruleRepository.save(rule));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Rule> updateRule(@PathVariable Long id, @RequestBody Rule rule) {
        Rule existing = ruleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rule not found"));
        existing.setName(rule.getName());
        existing.setDescription(rule.getDescription());
        existing.setConditionType(rule.getConditionType());
        existing.setConditionJson(rule.getConditionJson());
        existing.setActionType(rule.getActionType());
        existing.setActionJson(rule.getActionJson());
        existing.setPriority(rule.getPriority());
        return ResponseEntity.ok(ruleRepository.save(existing));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRule(@PathVariable Long id) {
        ruleRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/toggle")
    public ResponseEntity<Rule> toggleRule(@PathVariable Long id) {
        Rule rule = ruleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rule not found"));
        rule.setIsActive(!rule.getIsActive());
        return ResponseEntity.ok(ruleRepository.save(rule));
    }
}

package com.moneymind.config;

import com.moneymind.entity.PaymentApp;
import com.moneymind.entity.Rule;
import com.moneymind.repository.PaymentAppRepository;
import com.moneymind.repository.RuleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Seeds the database with initial payment apps and default rules on first run.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final PaymentAppRepository paymentAppRepository;
    private final RuleRepository ruleRepository;

    @Override
    public void run(String... args) {
        seedPaymentApps();
        seedDefaultRules();
    }

    private void seedPaymentApps() {
        if (paymentAppRepository.count() > 0) return;

        log.info("Seeding payment apps...");

        List<PaymentApp> apps = List.of(
            PaymentApp.builder()
                .name("super.money")
                .packageName("com.super.money")
                .deeplinkScheme("supermoney://")
                .isInstalled(true)
                .isActive(true)
                .build(),
            PaymentApp.builder()
                .name("Slice")
                .packageName("com.slice")
                .deeplinkScheme("slice://")
                .isInstalled(true)
                .isActive(true)
                .build(),
            PaymentApp.builder()
                .name("Google Pay")
                .packageName("com.google.android.apps.nbu.paisa.user")
                .deeplinkScheme("gpay://")
                .isInstalled(true)
                .isActive(true)
                .build(),
            PaymentApp.builder()
                .name("Paytm")
                .packageName("net.one97.paytm")
                .deeplinkScheme("paytmmp://")
                .isInstalled(true)
                .isActive(true)
                .build(),
            PaymentApp.builder()
                .name("BHIM")
                .packageName("in.org.npci.upiapp")
                .deeplinkScheme("bhim://")
                .isInstalled(true)
                .isActive(true)
                .build()
        );

        paymentAppRepository.saveAll(apps);
        log.info("Seeded {} payment apps", apps.size());
    }

    private void seedDefaultRules() {
        if (ruleRepository.count() > 0) return;

        log.info("Seeding default rules...");

        List<Rule> rules = List.of(
            Rule.builder()
                .name("Small Payments Prefer Slice")
                .description("For amounts less than ₹100, prefer Slice for better rewards")
                .conditionType("AMOUNT_LESS_THAN")
                .conditionJson("{\"field\":\"amount\",\"operator\":\"LESS_THAN\",\"value\":\"100\"}")
                .actionType("INCREASE_SCORE")
                .actionJson("{\"targetApp\":\"Slice\",\"scoreBoost\":\"20\",\"reason\":\"Best for small payments\"}")
                .priority(10)
                .isActive(true)
                .build(),
            Rule.builder()
                .name("Large Payments Prefer Google Pay")
                .description("For amounts above ₹5000, prefer Google Pay")
                .conditionType("AMOUNT_GREATER_THAN")
                .conditionJson("{\"field\":\"amount\",\"operator\":\"GREATER_THAN\",\"value\":\"5000\"}")
                .actionType("INCREASE_SCORE")
                .actionJson("{\"targetApp\":\"Google Pay\",\"scoreBoost\":\"15\",\"reason\":\"Reliable for large payments\"}")
                .priority(8)
                .isActive(true)
                .build(),
            Rule.builder()
                .name("Recharge Prefer Paytm")
                .description("For recharge category, prefer Paytm and BHIM")
                .conditionType("CATEGORY_EQUALS")
                .conditionJson("{\"field\":\"category\",\"value\":\"Recharge\"}")
                .actionType("INCREASE_SCORE")
                .actionJson("{\"targetApp\":\"Paytm\",\"scoreBoost\":\"15\",\"reason\":\"Best recharge cashback\"}")
                .priority(7)
                .isActive(true)
                .build(),
            Rule.builder()
                .name("Movie Tickets Prefer Paytm")
                .description("For movie ticket bookings, prefer Paytm")
                .conditionType("CATEGORY_EQUALS")
                .conditionJson("{\"field\":\"category\",\"value\":\"Movie Tickets\"}")
                .actionType("INCREASE_SCORE")
                .actionJson("{\"targetApp\":\"Paytm\",\"scoreBoost\":\"20\",\"reason\":\"Movie ticket cashback\"}")
                .priority(6)
                .isActive(true)
                .build(),
            Rule.builder()
                .name("Flights Prefer Paytm")
                .description("For flight bookings, prefer Paytm")
                .conditionType("CATEGORY_EQUALS")
                .conditionJson("{\"field\":\"category\",\"value\":\"Flights\"}")
                .actionType("INCREASE_SCORE")
                .actionJson("{\"targetApp\":\"Paytm\",\"scoreBoost\":\"15\",\"reason\":\"Flight booking cashback\"}")
                .priority(5)
                .isActive(true)
                .build(),
            Rule.builder()
                .name("Food Category - super.money")
                .description("For food payments, prefer super.money")
                .conditionType("CATEGORY_EQUALS")
                .conditionJson("{\"field\":\"category\",\"value\":\"Food\"}")
                .actionType("INCREASE_SCORE")
                .actionJson("{\"targetApp\":\"super.money\",\"scoreBoost\":\"12\",\"reason\":\"Food category bonus\"}")
                .priority(4)
                .isActive(true)
                .build()
        );

        ruleRepository.saveAll(rules);
        log.info("Seeded {} default rules", rules.size());
    }
}

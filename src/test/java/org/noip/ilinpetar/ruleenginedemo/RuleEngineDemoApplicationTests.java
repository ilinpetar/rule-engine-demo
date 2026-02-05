package org.noip.ilinpetar.ruleenginedemo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.noip.ilinpetar.ruleenginedemo.model.Transaction;
import org.noip.ilinpetar.ruleenginedemo.services.TransactionMonitoringService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
class RuleEngineDemoApplicationTests {

    @Autowired
    TransactionMonitoringService transactionMonitoringService;

    @Test
    void transactionOkay() {
        var transaction = new Transaction();
        transaction.setAmount(1000.0);
        transaction.setPayor("Petar Ilin");
        var alerts = transactionMonitoringService.checkTransaction(transaction);

        assertTrue(alerts.isEmpty());
    }

    @Test
    void largeTransaction() {
        var transaction = new Transaction();
        transaction.setAmount(100000.0);
        transaction.setPayor("Petar Ilin");
        var alerts = transactionMonitoringService.checkTransaction(transaction);

        assertEquals(1, alerts.size());
        alerts.forEach(alert -> log.info("fired alert: {}", alert));
    }

    @Test
    void selfTransfer() {
        var transaction = new Transaction();
        transaction.setAmount(1000.0);
        transaction.setPayor("Petar Ilin");
        transaction.setBeneficiary("Petar Ilin");
        var alerts = transactionMonitoringService.checkTransaction(transaction);

        assertEquals(1, alerts.size());
        alerts.forEach(alert -> log.info("fired alert: {}", alert));
    }

    @Test
    void selfTransferLargeAmount() {
        var transaction = new Transaction();
        transaction.setAmount(100000.0);
        transaction.setPayor("Petar Ilin");
        transaction.setBeneficiary("Petar Ilin");
        var alerts = transactionMonitoringService.checkTransaction(transaction);

        assertEquals(2, alerts.size());
        alerts.forEach(alert -> log.info("fired alert: {}", alert));
    }
}

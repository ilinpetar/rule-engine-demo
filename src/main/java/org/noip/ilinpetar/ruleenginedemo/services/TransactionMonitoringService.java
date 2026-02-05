package org.noip.ilinpetar.ruleenginedemo.services;

import java.util.Collection;
import lombok.AllArgsConstructor;
import org.kie.api.runtime.ClassObjectFilter;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.noip.ilinpetar.ruleenginedemo.model.Alert;
import org.noip.ilinpetar.ruleenginedemo.model.Transaction;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class TransactionMonitoringService {

    private KieContainer kieContainer;

    public Collection<?> checkTransaction(Transaction transaction) {
        KieSession kieSession = kieContainer.newKieSession();
        kieSession.insert(transaction);
        kieSession.fireAllRules();
        kieSession.dispose();
        return kieSession.getObjects(new ClassObjectFilter(Alert.class));
    }
}

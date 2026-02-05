package org.noip.ilinpetar.ruleenginedemo.config;

import org.drools.decisiontable.DecisionTableProviderImpl;
import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.internal.builder.DecisionTableInputType;
import org.kie.internal.builder.KnowledgeBuilderFactory;
import org.kie.internal.io.ResourceFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AlertingConfiguration {

    //    private static final String RULE_FILE = "rules/alerting_rules.drl";
    private static final String RULE_FILE = "rules/alerting_rules.xlsx";

    @Bean
    public KieContainer kieContainer() {
        var kieServices = KieServices.get();

        var kieFileSystem = kieServices.newKieFileSystem();
        kieFileSystem.write(ResourceFactory.newClassPathResource(RULE_FILE));
        var kieBuilder = kieServices.newKieBuilder(kieFileSystem);
        kieBuilder.buildAll();
        var kieModule = kieBuilder.getKieModule();
        return kieServices.newKieContainer(kieModule.getReleaseId());
    }
}

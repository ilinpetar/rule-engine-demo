package org.noip.ilinpetar.ruleenginedemo.model;

import lombok.Data;

@Data
public class Transaction {

    Double amount;
    String currency;
    Long timestamp;
    String payor;
    String beneficiary;
}

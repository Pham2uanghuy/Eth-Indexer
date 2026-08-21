package com.p1ayr1.indexer.entity;

import lombok.*;

import java.math.BigInteger;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {

    private Long id;
    private String txHash;
    private Long blockNumber;
    private String blockHash;
    private Integer transactionIndex;
    private String fromAddress;
    private String toAddress;
    private Long nonce;
    private BigInteger value;
    private BigInteger gasLimit;
    private BigInteger gasPrice;
    private String input;
    private Integer type;
    private Long chainId;
    private LocalDateTime indexedAt;
}
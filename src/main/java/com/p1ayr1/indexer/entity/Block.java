package com.p1ayr1.indexer.entity;


import lombok.*;

import java.math.BigInteger;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Block {

    private Long id;

    // Block height
    private Long blockNumber;
    // Block hash
    private String blockHash;
    // Previous block hash
    private String parentHash;
    // Block Unix timestamp
    private Long blockTimestamp;
    // Total transactions in the block
    private Integer transactionCount;
    // Block gas limit
    private BigInteger gasLimit;
    // Total gas used
    private BigInteger gasUsed;
    // EIP-1559 base fee per gas
    private BigInteger baseFeePerGas;
    // EIP-4844 blob gas used
    private BigInteger blobGasUsed;
    // EIP-4844 excess blob gas
    private BigInteger excessBlobGas;
    // Whether the block is canonical
    private Boolean canonical;
    // Whether the block is finalized
    private Boolean finalized;
    // Time when the block was indexed
    private LocalDateTime indexedAt;
}
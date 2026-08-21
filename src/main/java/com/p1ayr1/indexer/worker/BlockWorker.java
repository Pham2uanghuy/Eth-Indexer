package com.p1ayr1.indexer.worker;

import com.p1ayr1.indexer.entity.Block;
import com.p1ayr1.indexer.entity.Transaction;
import com.p1ayr1.indexer.mapper.BlockMapper;
import com.p1ayr1.indexer.mapper.TransactionMapper;
import com.p1ayr1.indexer.rpc.eth.EthClient;
import com.p1ayr1.indexer.utils.DataUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;

import java.time.LocalDateTime;

import static com.p1ayr1.indexer.utils.DataUtil.*;

@Component
@Slf4j
public class BlockWorker {

    private final BlockMapper blockMapper;
    private final EthClient ethClient = new EthClient();
    private final TransactionMapper transactionMapper;

    public BlockWorker(BlockMapper blockMapper, TransactionMapper transactionMapper) {
        this.blockMapper = blockMapper;
        this.transactionMapper = transactionMapper;
    }

    @Scheduled(fixedDelay = 5_000)
    public void indexLatestBlock() {
        try {
            String latestBlockNumber = ethClient.getLatestBlock();
            if (DataUtil.isNullOrEmpty(latestBlockNumber)) {
                return;
            }

            JsonNode blockData= ethClient.getBlockByNumber(latestBlockNumber, true);
            if (DataUtil.isNullOrEmpty(blockData)) {
                return;
            }

            Block block = Block.builder()
                    .blockNumber(getHexLongField(blockData, "number"))
                    .blockHash(getTextField(blockData, "hash"))
                    .parentHash(getTextField(blockData, "parentHash"))
                    .blockTimestamp(getHexLongField(blockData, "timestamp"))
                    .transactionCount(getArraySize(blockData, "transactions"))
                    .gasLimit(getHexBigIntegerField(blockData, "gasLimit"))
                    .gasUsed(getHexBigIntegerField(blockData, "gasUsed"))
                    .baseFeePerGas(getHexBigIntegerField(blockData, "baseFeePerGas"))
                    .blobGasUsed(getHexBigIntegerField(blockData, "blobGasUsed"))
                    .excessBlobGas(getHexBigIntegerField(blockData, "excessBlobGas"))
                    .canonical(true)
                    .finalized(false)
                    .indexedAt(LocalDateTime.now())
                    .build();

            if (blockMapper.insert(block) > 0) {
                log.info("Indexed block ",block.getBlockNumber());
                JsonNode transactionData = blockData.get("transactions");
                handleSaveTransaction(transactionData);
            }
        } catch (Exception e) {
            log.debug("Block worker error: ", e.getMessage());
        }
    }

    public void handleSaveTransaction(JsonNode data) {
        if(DataUtil.isNullOrEmpty(data)) {
            return;
        }
        for (JsonNode t : data) {

            try {
                Transaction transaction = Transaction.builder()
                        .txHash(getTextField(t, "hash"))
                        .blockNumber(getHexLongField(t, "blockNumber"))
                        .blockHash(getTextField(t, "blockHash"))
                        .transactionIndex(getHexIntegerField(t, "transactionIndex"))
                        .fromAddress(getTextField(t, "from"))
                        .toAddress(getTextField(t, "to"))
                        .nonce(getHexLongField(t, "nonce"))
                        .value(getHexBigIntegerField(t, "value"))
                        .gasLimit(getHexBigIntegerField(t, "gas"))
                        .gasPrice(getHexBigIntegerField(t, "gasPrice"))
                        .input(getTextField(t, "input"))
                        .type(getHexIntegerField(t, "type"))
                        .chainId(getHexLongField(t, "chainId"))
                        .indexedAt(LocalDateTime.now())
                        .build();

                if (transactionMapper.insert(transaction) > 1) {
                    log.info("Saved transaction: ", transaction.getTxHash());
                }
            } catch (Exception e) {
                log.error("Transaction saving error: ", e.getMessage());
            }

        }


    }




}

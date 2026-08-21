package com.p1ayr1.indexer.rpc.eth;

import com.p1ayr1.indexer.rpc.RpcClient;
import com.p1ayr1.indexer.utils.DataUtil;
import tools.jackson.databind.JsonNode;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class EthClient {
    public static  String BLOCK_NUMBER = "eth_blockNumber";
    public static String BLOCK_BY_NUMBER = "eth_getBlockByNumber";
    public static String RECEIPT_BY_TRANSACTION = "eth_getTransactionReceipt";

    public RpcClient rpcClient = new RpcClient();

    public String getLatestBlock() throws IOException, InterruptedException {
        String response = rpcClient.call(BLOCK_NUMBER, new Object[]{});
        JsonNode jsonNode = DataUtil.parseStringToJson(response);
        JsonNode result = jsonNode.get("result");
        if (!DataUtil.isNullOrEmpty(result)) {
            return result.asText();
        }
        return "";
    }
    public JsonNode getBlockByNumber(String blockNumber, Boolean isFullTrans) throws IOException, InterruptedException {
        String response = rpcClient.call(BLOCK_BY_NUMBER, new Object[]{blockNumber, isFullTrans});
        JsonNode jsonNode = DataUtil.parseStringToJson(response);
        JsonNode result = jsonNode.get("result");
        if (DataUtil.isNullOrEmpty(result)) {
            return null;
        }
        return result;
    }

    public String getReceiptByTransaction() throws IOException, InterruptedException {
        String blockNumber = getLatestBlock();
        JsonNode blockData = getBlockByNumber(blockNumber, true);
        JsonNode transactionData = blockData.get("transactions");
        List<String> hashes = new ArrayList<>();
        if (transactionData != null && transactionData.isArray()) {

            for (JsonNode transaction : transactionData) {

                JsonNode hashNode = transaction.get("hash");

                if (hashNode != null && !hashNode.isNull()) {
                    hashes.add(hashNode.asText());
                }
            }
        }
        List<Object> receipt = new ArrayList<>();
        for (String str: hashes) {
            String response = rpcClient.call(RECEIPT_BY_TRANSACTION, new Object[]{str});
            JsonNode jsonNode = DataUtil.parseStringToJson(response);
        }
        return "";
    }







}
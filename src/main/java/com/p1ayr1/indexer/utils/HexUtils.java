package com.p1ayr1.indexer.utils;


import java.math.BigInteger;

public class HexUtils {


    private static final String HEX_PREFIX = "0x";

    /**
     * Check hex format
     */
    public static boolean isHex(String value) {
        if (value == null || value.isEmpty()) {
            return false;
        }
        String hex = removePrefix(value);
        return hex.matches("[0-9a-fA-F]+");
    }


    /**
     * Add 0x prefix
     */
    public static String addPrefix(String value) {
        if (value == null || value.isEmpty()) {
            return HEX_PREFIX;
        }
        if (value.startsWith(HEX_PREFIX)) {
            return value;
        }
        return HEX_PREFIX + value;
    }


    /**
     * Remove 0x prefix
     */
    public static String removePrefix(String value) {
        if (value == null) {
            return "";
        }
        if (value.startsWith(HEX_PREFIX)) {
            return value.substring(2);
        }
        return value;
    }


    /**
     * Convert hex string to BigInteger
     * Example: 0x1899b79 -> 25884505
     */
    public static BigInteger hexToBigInteger(String hex) {

        if (!isHex(hex)) {
            return BigInteger.ZERO;
        }
        try {
            return new BigInteger(removePrefix(hex), 16);
        } catch (Exception e) {
            return BigInteger.ZERO;
        }
    }


    /**
     * Convert BigInteger to hex
     * Example: 25884505 -> 0x1899b79
     */
    public static String bigIntegerToHex(BigInteger value) {
        if (value == null) {
            return HEX_PREFIX;
        }
        return HEX_PREFIX + value.toString(16);
    }


    /**
     * Convert hex to decimal string
     */
    public static String hexToDecimal(String hex) {
        return hexToBigInteger(hex).toString();
    }


    /**
     * Convert decimal string to hex
     */
    public static String decimalToHex(String value) {
        if (value == null || value.isEmpty()) {
            return HEX_PREFIX;
        }

        try {
            return bigIntegerToHex(new BigInteger(value));
        } catch (Exception e) {
            return HEX_PREFIX;
        }
    }


    /**
     * Pad left zero
     * ABI Ethereum use 32 bytes = 64 hex chars
     */
    public static String padLeft(
            String hex,
            int length
    ) {
        String value = removePrefix(hex);
        StringBuilder sb = new StringBuilder();
        while (sb.length()
                + value.length()
                < length) {

            sb.append("0");
        }
        sb.append(value);
        return HEX_PREFIX + sb;
    }


    /**
     * Convert hex address to ABI format
     * address: 0x742d35Cc...=> 000000000000000000000000742d35Cc...
     */
    public static String addressToAbi(String address) {
        return padLeft(address, 64);
    }
}
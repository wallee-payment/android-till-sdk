package com.wallee.android.till.sdk.data;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import org.junit.Test;

import java.util.Collections;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;

/**
 * Verifies the girocard (ZVT) data exposed by {@link TransactionResponse}.
 */
public class TransactionResponseTest {

    // Same configuration as the SDK's Utils.GSON.
    private final Gson gson = new GsonBuilder().setVersion(1.0).create();

    /**
     * Verifies that the ZVT data survives the JSON transport between the payment app and the till.
     */
    @Test
    public void ifZvtDataIsSetThenItSurvivesJsonRoundTrip() {
        TransactionResponse response = zvtResponseBuilder().build();

        TransactionResponse parsed = gson.fromJson(gson.toJson(response), TransactionResponse.class);

        assertEquals("zvt", parsed.getPaymentProtocol());
        assertEquals("123456", parsed.getZvtTraceNumber());
        assertEquals("52500123", parsed.getZvtTerminalId());
        assertEquals("17", parsed.getZvtReceiptNumber());
        assertEquals("ep2 terminal id stays separate", "12345678", parsed.getTerminalId());
    }

    /**
     * Verifies that a till on this SDK still reads a response from a payment app that does not send ZVT data.
     */
    @Test
    public void ifJsonHasNoZvtDataThenFieldsAreNull() {
        String json = "{\"state\":\"SUCCESSFUL\",\"resultCode\":{\"code\":\"0\",\"description\":\"Transaction approved\"},"
                + "\"terminalId\":\"12345678\",\"receipts\":[]}";

        TransactionResponse parsed = gson.fromJson(json, TransactionResponse.class);

        assertEquals(State.SUCCESSFUL, parsed.getState());
        assertEquals("12345678", parsed.getTerminalId());
        assertNull(parsed.getPaymentProtocol());
        assertNull(parsed.getZvtTraceNumber());
        assertNull(parsed.getZvtTerminalId());
        assertNull(parsed.getZvtReceiptNumber());
    }

    /**
     * Verifies that an ep2 response carries no ZVT keys, so the JSON sent to existing tills is unchanged.
     */
    @Test
    public void ifZvtDataIsNotSetThenJsonHasNoZvtKeys() {
        TransactionResponse response = new TransactionResponse.Builder(State.SUCCESSFUL,
                new ResultCode("0", "Transaction approved"), Collections.emptyList()).build();

        String json = gson.toJson(response);

        assertFalse(json.contains("paymentProtocol"));
        assertFalse(json.contains("zvt"));
    }

    /**
     * Verifies that copying a response keeps its ZVT data.
     */
    @Test
    public void ifResponseIsCopiedThenZvtDataIsPreserved() {
        TransactionResponse copy = new TransactionResponse.Builder(zvtResponseBuilder().build()).build();

        assertEquals("zvt", copy.getPaymentProtocol());
        assertEquals("123456", copy.getZvtTraceNumber());
        assertEquals("52500123", copy.getZvtTerminalId());
        assertEquals("17", copy.getZvtReceiptNumber());
    }

    private static TransactionResponse.Builder zvtResponseBuilder() {
        return new TransactionResponse.Builder(State.SUCCESSFUL,
                new ResultCode("0", "Transaction approved"), Collections.emptyList())
                .setTerminalId("12345678")
                .setPaymentProtocol("zvt")
                .setZvtTraceNumber("123456")
                .setZvtTerminalId("52500123")
                .setZvtReceiptNumber("17");
    }
}

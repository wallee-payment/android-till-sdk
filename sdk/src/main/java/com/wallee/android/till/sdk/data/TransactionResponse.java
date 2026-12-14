package com.wallee.android.till.sdk.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.text.ParseException;
import java.util.Date;
import java.util.List;

import static com.wallee.android.till.sdk.data.Utils.requireNonNull;

/**
 * The transaction response data from {@link com.wallee.android.till.sdk.ApiClient#authorizeTransaction(Transaction)} API call.
 */
public final class TransactionResponse {
    private final Transaction transaction;

    private final State state;
    private final ResultCode resultCode;
    private final String authorizationCode;
    private final String authorizationResponseCode;
    private final String transactionResult;
    private final String cardExpirationDate;
    private final String cardSequenceNumber;
    private final String dccTransactionAmount;
    private final String dccTransactionCurrency;
    private final String cvm;
    private final String amountRemaining;
    private final String amountAuth;
    private final String amountAuthCurrency;
    private final String partialApprovalFlag;
    private final String terminalId;
    private final String sequenceCount;
    private final String transactionTime;
    private final String reserveReference;
    private final String acquirerId;
    private final String cardNumber;
    private final List<Receipt> receipts;
    private final String cardIssuingCountry;
    private final String cardAppLabel;
    private final String cardAppId;
    private final String amountTip;
    private final String panToken;
    private final String orderId;
    private final String merchantReference;
    private final PaymentEntryMethod paymentEntryMethod;
    private final Integer transactionSyncNumber;
    private final String paymentProtocol;
    private final String zvtTraceNumber;
    private final String zvtTerminalId;
    private final String zvtReceiptNumber;

    public TransactionResponse(Transaction transaction, @NonNull State state, @NonNull ResultCode resultCode,
                               @Nullable String authorizationCode, @Nullable String authorizationResponseCode, @Nullable String transactionResult,
                               @Nullable String cardExpirationDate, @Nullable String cardSequenceNumber,
                               @Nullable String dccTransactionAmount, @Nullable String dccTransactionCurrency,
                               @Nullable String cvm, @Nullable String amountRemaining, @Nullable String amountAuth, @Nullable String amountAuthCurrency,
                               @Nullable String partialApprovalFlag, @Nullable String terminalId,
                               @Nullable String sequenceCount, @Nullable String transactionTime,
                               @Nullable String reserveReference, @Nullable String acquirerId,
                               @NonNull List<Receipt> receipts, @Nullable String cardNumber,
                               @Nullable String cardIssuingCountry, @Nullable String cardAppLabel,
                               @Nullable String  cardAppId, @Nullable String amountTip,
                               @Nullable String panToken, @Nullable String orderId, @Nullable String merchantReference,
                               @Nullable PaymentEntryMethod paymentEntryMethod, @Nullable Integer transactionSyncNumber) {
        this(transaction, state, resultCode, authorizationCode, authorizationResponseCode, transactionResult,
                cardExpirationDate, cardSequenceNumber, dccTransactionAmount, dccTransactionCurrency,
                cvm, amountRemaining, amountAuth, amountAuthCurrency, partialApprovalFlag, terminalId,
                sequenceCount, transactionTime, reserveReference, acquirerId, receipts, cardNumber,
                cardIssuingCountry, cardAppLabel, cardAppId, amountTip, panToken, orderId, merchantReference,
                paymentEntryMethod, transactionSyncNumber, null, null, null, null);
    }

    /**
     * Same as the other constructor, plus the girocard (ZVT) data. {@code paymentProtocol} is "zvt" for a girocard
     * transaction and {@code null} for ep2. The ZVT values are separate from the ep2 values (e.g. {@code terminalId}).
     */
    public TransactionResponse(Transaction transaction, @NonNull State state, @NonNull ResultCode resultCode,
                               @Nullable String authorizationCode, @Nullable String authorizationResponseCode, @Nullable String transactionResult,
                               @Nullable String cardExpirationDate, @Nullable String cardSequenceNumber,
                               @Nullable String dccTransactionAmount, @Nullable String dccTransactionCurrency,
                               @Nullable String cvm, @Nullable String amountRemaining, @Nullable String amountAuth, @Nullable String amountAuthCurrency,
                               @Nullable String partialApprovalFlag, @Nullable String terminalId,
                               @Nullable String sequenceCount, @Nullable String transactionTime,
                               @Nullable String reserveReference, @Nullable String acquirerId,
                               @NonNull List<Receipt> receipts, @Nullable String cardNumber,
                               @Nullable String cardIssuingCountry, @Nullable String cardAppLabel,
                               @Nullable String  cardAppId, @Nullable String amountTip,
                               @Nullable String panToken, @Nullable String orderId, @Nullable String merchantReference,
                               @Nullable PaymentEntryMethod paymentEntryMethod, @Nullable Integer transactionSyncNumber,
                               @Nullable String paymentProtocol, @Nullable String zvtTraceNumber,
                               @Nullable String zvtTerminalId, @Nullable String zvtReceiptNumber) {
        this.transaction = transaction;
        this.state = requireNonNull(state, "state");
        this.resultCode = requireNonNull(resultCode, "resultCode");
        this.authorizationCode = authorizationCode;
        this.authorizationResponseCode = authorizationResponseCode;
        this.transactionResult = transactionResult;
        this.cardExpirationDate = cardExpirationDate;
        this.cardSequenceNumber = cardSequenceNumber;
        this.dccTransactionAmount = dccTransactionAmount;
        this.dccTransactionCurrency = dccTransactionCurrency;
        this.cvm = cvm;
        this.amountRemaining = amountRemaining;
        this.amountAuth = amountAuth;
        this.amountAuthCurrency = amountAuthCurrency;
        this.partialApprovalFlag = partialApprovalFlag;
        this.terminalId = terminalId;
        this.sequenceCount = sequenceCount;
        this.transactionTime = transactionTime;
        this.reserveReference = reserveReference;
        this.acquirerId = acquirerId;
        this.receipts = requireNonNull(receipts, "receipts");
        this.cardNumber = cardNumber;
        this.cardIssuingCountry = cardIssuingCountry;
        this.cardAppLabel = cardAppLabel;
        this.cardAppId = cardAppId;
        this.amountTip = amountTip;
        this.panToken = panToken;
        this.orderId = orderId;
        this.merchantReference = merchantReference;
        this.paymentEntryMethod = paymentEntryMethod;
        this.transactionSyncNumber = transactionSyncNumber;
        this.paymentProtocol = paymentProtocol;
        this.zvtTraceNumber = zvtTraceNumber;
        this.zvtTerminalId = zvtTerminalId;
        this.zvtReceiptNumber = zvtReceiptNumber;
    }

    @NonNull
    public Transaction getTransaction() {
        return transaction;
    }

    @NonNull
    public State getState() {
        return state;
    }

    @NonNull
    public ResultCode getResultCode() {
        return resultCode;
    }

    @Nullable
    public String getAuthorizationCode() {
        return authorizationCode;
    }

    @Nullable
    public String getAuthorizationResponseCode() {
        return authorizationResponseCode;
    }

    @Nullable
    public String getTransactionResult() {
        return transactionResult;
    }

    @Nullable
    public String getCardExpirationDate() {
        return cardExpirationDate;
    }

    @Nullable
    public String getCardSequenceNumber() {
        return cardSequenceNumber;
    }

    @Nullable
    public String getDccTransactionAmount() {
        return dccTransactionAmount;
    }

    @Nullable
    public String getDccTransactionCurrency() {
        return dccTransactionCurrency;
    }

    @Nullable
    public String getCvm() {
        return cvm;
    }

    @Nullable
    public String getAmountRemaining() {
        return amountRemaining;
    }

    @Nullable
    public String getAmountAuth() {
        return amountAuth;
    }

    @Nullable
    public String getAmountAuthCurrency() {
        return amountAuthCurrency;
    }

    @Nullable
    public String getPartialApprovalFlag() {
        return partialApprovalFlag;
    }

    @Nullable
    public String getTerminalId() {
        return terminalId;
    }

    @Nullable
    public String getSequenceCount() {
        return sequenceCount;
    }

    @Nullable
    public String getTransactionTime() {
        return transactionTime;
    }

    @Nullable
    public String getReserveReference() {
        return reserveReference;
    }

    @Nullable
    public String getAcquirerId() {
        return acquirerId;
    }

    @NonNull
    public List<Receipt> getReceipts() {
        return receipts;
    }

    public Date getParsedTransactionTime() throws ParseException {
        return Utils.parseTime(transactionTime, "transactionTime");
    }

    public String getCardNumber() { return cardNumber; }

    public String getCardIssuingCountry() { return cardIssuingCountry; }

    public String getCardAppLabel() {
        return cardAppLabel;
    }

    public String getCardAppId() {
        return cardAppId;
    }

    public String getAmountTip() {
        return amountTip;
    }

    public String getPanToken() { return panToken; }

    public String getOrderId() { return  orderId; }

    public String getMerchantReference() { return merchantReference; }

    @Nullable
    public PaymentEntryMethod getPaymentEntryMethod() {
        return paymentEntryMethod;
    }

    public Integer getTransactionSyncNumber() {
        return transactionSyncNumber;
    }

    /**
     * @return "zvt" for a girocard (ZVT) transaction, {@code null} for ep2
     */
    @Nullable
    public String getPaymentProtocol() {
        return paymentProtocol;
    }

    /**
     * @return the ZVT trace number, only set for girocard (ZVT) transactions
     */
    @Nullable
    public String getZvtTraceNumber() {
        return zvtTraceNumber;
    }

    /**
     * @return the ZVT terminal ID, only set for girocard (ZVT) transactions. It is not the ep2 {@link #getTerminalId()}.
     */
    @Nullable
    public String getZvtTerminalId() {
        return zvtTerminalId;
    }

    /**
     * @return the ZVT receipt number, only set for girocard (ZVT) transactions
     */
    @Nullable
    public String getZvtReceiptNumber() {
        return zvtReceiptNumber;
    }

    public static class Builder {
        private Transaction transaction;
        private @NonNull State state;
        private @NonNull ResultCode resultCode;
        private String authorizationCode;
        private String authorizationResponseCode;
        private String transactionResult;
        private String cardExpirationDate;
        private String cardSequenceNumber;
        private String dccTransactionAmount;
        private String dccTransactionCurrency;
        private String cvm;
        private String amountRemaining;
        private String amountAuth;
        private String amountAuthCurrency;
        private String partialApprovalFlag;
        private String terminalId;
        private String sequenceCount;
        private String transactionTime;
        private String reserveReference;
        private String acquirerId;
        private String cardNumber;
        private @NonNull List<Receipt> receipts;
        private String cardIssuingCountry;
        private String cardAppLabel;
        private String cardAppId;
        private String amountTip;
        private String panToken;
        private String orderId;
        private String merchantReference;
        private PaymentEntryMethod paymentEntryMethod;
        private Integer transactionSyncNumber;
        private String paymentProtocol;
        private String zvtTraceNumber;
        private String zvtTerminalId;
        private String zvtReceiptNumber;

        public Builder(TransactionResponse transactionResponse) {
            this.transaction = transactionResponse.transaction;
            this.state = requireNonNull(transactionResponse.state, "transaction");
            this.resultCode = requireNonNull(transactionResponse.resultCode, "transaction");
            this.authorizationCode = transactionResponse.authorizationCode;
            this.authorizationResponseCode = transactionResponse.authorizationResponseCode;
            this.transactionResult = transactionResponse.transactionResult;
            this.cardExpirationDate = transactionResponse.cardExpirationDate;
            this.cardSequenceNumber = transactionResponse.cardSequenceNumber;
            this.dccTransactionAmount = transactionResponse.dccTransactionAmount;
            this.dccTransactionCurrency = transactionResponse.dccTransactionCurrency;
            this.cvm = transactionResponse.cvm;
            this.amountRemaining = transactionResponse.amountRemaining;
            this.amountAuth = transactionResponse.amountAuth;
            this.amountAuthCurrency = transactionResponse.amountAuthCurrency;
            this.partialApprovalFlag = transactionResponse.partialApprovalFlag;
            this.terminalId = transactionResponse.terminalId;
            this.sequenceCount = transactionResponse.sequenceCount;
            this.transactionTime = transactionResponse.transactionTime;
            this.reserveReference = transactionResponse.reserveReference;
            this.acquirerId = transactionResponse.acquirerId;
            this.receipts = requireNonNull(transactionResponse.receipts, "transaction");
            this.cardNumber = transactionResponse.cardNumber;
            this.cardIssuingCountry = transactionResponse.cardIssuingCountry;
            this.cardAppLabel = transactionResponse.cardAppLabel;
            this.cardAppId = transactionResponse.cardAppId;
            this.amountTip = transactionResponse.amountTip;
            this.panToken = transactionResponse.panToken;
            this.orderId = transactionResponse.orderId;
            this.merchantReference = transactionResponse.merchantReference;
            this.paymentEntryMethod = transactionResponse.paymentEntryMethod;
            this.transactionSyncNumber = transactionResponse.transactionSyncNumber;
            this.paymentProtocol = transactionResponse.paymentProtocol;
            this.zvtTraceNumber = transactionResponse.zvtTraceNumber;
            this.zvtTerminalId = transactionResponse.zvtTerminalId;
            this.zvtReceiptNumber = transactionResponse.zvtReceiptNumber;
        }

        // Every Transaction Response must have at least those 4 parameters!
        public Builder(@NonNull Transaction transaction, @NonNull State state, @NonNull ResultCode resultCode, @NonNull List<Receipt> receipts) {
            this.transaction = transaction;
            this.state = state;
            this.resultCode = resultCode;
            this.receipts = receipts;
        }

        // for reprintReceipt response
        public Builder(@NonNull State state, @NonNull ResultCode resultCode, @NonNull List<Receipt> receipts) {
            this.state = state;
            this.resultCode = resultCode;
            this.receipts = receipts;
        }

        public Builder setTransaction(@NonNull Transaction transaction) {
            this.transaction = transaction;
            return this;
        }

        public Builder setState(@NonNull State state) {
            this.state = state;
            return this;
        }

        public Builder setResultCode(@NonNull ResultCode resultCode) {
            this.resultCode = resultCode;
            return this;
        }

        public Builder setAuthorizationCode(String authorizationCode) {
            this.authorizationCode = authorizationCode;
            return this;
        }

        public Builder setAuthorizationResponseCode(String authorizationResponseCode) {
            this.authorizationResponseCode = authorizationResponseCode;
            return this;
        }

        public Builder setTransactionResult(String transactionResult) {
            this.transactionResult = transactionResult;
            return this;
        }

        public Builder setCardExpirationDate(String cardExpirationDate) {
            this.cardExpirationDate = cardExpirationDate;
            return this;
        }

        public Builder setCardSequenceNumber(String cardSequenceNumber) {
            this.cardSequenceNumber = cardSequenceNumber;
            return this;
        }

        public Builder setDccTransactionAmount(String dccTransactionAmount) {
            this.dccTransactionAmount = dccTransactionAmount;
            return this;
        }

        public Builder setDccTransactionCurrency(String dccTransactionCurrency) {
            this.dccTransactionCurrency = dccTransactionCurrency;
            return this;
        }

        public Builder setCvm(String cvm) {
            this.cvm = cvm;
            return this;
        }

        public Builder setAmountRemaining(String amountRemaining) {
            this.amountRemaining = amountRemaining;
            return this;
        }

        public Builder setAmountAuth(String amountAuth) {
            this.amountAuth = amountAuth;
            return this;
        }

        public Builder setAmountAuthCurrency(String amountAuthCurrency) {
            this.amountAuthCurrency = amountAuthCurrency;
            return this;
        }

        public Builder setPartialApprovalFlag(String partialApprovalFlag) {
            this.partialApprovalFlag = partialApprovalFlag;
            return this;
        }

        public Builder setTerminalId(String terminalId) {
            this.terminalId = terminalId;
            return this;
        }

        public Builder setSequenceCount(String sequenceCount) {
            this.sequenceCount = sequenceCount;
            return this;
        }

        public Builder setTransactionTime(String transactionTime) {
            this.transactionTime = transactionTime;
            return this;
        }

        public Builder setReserveReference(String reserveReference) {
            this.reserveReference = reserveReference;
            return this;
        }

        public Builder setAcquirerId(String acquirerId) {
            this.acquirerId = acquirerId;
            return this;
        }

        public Builder setCardNumber(String cardNumber) {
            this.cardNumber = cardNumber;
            return this;
        }

        public Builder setReceipts(@NonNull List<Receipt> receipts) {
            this.receipts = receipts;
            return this;
        }

        public Builder setCardIssuingCountry(String cardIssuingCountry) {
            this.cardIssuingCountry = cardIssuingCountry;
            return this;
        }

        public Builder setCardAppLabel(String cardAppLabel) {
            this.cardAppLabel = cardAppLabel;
            return this;
        }

        public Builder setCardAppId(String cardAppId) {
            this.cardAppId = cardAppId;
            return this;
        }

        public Builder setAmountTip(String amountTip) {
            this.amountTip = amountTip;
            return this;
        }

        public Builder setPanToken(String panToken) {
            this.panToken = panToken;
            return this;
        }

        public Builder setOrderId(String orderId) {
            this.orderId = orderId;
            return this;
        }

        public Builder setMerchantReference(String merchantReference) {
            this.merchantReference = merchantReference;
            return this;
        }

        public Builder setPaymentEntryMethod(PaymentEntryMethod paymentEntryMethod) {
            this.paymentEntryMethod = paymentEntryMethod;
            return this;
        }

        public Builder setTransactionSyncNumber(Integer transactionSyncNumber) {
            this.transactionSyncNumber = transactionSyncNumber;
            return this;
        }

        public Builder setPaymentProtocol(String paymentProtocol) {
            this.paymentProtocol = paymentProtocol;
            return this;
        }

        public Builder setZvtTraceNumber(String zvtTraceNumber) {
            this.zvtTraceNumber = zvtTraceNumber;
            return this;
        }

        public Builder setZvtTerminalId(String zvtTerminalId) {
            this.zvtTerminalId = zvtTerminalId;
            return this;
        }

        public Builder setZvtReceiptNumber(String zvtReceiptNumber) {
            this.zvtReceiptNumber = zvtReceiptNumber;
            return this;
        }

        public Transaction getTransaction() {
            return transaction;
        }

        public State getState() {
            return state;
        }

        public ResultCode getResultCode() {
            return resultCode;
        }

        public String getAuthorizationCode() {
            return authorizationCode;
        }

        public String getTerminalId() {
            return terminalId;
        }

        public String getSequenceCount() {
            return sequenceCount;
        }

        public String getTransactionTime() {
            return transactionTime;
        }

        public String getReserveReference() {
            return reserveReference;
        }

        public String getAcquirerId() {
            return acquirerId;
        }

        public String getCardNumber() {
            return cardNumber;
        }

        public List<Receipt> getReceipts() {
            return receipts;
        }

        public String getCardIssuingCountry() {
            return cardIssuingCountry;
        }

        public String getCardAppLabel() {
            return cardAppLabel;
        }

        public String getCardAppId() {
            return cardAppId;
        }

        public String getAmountTip() {
            return amountTip;
        }

        public String getPanToken() { return panToken; }

        public String getOrderId() { return orderId; }

        public String getMerchantReference() { return merchantReference; }

        public PaymentEntryMethod getPaymentEntryMethod() {
            return paymentEntryMethod;
        }

        public Integer getTransactionSyncNumber() { return transactionSyncNumber; }

        public String getPaymentProtocol() { return paymentProtocol; }

        public String getZvtTraceNumber() { return zvtTraceNumber; }

        public String getZvtTerminalId() { return zvtTerminalId; }

        public String getZvtReceiptNumber() { return zvtReceiptNumber; }

        public TransactionResponse build() {
            return new TransactionResponse(this.transaction, this.state, this.resultCode,
                    this.authorizationCode, this.authorizationResponseCode, this.transactionResult,
                    this.cardExpirationDate, this.cardSequenceNumber, this.dccTransactionAmount,
                    this.dccTransactionCurrency, this.cvm, this.amountRemaining, this.amountAuth,
                    this.amountAuthCurrency, this.partialApprovalFlag,
                    this.terminalId, this.sequenceCount, this.transactionTime, this.reserveReference,
                    this.acquirerId, this.receipts, this.cardNumber, this.cardIssuingCountry,
                    this.cardAppLabel, this.cardAppId, this.amountTip, this.panToken,
                    this.orderId, this.merchantReference, this.paymentEntryMethod, this.transactionSyncNumber,
                    this.paymentProtocol, this.zvtTraceNumber, this.zvtTerminalId, this.zvtReceiptNumber
            );
        }
    }
}

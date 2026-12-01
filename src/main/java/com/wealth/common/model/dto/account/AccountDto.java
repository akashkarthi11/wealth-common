package com.wealth.common.model.dto.account;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

public class AccountDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String accountKey;
	private String bankName;
	private String accountName;
	private String subtypeCode;
	private String category;
	private String maskedIdentifier;
	private String currency;
	private String status;
	private BigDecimal balance;
	private Timestamp balanceAsOf;
	private String balanceStatus;
	private BigDecimal fdPrincipal;
	private Date fdBookedOn;
	private Date fdMaturityOn;
	private String fdPayout;
	private String fdCompounding;
	// A card or loan: the bill day and the payment due day the owner set (1 to 31), and the next date of each (YYYY-MM-DD, India time; in a shorter month the last day)
	private Integer billDay;
	private Integer dueDay;
	private String nextBillOn;
	private String nextDueOn;
	// A credit card: the limit, the last bill (billed) and what was spent since it (unbilled), and when they were set
	private BigDecimal creditLimit;
	private BigDecimal billedAmount;
	private BigDecimal unbilledAmount;
	private Timestamp cardAmountsAsOf;
	// true when the billed and unbilled amounts are rolled forward from the day they were set (spends, payments and bill days since)
	private boolean cardAmountsRolled;
	// a savings account the bank shows together with a credit card: that card's account id (the balance counts only what is above the card's available credit)
	private String combinedCardId;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getAccountKey() {
		return accountKey;
	}

	public void setAccountKey(String accountKey) {
		this.accountKey = accountKey;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getAccountName() {
		return accountName;
	}

	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}

	public String getSubtypeCode() {
		return subtypeCode;
	}

	public void setSubtypeCode(String subtypeCode) {
		this.subtypeCode = subtypeCode;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getMaskedIdentifier() {
		return maskedIdentifier;
	}

	public void setMaskedIdentifier(String maskedIdentifier) {
		this.maskedIdentifier = maskedIdentifier;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public BigDecimal getBalance() {
		return balance;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	public Timestamp getBalanceAsOf() {
		return balanceAsOf;
	}

	public void setBalanceAsOf(Timestamp balanceAsOf) {
		this.balanceAsOf = balanceAsOf;
	}

	public String getBalanceStatus() {
		return balanceStatus;
	}

	public void setBalanceStatus(String balanceStatus) {
		this.balanceStatus = balanceStatus;
	}

	public BigDecimal getFdPrincipal() {
		return fdPrincipal;
	}

	public void setFdPrincipal(BigDecimal fdPrincipal) {
		this.fdPrincipal = fdPrincipal;
	}

	public Date getFdBookedOn() {
		return fdBookedOn;
	}

	public void setFdBookedOn(Date fdBookedOn) {
		this.fdBookedOn = fdBookedOn;
	}

	public Date getFdMaturityOn() {
		return fdMaturityOn;
	}

	public void setFdMaturityOn(Date fdMaturityOn) {
		this.fdMaturityOn = fdMaturityOn;
	}

	public String getFdPayout() {
		return fdPayout;
	}

	public void setFdPayout(String fdPayout) {
		this.fdPayout = fdPayout;
	}

	public String getFdCompounding() {
		return fdCompounding;
	}

	public void setFdCompounding(String fdCompounding) {
		this.fdCompounding = fdCompounding;
	}

	public Integer getBillDay() {
		return billDay;
	}

	public void setBillDay(Integer billDay) {
		this.billDay = billDay;
	}

	public Integer getDueDay() {
		return dueDay;
	}

	public void setDueDay(Integer dueDay) {
		this.dueDay = dueDay;
	}

	public String getNextBillOn() {
		return nextBillOn;
	}

	public void setNextBillOn(String nextBillOn) {
		this.nextBillOn = nextBillOn;
	}

	public String getNextDueOn() {
		return nextDueOn;
	}

	public void setNextDueOn(String nextDueOn) {
		this.nextDueOn = nextDueOn;
	}

	public BigDecimal getCreditLimit() {
		return creditLimit;
	}

	public void setCreditLimit(BigDecimal creditLimit) {
		this.creditLimit = creditLimit;
	}

	public BigDecimal getBilledAmount() {
		return billedAmount;
	}

	public void setBilledAmount(BigDecimal billedAmount) {
		this.billedAmount = billedAmount;
	}

	public BigDecimal getUnbilledAmount() {
		return unbilledAmount;
	}

	public void setUnbilledAmount(BigDecimal unbilledAmount) {
		this.unbilledAmount = unbilledAmount;
	}

	public Timestamp getCardAmountsAsOf() {
		return cardAmountsAsOf;
	}

	public void setCardAmountsAsOf(Timestamp cardAmountsAsOf) {
		this.cardAmountsAsOf = cardAmountsAsOf;
	}

	public String getCombinedCardId() {
		return combinedCardId;
	}

	public void setCombinedCardId(String combinedCardId) {
		this.combinedCardId = combinedCardId;
	}

	public boolean isCardAmountsRolled() {
		return cardAmountsRolled;
	}

	public void setCardAmountsRolled(boolean cardAmountsRolled) {
		this.cardAmountsRolled = cardAmountsRolled;
	}
}

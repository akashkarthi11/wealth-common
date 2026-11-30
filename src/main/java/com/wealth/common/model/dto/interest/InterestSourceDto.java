package com.wealth.common.model.dto.interest;

import java.io.Serializable;
import java.math.BigDecimal;

// One account with interest: its rate, how the interest is paid, what it has earned and (for a deposit) its terms. Dates are YYYY-MM-DD; money has two or eight decimals as stored.
public class InterestSourceDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String accountId;
	private String bankName;
	private String accountName;
	private String maskedIdentifier;
	private String subtypeCode;
	private String kind;
	private String productKey;
	private String provider;
	private String creditFrequency;
	private String creditAnchor;
	private Integer balanceMaxAgeDays;
	private Integer maxAgeDays;
	private boolean paused;
	private boolean own;
	private String recordMode;
	private BigDecimal ratePercent;
	private String rateFrom;
	private String lastAccrual;
	private BigDecimal accruedMonth;
	private BigDecimal accruedTotal;
	private BigDecimal creditedTotal;
	private BigDecimal periodAccrued;
	private BigDecimal balance;
	private String balanceAsOf;
	private String status;
	private String periodStart;
	private String periodEnd;
	private String nextCredit;
	private BigDecimal fdPrincipal;
	private String fdBookedOn;
	private String fdMaturityOn;
	private String fdPayout;
	private String fdCompounding;
	private String payoutAccountId;
	private String payoutAccount;

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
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

	public String getMaskedIdentifier() {
		return maskedIdentifier;
	}

	public void setMaskedIdentifier(String maskedIdentifier) {
		this.maskedIdentifier = maskedIdentifier;
	}

	public String getSubtypeCode() {
		return subtypeCode;
	}

	public void setSubtypeCode(String subtypeCode) {
		this.subtypeCode = subtypeCode;
	}

	public String getKind() {
		return kind;
	}

	public void setKind(String kind) {
		this.kind = kind;
	}

	public String getProductKey() {
		return productKey;
	}

	public void setProductKey(String productKey) {
		this.productKey = productKey;
	}

	public String getProvider() {
		return provider;
	}

	public void setProvider(String provider) {
		this.provider = provider;
	}

	public String getCreditFrequency() {
		return creditFrequency;
	}

	public void setCreditFrequency(String creditFrequency) {
		this.creditFrequency = creditFrequency;
	}

	public String getCreditAnchor() {
		return creditAnchor;
	}

	public void setCreditAnchor(String creditAnchor) {
		this.creditAnchor = creditAnchor;
	}

	public Integer getBalanceMaxAgeDays() {
		return balanceMaxAgeDays;
	}

	public void setBalanceMaxAgeDays(Integer balanceMaxAgeDays) {
		this.balanceMaxAgeDays = balanceMaxAgeDays;
	}

	public Integer getMaxAgeDays() {
		return maxAgeDays;
	}

	public void setMaxAgeDays(Integer maxAgeDays) {
		this.maxAgeDays = maxAgeDays;
	}

	public boolean isPaused() {
		return paused;
	}

	public void setPaused(boolean paused) {
		this.paused = paused;
	}

	public boolean isOwn() {
		return own;
	}

	public void setOwn(boolean own) {
		this.own = own;
	}

	public String getRecordMode() {
		return recordMode;
	}

	public void setRecordMode(String recordMode) {
		this.recordMode = recordMode;
	}

	public BigDecimal getRatePercent() {
		return ratePercent;
	}

	public void setRatePercent(BigDecimal ratePercent) {
		this.ratePercent = ratePercent;
	}

	public String getRateFrom() {
		return rateFrom;
	}

	public void setRateFrom(String rateFrom) {
		this.rateFrom = rateFrom;
	}

	public String getLastAccrual() {
		return lastAccrual;
	}

	public void setLastAccrual(String lastAccrual) {
		this.lastAccrual = lastAccrual;
	}

	public BigDecimal getAccruedMonth() {
		return accruedMonth;
	}

	public void setAccruedMonth(BigDecimal accruedMonth) {
		this.accruedMonth = accruedMonth;
	}

	public BigDecimal getAccruedTotal() {
		return accruedTotal;
	}

	public void setAccruedTotal(BigDecimal accruedTotal) {
		this.accruedTotal = accruedTotal;
	}

	public BigDecimal getCreditedTotal() {
		return creditedTotal;
	}

	public void setCreditedTotal(BigDecimal creditedTotal) {
		this.creditedTotal = creditedTotal;
	}

	public BigDecimal getPeriodAccrued() {
		return periodAccrued;
	}

	public void setPeriodAccrued(BigDecimal periodAccrued) {
		this.periodAccrued = periodAccrued;
	}

	public BigDecimal getBalance() {
		return balance;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	public String getBalanceAsOf() {
		return balanceAsOf;
	}

	public void setBalanceAsOf(String balanceAsOf) {
		this.balanceAsOf = balanceAsOf;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPeriodStart() {
		return periodStart;
	}

	public void setPeriodStart(String periodStart) {
		this.periodStart = periodStart;
	}

	public String getPeriodEnd() {
		return periodEnd;
	}

	public void setPeriodEnd(String periodEnd) {
		this.periodEnd = periodEnd;
	}

	public String getNextCredit() {
		return nextCredit;
	}

	public void setNextCredit(String nextCredit) {
		this.nextCredit = nextCredit;
	}

	public BigDecimal getFdPrincipal() {
		return fdPrincipal;
	}

	public void setFdPrincipal(BigDecimal fdPrincipal) {
		this.fdPrincipal = fdPrincipal;
	}

	public String getFdBookedOn() {
		return fdBookedOn;
	}

	public void setFdBookedOn(String fdBookedOn) {
		this.fdBookedOn = fdBookedOn;
	}

	public String getFdMaturityOn() {
		return fdMaturityOn;
	}

	public void setFdMaturityOn(String fdMaturityOn) {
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

	public String getPayoutAccountId() {
		return payoutAccountId;
	}

	public void setPayoutAccountId(String payoutAccountId) {
		this.payoutAccountId = payoutAccountId;
	}

	public String getPayoutAccount() {
		return payoutAccount;
	}

	public void setPayoutAccount(String payoutAccount) {
		this.payoutAccount = payoutAccount;
	}
}

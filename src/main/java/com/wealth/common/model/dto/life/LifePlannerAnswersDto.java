package com.wealth.common.model.dto.life;

import java.io.Serializable;

// What the user tells the planner (age, goal, time, growth) plus the money figures it starts from; all amounts are rupees, the goal amount is in today's money.
public class LifePlannerAnswersDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private int age;
	private int retireAge;
	private int dependants;
	private boolean varies;
	private double income;
	private double lowIncome;
	private double spend;
	private double emi;
	private double bank;
	private double invest;
	private double debts;
	private double cardLimit;
	private double cardUsed;
	private double bill;
	private String billDue;
	private double pension;
	private double rate;
	private String goal;
	private double target;
	private int months;
	private double have;
	private double growth;
	private double inflation;
	private double multiple;
	private boolean bankFirst;
	private Double monthly;

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public int getRetireAge() {
		return retireAge;
	}

	public void setRetireAge(int retireAge) {
		this.retireAge = retireAge;
	}

	public int getDependants() {
		return dependants;
	}

	public void setDependants(int dependants) {
		this.dependants = dependants;
	}

	public boolean isVaries() {
		return varies;
	}

	public void setVaries(boolean varies) {
		this.varies = varies;
	}

	public double getIncome() {
		return income;
	}

	public void setIncome(double income) {
		this.income = income;
	}

	public double getLowIncome() {
		return lowIncome;
	}

	public void setLowIncome(double lowIncome) {
		this.lowIncome = lowIncome;
	}

	public double getSpend() {
		return spend;
	}

	public void setSpend(double spend) {
		this.spend = spend;
	}

	public double getEmi() {
		return emi;
	}

	public void setEmi(double emi) {
		this.emi = emi;
	}

	public double getBank() {
		return bank;
	}

	public void setBank(double bank) {
		this.bank = bank;
	}

	public double getInvest() {
		return invest;
	}

	public void setInvest(double invest) {
		this.invest = invest;
	}

	public double getDebts() {
		return debts;
	}

	public void setDebts(double debts) {
		this.debts = debts;
	}

	public double getCardLimit() {
		return cardLimit;
	}

	public void setCardLimit(double cardLimit) {
		this.cardLimit = cardLimit;
	}

	public double getCardUsed() {
		return cardUsed;
	}

	public void setCardUsed(double cardUsed) {
		this.cardUsed = cardUsed;
	}

	public double getBill() {
		return bill;
	}

	public void setBill(double bill) {
		this.bill = bill;
	}

	public String getBillDue() {
		return billDue;
	}

	public void setBillDue(String billDue) {
		this.billDue = billDue;
	}

	public double getPension() {
		return pension;
	}

	public void setPension(double pension) {
		this.pension = pension;
	}

	public double getRate() {
		return rate;
	}

	public void setRate(double rate) {
		this.rate = rate;
	}

	public String getGoal() {
		return goal;
	}

	public void setGoal(String goal) {
		this.goal = goal;
	}

	public double getTarget() {
		return target;
	}

	public void setTarget(double target) {
		this.target = target;
	}

	public int getMonths() {
		return months;
	}

	public void setMonths(int months) {
		this.months = months;
	}

	public double getHave() {
		return have;
	}

	public void setHave(double have) {
		this.have = have;
	}

	public double getGrowth() {
		return growth;
	}

	public void setGrowth(double growth) {
		this.growth = growth;
	}

	public double getInflation() {
		return inflation;
	}

	public void setInflation(double inflation) {
		this.inflation = inflation;
	}

	public double getMultiple() {
		return multiple;
	}

	public void setMultiple(double multiple) {
		this.multiple = multiple;
	}

	public boolean isBankFirst() {
		return bankFirst;
	}

	public void setBankFirst(boolean bankFirst) {
		this.bankFirst = bankFirst;
	}

	public Double getMonthly() {
		return monthly;
	}

	public void setMonthly(Double monthly) {
		this.monthly = monthly;
	}
}

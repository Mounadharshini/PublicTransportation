package com.wipro.ptpms.entity;

public class TravelPass {

	private String passId;
	private String passengerId;
	private String passType;
	private String startDate;
	private String endDate;
	private double fee;
	private boolean active;
	
	public TravelPass(String passId, String passengerId, String passType, String startDate , String endDate, double fee, boolean active) {
		this.passId = passId;
		this.passengerId = passengerId;
		this.passType = passType;
		this.startDate = startDate;
		this.endDate = endDate;
		this.fee = fee;
		this.active = active;
	}
	
	public String getPassId() {
		return passId;
	}
	
	public void setPassId(String passId) {
		this.passId = passId;
	}
	
	public String getPassengerId() {
		return passengerId;
	}
	
	public void setPassengerId(String passengerId) {
		this.passengerId = passengerId;
	}
	
	public String getPassType() {
		return passType;
	}
	
	public void setPassType(String passType) {
		this.passType = passType;
	}
	
	public String getStartDate() {
		return startDate;
	}
	
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}
	
	public String getEndDate() {
		return endDate;
	}
	
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}
	
	public double getFee() {
		return fee;
	}
	
	public void setFee(double fee) {
		this.fee = fee;
	}
	
	public boolean isActive() {
		return active;
	}
	
	public void setActive(boolean active) {
		this.active = active;
	}
}

package com.wipro.bank.acc;
public class RDAccount extends Account{

	public RDAccount(int tenure, float principal) {
		this.tenure = tenure;
		this.principal = principal;
	}
	
	@Override
	public float calculateAmountDeposited() {
		return principal * tenure * 12;
		
	}
	
	@Override
	public float calculateInterest() {
		float P = principal;
		float r = rateOfInterest / 100 ;
		float n = 4.0f;
		float t = tenure;
		
	    return (float) (P * (Math.pow((1 + r/n), n * t) - 1));
	}

}

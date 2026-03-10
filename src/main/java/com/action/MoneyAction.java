package com.action;

import com.dao.MoneyDao;
import com.model.Money;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;

public class MoneyAction extends ActionSupport implements ModelDriven<Money>{
	
	private Money money=new Money();
	private int amount;

	public String storeMoney() {
		
		MoneyDao dao=new MoneyDao();
		dao.storeMoney(amount);
		
		return SUCCESS;
		
	}

	@Override
	public Money getModel() {
		
		return money;
	}
	public Money getMoney() {
		return money;
	}
	
	public void setMoney(Money money) {
		this.money = money;
	}
}

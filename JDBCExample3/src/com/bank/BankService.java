package com.bank;

import java.sql.Connection;

public class BankService {
	AccountDAO dao=new AccountDAO();
	public void transferMoney(int from,int to,double amount) {
		Connection con=null;
		try {
			con=DBConnection.getConn();
			con.setAutoCommit(false);
			double fromBal=dao.getBalance(con, from);
			double toBal=dao.getBalance(con, to);
			if(fromBal < amount)
				throw new Exception("Insufficient Funds to Transfer");
			dao.updateBalance(con, from, fromBal-amount);
			dao.updateBalance(con, to, toBal+amount);
			dao.saveTransaction(con, from, to, amount);
			System.out.println(fromBal);
			System.out.println(toBal);
			con.commit();
			System.out.println("Transaction Completed Successfully Thank You for your Service");
		}catch(Exception e){
			try {
				if(con!=null)
					con.rollback();
			}catch(Exception ee){
				System.out.println("Transaction Failed Check once again");
			}
			e.printStackTrace();
		}
	}
}

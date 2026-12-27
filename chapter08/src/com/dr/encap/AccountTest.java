package com.dr.encap;

public class AccountTest {
    public static void main(String[] args) {
        Account account = new Account();
        account.setName("小王");
        account.setBalance(100);
        account.setPassword("123456");
        account.info();//调用显示信息
    }
}

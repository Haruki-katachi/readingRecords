package com.example.readingRecords.helper;

import com.example.readingRecords.entity.Account;
import com.example.readingRecords.form.AccountForm;

/**
 * アカウントヘルパークラス
 */
public class AccountHelper {
	
	/**
	 * アカウントフォームをアカウントエンティティへと変換する
	 * 
	 * @param form アカウントフォーム
	 * @return アカウントエンティティ
	 */
	public static Account convertAccount(AccountForm form) {
		Account account = new Account();
		if(form.getId() != null) {
			account.setId(form.getId());
		}
		account.setEmail(form.getEmail());
		account.setPassword(form.getNewPassword());
		account.setName(form.getName());
		return account;
	}
	
	/**
	 * アカウントエンティティをアカウントフォームへと変換する
	 * 
	 * @param account アカウントエンティティ
	 * @return アカウントフォーム
	 */
	public static AccountForm convertAccountForm(Account account) {
		AccountForm form = new AccountForm();
		form.setId(account.getId());
		form.setEmail(account.getEmail());
		form.setName(account.getName());
		return form;
	}
}

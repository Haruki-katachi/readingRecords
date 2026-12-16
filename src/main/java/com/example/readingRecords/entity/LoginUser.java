package com.example.readingRecords.entity;

import java.util.Collection;
import java.util.Collections;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

/**
 * ログインユーザーエンティティ
 * UserDetails実装クラス
 */
public class LoginUser implements UserDetails {
	/** アカウントエンティティ */
	private final Account account;
	/** コンストラクタ */
	public LoginUser(Account account) {
		this.account = account;
	}
	/**
	 * アカウントゲッター
	 * @return アカウントエンティティ
	 */
	public Account getAccount() {
		return account;
	}
	/**
	 * 権限ゲッター
	 */
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER"));
	}
	/**
	 * パスワードゲッター
	 */
	@Override
	public String getPassword() {
		return account.getPassword();
	}
	/**
	 * ユーザーネーム(メールアドレス)ゲッター
	 */
	@Override
	public String getUsername() {
		return account.getEmail();
	}
	/**
	 * 有効フラグゲッター
	 */
	@Override
	public boolean isEnabled() {
		return account.getIsDeleted() == 0;
	}

}

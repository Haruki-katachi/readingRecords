package com.example.readingRecords.service;

import com.example.readingRecords.entity.Account;
import com.example.readingRecords.entity.LoginUser;

public interface AccountService {
	/**
	 * メールアドレスが一致するアカウントデータが存在するか調べる
	 * 
	 * @param email
	 * @return 存在するならtrue、しないならfalse
	 */
	boolean existsByEmail(String email);
	
	/**
	 * IDを除外してメールアドレスが一致するアカウントデータが存在するか調べる
	 * 
	 * @param email
	 * @param id
	 * @return 存在するならtrue、しないならfalse
	 */
	boolean existsByEmailAndNotId(String email, Integer id);
	
	/**
	 * ログインユーザーで登録されているパスワードと確認したい平分パスワードが一致するか確認する
	 * (ログインではSpringSecurityのログイン認証を使うこと)
	 * 
	 * @param loginUser 確認したいアカウントデータ
	 * @param password 平文パスワード
	 * @return 一致ならtrue、不一致ならfalse
	 */
	boolean passwordCheck(LoginUser loginUser, String password);
	
	/**
	 * パスワードを暗号化してアカウントデータを追加する
	 * 
	 * @param account 追加したいアカウントデータ
	 */
	void register(Account account);
	
	/**
	 * 指定したIDのアカウントデータの情報をパスワードが空文字でないまたはnullでない場合は暗号化して更新する。
	 * 空文字またはnullの場合はパスワード以外の情報を更新する。
	 * 
	 * @param account id=対象データ, email password name=更新する内容
	 */
	void update(Account account);
}

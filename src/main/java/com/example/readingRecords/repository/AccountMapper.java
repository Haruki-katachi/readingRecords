package com.example.readingRecords.repository;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.readingRecords.entity.Account;

/**
 * アカウントマッパーインターフェース
 */
@Mapper
public interface AccountMapper {
	
	/**
	 * メールアドレスが一致するアカウントデータを探す
	 * 
	 * @param email
	 * @return アカウントエンティティ
	 */
	Account selectByEmail(String email);
	
	/**
	 * メールドレスが一致するアカウントデータが存在するか調べる
	 * 
	 * @param email
	 * @return 存在するならtrue、しないならfalse
	 */
	boolean existsByEmail(String email);
	
	/**
	 * IDを除外してメールアドレスが一致するアカウントデータが存在するか調べる
	 * 
	 * @param email
	 * @param id 除外するID
	 * @return　存在するならtrue、しないならfalse
	 */
	boolean existsByEmailAndNotId(@Param("email") String email, @Param("id") Integer id);
	
	/**
	 * アカウントのデータで追加する
	 * (この処理を行う前にパスワードの暗号化処理が行われていること)
	 * 
	 * @param account 追加するアカウントデータ
	 */
	void insert(Account account);
	
	/**
	 * 指定したIDのアカウントデータを更新する
	 * 各項目がnullの場合はSQLにセットしない
	 * 
	 * @param account id=指定するアカウントデータ, email name password=更新する内容
	 */
	void update(Account account);
}

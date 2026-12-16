package com.example.readingRecords.entity;

import java.sql.Timestamp;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * アカウントエンティティ
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Account {
	/** アカウントのID(主キー) */
	private int id;
	/** メールアドレス */
	private String email;
	/** パスワード */
	private String password;
	/** ニックネーム */
	private String name;
	/** 削除フラグ(0:有効, 1:削除済み) */
	private int isDeleted;
	/** レコード登録日時 */
	private Timestamp createdAt;
	/** レコード更新日時 */
	private Timestamp updatedAt;
}

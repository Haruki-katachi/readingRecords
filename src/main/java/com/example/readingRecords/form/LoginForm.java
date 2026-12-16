package com.example.readingRecords.form;

import lombok.Data;

/**
 * ログインフォームクラス
 */
@Data
public class LoginForm {
	/** メールアドレス */
	private String email;
	/** パスワード */
	private String password;
}

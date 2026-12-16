package com.example.readingRecords.form;

import com.example.readingRecords.formGroup.CreateGroup;
import com.example.readingRecords.formGroup.UpdateGroup;
import com.example.readingRecords.validator.ValidPassword;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * アカウントフォームクラス
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountForm {
	/** アカウントのID(主キー) */
	@NotNull(groups = UpdateGroup.class)
	private Integer id;
	/** メールアドレス */
	@NotBlank(groups = {CreateGroup.class, UpdateGroup.class}, message = "メールアドレスを入力してください")
	@Email(groups = {CreateGroup.class, UpdateGroup.class}, message = "有効なメールアドレス形式で入力してください")
	private String email;
	/** 現在のパスワード */
	@NotBlank(groups = UpdateGroup.class, message = "パスワードを入力してください")
	private String oldPassword;
	/** 新しいパスワード */
	@NotBlank(groups = CreateGroup.class, message = "パスワードを入力してください")
	@ValidPassword(groups = {CreateGroup.class, UpdateGroup.class}, message = "パスワードは8文字以上、英大文字・小文字・数字を含めてください")
	private String newPassword;
	/** ニックネーム */
	@NotBlank(groups = {CreateGroup.class, UpdateGroup.class}, message = "ニックネームを入力してください")
	@Size(max = 50, groups = {CreateGroup.class, UpdateGroup.class}, message = "50文字以下で入力してください")
	private String name;
	/** 新規フラグ(新規作成か否か) */
	private Boolean isNew;
}

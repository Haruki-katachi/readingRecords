package com.example.readingRecords.form;

import java.time.LocalDate;

import org.hibernate.validator.constraints.Range;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

import com.example.readingRecords.formGroup.CreateGroup;
import com.example.readingRecords.formGroup.UpdateGroup;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 読書記録フォームクラス
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReadingRecordForm {
	/** 読書記録のID(主キー) */
	@NotNull(groups = UpdateGroup.class)
	private Integer id;
	/** 登録したアカウントのID */
	@NotNull(groups = {CreateGroup.class, UpdateGroup.class})
	private Integer accountId;
	/** 本のタイトル */
	@NotBlank(groups = {CreateGroup.class, UpdateGroup.class}, message = "タイトルを入力してください")
	@Size(groups = {CreateGroup.class, UpdateGroup.class}, max = 100, message = "タイトルは100文字以内で入力してください")
	private String title;
	/** 読んだ日付 */
	@NotNull(groups = {CreateGroup.class, UpdateGroup.class}, message = "読んだ日を入力してください")
	@DateTimeFormat(iso = ISO.DATE)
	@PastOrPresent(groups = {CreateGroup.class, UpdateGroup.class}, message = "未来の日付は入力できません")
	private LocalDate readDate;
	/** しおり(読んだページなど) */
	@NotNull(groups = {CreateGroup.class, UpdateGroup.class}, message = "しおりを入力してください")
	@Range(groups = {CreateGroup.class, UpdateGroup.class}, min = 1, message = "1以上の数字を入力してください")
	private Integer bookmark;
	/** 感想などの自由記入欄 */
	private String freeText;
	/** 新規フラグ(新規作成か否か) */
	private Boolean isNew;
}

package com.example.readingRecords.entity;

import java.sql.Timestamp;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 読書記録エンティティ
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReadingRecord {
	/** 読書記録のID(主キー) */
	private int id;
	/** 登録したアカウントのID */
	private int accountId;
	/** 本のタイトル */
	private String title;
	/** 読んだ日付 */
	private LocalDate readDate;
	/** しおり(読んだページなど) */
	private int bookmark;
	/** 感想などの自由記入欄 */
	private String freeText;
	/** 削除フラグ(0:有効, 1:削除済み) */
	private int isDeleted;
	/** レコード登録日時 */
	private Timestamp createdAt;
	/** レコード更新日時 */
	private Timestamp updatedAt;
}

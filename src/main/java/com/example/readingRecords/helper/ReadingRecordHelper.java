package com.example.readingRecords.helper;

import com.example.readingRecords.entity.ReadingRecord;
import com.example.readingRecords.form.ReadingRecordForm;

/**
 * 読書記録ヘルパー
 */
public class ReadingRecordHelper {
	
	/**
	 * 読書記録フォームを読書記録エンティティに変換する
	 * 
	 * @param form 読書記録フォーム
	 * @return 読書記録エンティティ
	 */
	public static ReadingRecord convertReadingRecord(ReadingRecordForm form) {
		ReadingRecord readingRecord = new ReadingRecord();
		if(form.getId() != null) {
			readingRecord.setId(form.getId());
		}
		readingRecord.setAccountId(form.getAccountId());
		readingRecord.setTitle(form.getTitle());
		readingRecord.setReadDate(form.getReadDate());
		readingRecord.setBookmark(form.getBookmark());
		readingRecord.setFreeText(form.getFreeText());
		return readingRecord;
	}
	
	/**
	 * 読書記録エンティティを読書記録フォームに変換する
	 * 
	 * @param readingRecord 読書記録エンティティ
	 * @return 読書記録フォーム
	 */
	public static ReadingRecordForm convertReadingRecordForm(ReadingRecord readingRecord) {
		ReadingRecordForm form = new ReadingRecordForm();
		form.setId(readingRecord.getId());
		form.setAccountId(readingRecord.getAccountId());
		form.setTitle(readingRecord.getTitle());
		form.setReadDate(readingRecord.getReadDate());
		form.setBookmark(readingRecord.getBookmark());
		form.setFreeText(readingRecord.getFreeText());
		return form;
	}
}

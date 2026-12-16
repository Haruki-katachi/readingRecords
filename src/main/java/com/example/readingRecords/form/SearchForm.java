package com.example.readingRecords.form;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

import lombok.Data;

/**
 * 検索フォームクラス
 */
@Data
public class SearchForm {
	/** 絞り込みたい日付 */
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate date;
	/** タイトルの検索キーワード */
	private String titleKeyword;
	/**
	 * 検索キーワードのセッター(全角空白は半角空白に変換)
	 * 
	 * @param titleKeyword タイトルの検索キーワード
	 */
	public void setTitleKeyword(String titleKeyword) {
		if(titleKeyword != null) {
			this.titleKeyword = titleKeyword.replace("　", " ");
		} else {
			this.titleKeyword = null;
		}
	}
}

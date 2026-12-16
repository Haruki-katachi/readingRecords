package com.example.readingRecords.service;

import java.time.LocalDate;
import java.util.List;

import com.example.readingRecords.entity.ReadingRecord;

public interface ReadingRecordService {
	
	/**
	 * アカウントIDが一致する読書記録データを探す
	 * @param accountId
	 * @return 読書記録エンティティのリスト
	 */
	List<ReadingRecord> selectByAccountId(Integer accountId);
	
	/**
	 * アカウントIDを必須とし条件に合う読書記録データを探す
	 * @param accountId 必須項目
	 * @param readDate
	 * @param titleKeyword 部分一致対応
	 * @return 条件に満たした読書記録エンティティのリスト
	 */
	List<ReadingRecord> selectByAccountIdAndSearchParam(Integer accountId, LocalDate readDate, String titleKeyword);
	
	/**
	 * IDが一致する読書記録データを探す
	 * @param id
	 * @return 読書記録エンティティ
	 */
	ReadingRecord selectById(Integer id);
	
	/**
	 * 読書記録のデータを追加する
	 * 
	 * @param readingRecord
	 */
	void register(ReadingRecord readingRecord);
	
	/**
	 * 指定したIDの読書記録のデータを更新する
	 * 
	 * @param readingRecord id=対象データ, accountId title readDate bookmark freeText=更新する内容
	 */
	void update(ReadingRecord readingRecord);
	
	/**
	 * 指定したIDの読書記録データの削除フラグを立てる(1に変える)
	 * @param id
	 */
	void delete(Integer id);
}

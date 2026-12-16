package com.example.readingRecords.repository;

import java.time.LocalDate;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.readingRecords.entity.ReadingRecord;

/**
 * 読書記録マッパーインターフェイス
 */
@Mapper
public interface ReadingRecordMapper {
	
	/**
	 * アカウントIDが一致する読書記録データを探す
	 * 
	 * @param accountId
	 * @return 読書記録エンティティのリスト
	 */
	List<ReadingRecord> selectByAccountId(Integer accountId);
	
	/**
	 * アカウントIDを必須とし条件に合う読書記録データを探す
	 * 
	 * @param accountId 必須項目
	 * @param readDate 
	 * @param titleKeywords キーワードに%をつけないので注意
	 * @return 条件を満たした読書記録エンティティのリスト
	 */
	List<ReadingRecord> selectByAccountIdAndSearchParam(@Param("accountId") Integer accountId, @Param("readDate") LocalDate readDate, @Param("titleKeywords") List<String> titleKeywords);
	
	/**
	 * IDが一致する読書記録データを探す
	 * 
	 * @param id
	 * @return 読書記録エンティティ
	 */
	ReadingRecord selectById(@Param("id") Integer id);
	
	/**
	 * 読書記録のデータを追加する
	 * 
	 * @param readingRecord 追加する読書記録データ
	 */
	void insert(ReadingRecord readingRecord);
	
	/**
	 * 指定したIDの読書記録のデータを更新する
	 * 
//	 * @param readingRecord id=対象データ, accountId title readDate bookmark freeText=更新する内容
	 */
	void update(ReadingRecord readingRecord);
	
	/**
	 * 指定したIDの読書記録のデータの削除フラグを立てる(1に変える)
	 * @param id 削除フラグを立てる読書記録データのID
	 */
	void updateByIsDeleted(@Param("id") Integer id);
}

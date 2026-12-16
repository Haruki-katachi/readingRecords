package com.example.readingRecords.service.impl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.readingRecords.entity.ReadingRecord;
import com.example.readingRecords.repository.ReadingRecordMapper;
import com.example.readingRecords.service.ReadingRecordService;

import lombok.RequiredArgsConstructor;

/**
 * ReadingRecordService実装クラス
 */
@Service
@Transactional
@RequiredArgsConstructor
public class ReadingRecordServiceImpl implements ReadingRecordService {
	
	private final ReadingRecordMapper mapper;
	
	@Override
	public List<ReadingRecord> selectByAccountId(Integer accountId) {
		return mapper.selectByAccountId(accountId);
	}

	@Override
	public List<ReadingRecord> selectByAccountIdAndSearchParam(Integer accountId, LocalDate readDate, String titleKeyword) {
		List<String> titleKeywords;
		//タイトルキーワードがnullか空白でないか
		if(titleKeyword != null && !titleKeyword.isBlank()) {
			//空白を区切りにリスト化してすべての要素の先頭と末尾に%をつける
			titleKeywords = new ArrayList<>(Arrays.asList(titleKeyword.split("[\\s　]+")));
			titleKeywords.replaceAll(s -> "%" + s + "%");
		} else {
			titleKeywords = null;
		}
		
		return mapper.selectByAccountIdAndSearchParam(accountId, readDate, titleKeywords);
	}

	@Override
	public ReadingRecord selectById(Integer id) {
		return mapper.selectById(id);
	}

	@Override
	public void register(ReadingRecord readingRecord) {
		mapper.insert(readingRecord);
	}

	@Override
	public void update(ReadingRecord readingRecord) {
		mapper.update(readingRecord);
	}

	@Override
	public void delete(Integer id) {
		mapper.updateByIsDeleted(id);
	}

}

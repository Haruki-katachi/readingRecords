package com.example.readingRecords.service.impl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.readingRecords.entity.Account;
import com.example.readingRecords.entity.LoginUser;
import com.example.readingRecords.repository.AccountMapper;
import com.example.readingRecords.service.AccountService;

import lombok.RequiredArgsConstructor;

/**
 * AccountService実装クラス
 */
@Service
@Transactional
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
	
	private final AccountMapper accountMapper;
	private final PasswordEncoder encoder;

	@Override
	public void register(Account account) {
		String encodedPassword = encoder.encode(account.getPassword());
		account.setPassword(encodedPassword);
		accountMapper.insert(account);
	}

	@Override
	public boolean existsByEmail(String email) {
		return accountMapper.existsByEmail(email);
	}
	
	@Override
	public boolean passwordCheck(LoginUser loginUser, String password) {
		
		Account account = accountMapper.selectByEmail(loginUser.getUsername());
		
		if(encoder.matches(password, account.getPassword())) {
			return true;
		} else {
			return false;
		}
	}
	
	@Override
	public boolean existsByEmailAndNotId(String email, Integer id) {
		return accountMapper.existsByEmailAndNotId(email, id);
	}

	@Override
	public void update(Account account) {
		if(account.getPassword() != null && !(account.getPassword().isBlank())) {
			String encodedPassword = encoder.encode(account.getPassword());
			account.setPassword(encodedPassword);
		} else {
			account.setPassword(null);
		}
		
		accountMapper.update(account);
	}
}

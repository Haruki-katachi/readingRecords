package com.example.readingRecords.service.impl;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.readingRecords.entity.Account;
import com.example.readingRecords.entity.LoginUser;
import com.example.readingRecords.repository.AccountMapper;

import lombok.RequiredArgsConstructor;
/**
 * UserDetailsService実装クラス
 */
@Service
@RequiredArgsConstructor
public class LoginUserDetailsServiceImpl implements UserDetailsService {
	private final AccountMapper accountMapper;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Account account = accountMapper.selectByEmail(username);
		
		if(account != null) {
			return new LoginUser(account);
		} else {
			throw new UsernameNotFoundException(username + " => 指定しているメールアドレスは存在しません");
		}
	}

}

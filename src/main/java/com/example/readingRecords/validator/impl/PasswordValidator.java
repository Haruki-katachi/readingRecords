package com.example.readingRecords.validator.impl;

import com.example.readingRecords.validator.ValidPassword;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;


public class PasswordValidator implements ConstraintValidator<ValidPassword, String> {
	private static final String PASSWORD_PATTERN =
			"^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{8,}$";
	
	@Override
	public boolean isValid(String password, ConstraintValidatorContext context) {
		if(password == null || password.isEmpty()) {
			return true;
		}
		
		return password.matches(PASSWORD_PATTERN);
	}
}

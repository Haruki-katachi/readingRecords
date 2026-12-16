package com.example.readingRecords.validator;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.example.readingRecords.validator.impl.PasswordValidator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

/**
 * パスワードバリデーション用のアノテーション
 * 空文字またはnullはtrueを返すので注意
 */
@Documented
@Constraint(validatedBy = PasswordValidator.class)
@Target({ElementType.FIELD, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidPassword {
	String message() default "パスワードは8文字以上で、英大文字・小文字・数字を含めてください";
	Class<?>[] groups() default {};
	Class<? extends Payload>[] payload() default {};
}

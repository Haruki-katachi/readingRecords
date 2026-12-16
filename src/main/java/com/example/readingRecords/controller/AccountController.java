package com.example.readingRecords.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.readingRecords.entity.Account;
import com.example.readingRecords.entity.LoginUser;
import com.example.readingRecords.form.AccountForm;
import com.example.readingRecords.form.LoginForm;
import com.example.readingRecords.formGroup.CreateGroup;
import com.example.readingRecords.formGroup.UpdateGroup;
import com.example.readingRecords.helper.AccountHelper;
import com.example.readingRecords.service.AccountService;

import lombok.RequiredArgsConstructor;

/**
 * アカウントコントローラー
 */
@Controller
@RequiredArgsConstructor
public class AccountController {
	
	private final AccountService service;
	/**
	 * アカウント登録のフォームを表示する
	 * 
	 * @param form isNewがtrueのアカウントフォーム
	 * @return アカウント系のフォームテンプレート
	 */
	@GetMapping("/account-register")
	public String showCreateAccount(@ModelAttribute AccountForm form) {
		form.setIsNew(true);
		return "accountForm";
	}
	/**
	 * アカウントの登録処理をする
	 * 
	 * @param form アカウントフォーム
	 * @param bindingResult バリデーターの結果
	 * @param model 画面に渡すデータ
	 * @param attributes リダイレクト時に渡すデータ
	 * @return アカウントフォームテンプレート、またはログインへのリダイレクト
	 */
	@PostMapping("/account-register")
	public String createAccount(@Validated(CreateGroup.class) AccountForm form,
			BindingResult bindingResult,
			Model model,
			RedirectAttributes attributes) {
		//バリデーションエラーがある場合、フォーム画面に戻る
		if(bindingResult.hasErrors()) {
			form.setIsNew(true);
			return "accountForm";
		}
		//メールアドレスが既に登録されている場合、エラーメッセージをセットしてフォーム画面に戻る
		if(service.existsByEmail(form.getEmail())) {
			model.addAttribute("error", "既にこのメールアドレスは登録されています");
			form.setIsNew(true);
			return "accountForm";
		}
		//フォームをエンティティに変換し登録処理
		Account account = AccountHelper.convertAccount(form);
		service.register(account);
		//メッセージをセットしてログインへリダイレクト
		attributes.addFlashAttribute("message", "アカウントが作成されました");
		return "redirect:/login";
	}
	/**
	 * ログインフォームを表示する
	 * 
	 * @param form ログインフォーム
	 * @return ログインフォームテンプレート
	 */
	@GetMapping("/login")
	public String showLogin(@ModelAttribute LoginForm form) {
		return "loginForm";
	}
	/**
	 * アカウント修正画面を表示する
	 * 
	 * @param loginUser ログインユーザー
	 * @param model 画面に渡すデータ
	 * @return アカウントフォームテンプレート
	 */
	@GetMapping("/edit-account")
	public String editAccount(@AuthenticationPrincipal LoginUser loginUser,
			Model model) {
		//ログインユーザーのアカウントエンティティをフォームに変換
		Account target = loginUser.getAccount();
		AccountForm form = AccountHelper.convertAccountForm(target);
		form.setIsNew(false);
		//フォームをセット
		model.addAttribute("accountForm", form);
		
		return "accountForm";
	}
	/**
	 * アカウントの更新処理を行い更新成功画面へリダイレクトする
	 * 
	 * @param form アカウントフォーム
	 * @param bindingResult バリデーターの結果
	 * @param model 画面に渡すデータ
	 * @param loginUser ログインユーザー
	 * @return 更新成功画面へリダイレクト
	 */
	@PostMapping("/update-account")
	public String updateAccount(@Validated(UpdateGroup.class) AccountForm form,
			BindingResult bindingResult,
			Model model,
			@AuthenticationPrincipal LoginUser loginUser) {
		//バリデーションのエラーがある場合、アカウントフォームへ戻る
		if(bindingResult.hasErrors()) {
			form.setIsNew(false);
			return "accountForm";
		}
		//フォームのIDのデータを除外してメールアドレスが既に登録されている場合、エラーメッセージをセットしてフォーム画面に戻る
		if(service.existsByEmailAndNotId(form.getEmail(), form.getId())) {
			model.addAttribute("error", "既にこのメールアドレスは登録されています");
			form.setIsNew(false);
			return "accountForm";
		}
		//現在のパスワードが登録されているものと違う場合、エラーメッセージをセットしてフォーム画面に戻る
		if(!(service.passwordCheck(loginUser, form.getOldPassword()))) {
			model.addAttribute("error", "パスワードが違います");
			form.setIsNew(false);
			return "accountForm";
		}
		//IDを強制的にログインユーザーのものにする
		form.setId(loginUser.getAccount().getId());
		//フォームをエンティティ変換して更新処理
		Account account = AccountHelper.convertAccount(form);
		service.update(account);
		return "redirect:/update-success";
	}
	
	@GetMapping("/update-success")
	public String showUpdateSuccess() {
		return "updateSuccess";
	}
}

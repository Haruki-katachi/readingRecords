package com.example.readingRecords.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.readingRecords.entity.LoginUser;
import com.example.readingRecords.entity.ReadingRecord;
import com.example.readingRecords.form.ReadingRecordForm;
import com.example.readingRecords.form.SearchForm;
import com.example.readingRecords.formGroup.CreateGroup;
import com.example.readingRecords.formGroup.UpdateGroup;
import com.example.readingRecords.helper.ReadingRecordHelper;
import com.example.readingRecords.service.ReadingRecordService;

import lombok.RequiredArgsConstructor;


/**
 * 読書記録コントローラー
 */
@Controller
@RequiredArgsConstructor
public class ReadingRecordController {
	
	private final ReadingRecordService service;
	/**
	 * リストを表示する
	 * 
	 * @param loginUser ログインユーザー
	 * @param form 検索フォーム
	 * @param model 画面に渡すデータ
	 * @return リスト画面のテンプレート
	 */
	@GetMapping("/")
	public String showList(@AuthenticationPrincipal LoginUser loginUser,
			SearchForm form,
			Model model) {
		List<ReadingRecord> readingRecords;
		//検索フォームに入力があるかでリストの探す処理を変える
		if(form.getDate() != null || (form.getTitleKeyword() != null && !form.getTitleKeyword().isBlank())) {
			readingRecords = service.selectByAccountIdAndSearchParam(loginUser.getAccount().getId(), form.getDate(), form.getTitleKeyword());
		} else {
			readingRecords = service.selectByAccountId(loginUser.getAccount().getId());
		}
		//リストをセット
		model.addAttribute("readingRecords", readingRecords);
		
		return "list";
	}
	/**
	 * 読書記録登録フォームを表示する
	 * 
	 * @param loginUser ログインユーザー
	 * @param form isNewがtrueの読書記録フォーム
	 * @param model 画面に渡すデータ
	 * @return 読書記録フォーム画面テンプレート
	 */
	@GetMapping("/register")
	public String showRegister(@AuthenticationPrincipal LoginUser loginUser,
			@ModelAttribute ReadingRecordForm form,
			Model model) {
		//フォームにログインユーザーのアカウントIDと現在の日付をセット
		form.setAccountId(loginUser.getAccount().getId());
		form.setReadDate(LocalDate.now());
		form.setIsNew(true);
		//フォームをセット
		model.addAttribute("readingRecordForm", form);
		return "recordForm";
	}
	/**
	 * 読書記録の登録処理をする
	 * @param form 読書記録のフォーム
	 * @param bindingResult バリデーターの結果
	 * @param loginUser ログインユーザー
	 * @param model 画面に渡すデータ
	 * @param attributes リダイレクト時に渡すデータ
	 * @return 読書記録のフォームテンプレート、またはリスト画面へのリダイレクト
	 */
	@PostMapping("/register")
	public String register(@Validated(CreateGroup.class) ReadingRecordForm form,
			BindingResult bindingResult,
			@AuthenticationPrincipal LoginUser loginUser,
			Model model,
			RedirectAttributes attributes) {
		//バリデーションのエラーがある場合、読書記録のフォームに戻る
		if(bindingResult.hasErrors()) {
			form.setIsNew(true);
			return "recordForm";
		}
		//登録するアカウントIDをログインユーザーのものにする
		form.setAccountId(loginUser.getAccount().getId());
		//フォームをエンティティに変換して登録処理をする
		ReadingRecord readingRecord = ReadingRecordHelper.convertReadingRecord(form);
		service.register(readingRecord);
		//メッセージをセット
		attributes.addFlashAttribute("message", "登録しました");
		return "redirect:/";
	}
	/**
	 * 読書記録の詳細画面を表示する
	 * 
	 * @param id パスで指定された読書記録のID
	 * @param loginUser ログインユーザー
	 * @param model 画面に渡すデータ
	 * @param attributes リダイレクト時に渡すデータ
	 * @return 詳細画面のテンプレート、またはリスト画面にリダイレクト
	 */
	@GetMapping("/detail/{id}")
	public String showDetail(@PathVariable("id") Integer id, @AuthenticationPrincipal LoginUser loginUser,
			Model model, RedirectAttributes attributes) {
		//読書記録を取得
		ReadingRecord readingRecord = service.selectById(id);
		//読書記録が存在してログインユーザーのものであるか
		if((readingRecord != null) && (loginUser.getAccount().getId() == readingRecord.getAccountId())) {
			//読書記録をセット
			model.addAttribute("readingRecord", service.selectById(id));
			return "detail";
		} else {
			//エラーメッセージをセットしてリダイレクト
			attributes.addFlashAttribute("error", "記録が見つかりません");
			return "redirect:/";
		}
	}
	/**
	 * 読書記録の修正画面を表示する
	 * 
	 * @param id パスで指定された読書記録のID
	 * @param loginUser ログインユーザー
	 * @param model 画面に渡すデータ
	 * @param attributes リダイレクト時に渡すデータ
	 * @return 読書記録フォームテンプレート、またはリスト画面へのリダイレクト
	 */
	@GetMapping("/edit/{id}")
	public String showEdit(@PathVariable("id") Integer id, @AuthenticationPrincipal LoginUser loginUser, Model model, RedirectAttributes attributes) {
		//読書記録の取得
		ReadingRecord readingRecord = service.selectById(id);
		//読書記録が存在してログインユーザーのものか
		if((readingRecord != null) && (loginUser.getAccount().getId() == readingRecord.getAccountId())) {
			//エンティティをフォームに変換してセット
			ReadingRecordForm form = ReadingRecordHelper.convertReadingRecordForm(readingRecord);
			form.setIsNew(false);
			model.addAttribute("readingRecordForm", form);
			
			return "recordForm";
		} else {
			//エラーメッセージをセット
			attributes.addFlashAttribute("error", "記録が見つかりません");
			return "redirect:/";
		}
	}
	/**
	 * 読書記録の更新処理を行う
	 * 
	 * @param form 読書記録フォーム
	 * @param bindingResult バリデーターの結果
	 * @param loginUser ログインユーザー
	 * @param attributes リダイレクト時に渡すデータ
	 * @return 読書記録フォームのテンプレート、またはリスト画面へのリダイレクト
	 */
	@PostMapping("/update")
	public String update(@Validated(UpdateGroup.class) ReadingRecordForm form,
			BindingResult bindingResult,
			@AuthenticationPrincipal LoginUser loginUser,
			RedirectAttributes attributes) {
		//バリデーションのエラーがある場合、読書記録のフォームに戻る
		if(bindingResult.hasErrors()) {
			form.setIsNew(false);
			return "recordForm";
		}
		//フォームのIDの読書記録を取得
		ReadingRecord existingRecord = service.selectById(form.getId());
		//読書記録がログインユーザーのものか
		if(existingRecord != null && existingRecord.getAccountId() == loginUser.getAccount().getId()) {
			//登録するアカウントIDをログインユーザーのものにする
			form.setAccountId(loginUser.getAccount().getId());
			//フォームをエンティティに変換して更新
			ReadingRecord readingRecord = ReadingRecordHelper.convertReadingRecord(form);
			service.update(readingRecord);
			//メッセージをセット
			attributes.addFlashAttribute("message", "更新しました");
		} else {
			//エラーメッセージをセット
			attributes.addFlashAttribute("error", "不正な操作です");
		}
		
		return "redirect:/";
	}
	/**
	 * 読書記録の削除処理を行う
	 * 
	 * @param id 読書記録のID
	 * @param loginUser ログインユーザー
	 * @param attributes リダイレクト時に渡すデータ
	 * @return リスト画面へのリダイレクト
	 */
	@PostMapping("/delete")
	public String delete(@RequestParam("id") Integer id, @AuthenticationPrincipal LoginUser loginUser, RedirectAttributes attributes) {
		//読書記録を取得
		ReadingRecord readingRecord = service.selectById(id);
		//読書記録がログインユーザーのものか
		if(readingRecord != null && readingRecord.getAccountId() == loginUser.getAccount().getId()) {
			//削除処理を行いメッセージをセット
			service.delete(id);
			attributes.addFlashAttribute("message", "削除しました");
		} else {
			//エラーメッセージをセット
			attributes.addFlashAttribute("error", "不正な操作です");
		}
		return "redirect:/";
	}
}

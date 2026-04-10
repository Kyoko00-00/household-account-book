package org.example.kakeiboapp;

import com.example.BudgetEntry;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class BudgetController {

    // クラスのフィールドとしてリストを持つ（これでデータが保持される）
    private List<BudgetEntry> history = new ArrayList<>();

    // コンストラクタで初期データを少し入れておく
    public BudgetController() {
        history.add(new BudgetEntry("2026-04-09", "ランチ", 1000));
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("list", history);
        // 新規登録用の空の箱も渡しておく（バインディング用）
        model.addAttribute("newEntry", new BudgetEntry());
        return "index";
    }

    @PostMapping("/add")
    public String addEntry(@ModelAttribute BudgetEntry entry) {
        // 画面から届いたバトンをリストに追加！
        history.add(entry);
        // 追加し終わったら、トップページに「リダイレクト（再読み込み）」させる
        return "redirect:/";
    }
}
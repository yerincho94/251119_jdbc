package kr.java.jdbc.controller;

import kr.java.jdbc.repository.BoardRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping // "/"
public class BoardController {
    private final BoardRepository boardRepository; // 의존성 주입

    public BoardController(BoardRepository boardRepository) {
        this.boardRepository = boardRepository;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("boards", boardRepository.findAll());
        return "index";
    }

    @PostMapping
    public String form(@RequestParam("content") String content) {
        boardRepository.save(content);
        return "redirect:/";
    }

    @PostMapping("/login")
    public String login(@RequestParam("username") String username) {
        if(boardRepository.login(username)) {
            System.out.println("로그인 성공");
        } else {
            System.out.println("로그인 실패");
        }
        return "redirect:/";
    }

}

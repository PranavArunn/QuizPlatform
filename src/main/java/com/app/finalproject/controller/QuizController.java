package com.app.finalproject.controller;

import com.app.finalproject.model.Question;
import com.app.finalproject.service.QuestionsService;
import com.app.finalproject.service.QuizUserDetailService;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Controller
public class QuizController {

    private final QuizUserDetailService userDetailsService;
    private final AuthenticationManager authenticationManager;
    private final QuestionsService questionsService;

    public QuizController(QuizUserDetailService userDetailsService, AuthenticationManager authenticationManager, QuestionsService questionsService) {
        this.userDetailsService = userDetailsService;
        this.authenticationManager = authenticationManager;
        this.questionsService = questionsService;
    }

    @GetMapping("/login")
    public String login() {
        return "Login";
    }

    @GetMapping("/register")
    public String register() {
        return "Registration";
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam String username, @RequestParam String password,@RequestParam String email, @RequestParam String role) {
        try {
            userDetailsService.registerUser(username, password, email, role);
        } catch (Exception userExistsAlready) {
            return "redirect:/Registration?error";
        }

        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
        SecurityContextHolder.getContext().setAuthentication(authentication);

        return "redirect:/Login?success";
    }

    @GetMapping("/home")
    public String home(Authentication authentication) {

        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        return isAdmin ? "redirect:/quizlist" : "redirect:/quiz";
    }

    @GetMapping("/quizlist")
    public String quizList(Model model){
        model.addAttribute("questions", questionsService.loadQuizzes());
        return "QuizList";
    }

    @GetMapping("/quiz")
    public String quiz(Model model){
        model.addAttribute("questions", questionsService.loadQuizzes());
        return "Quiz";
    }

    @GetMapping("/addquiz")
    public String showAddQuiz() {
        return "addQuiz";
    }

    @PostMapping("/addquiz")
    public String addQuiz(@RequestParam int id, @RequestParam String questionText,
                          @RequestParam ArrayList<String> options,
                          @RequestParam String correctAnswer, Model model) {
        Question question = new Question(id, questionText, options, correctAnswer);

        if (!questionsService.addQuiz(question)) {
            model.addAttribute("error", "Question already exists");
            return "addQuiz";
        }
        return "redirect:/home";
    }

    @GetMapping("/editquiz/{id}")
    public String showEditQuiz(@PathVariable int id, Model model) {
        Question question = questionsService.getQuiz(id);
        if (question == null) {
            return "redirect:/home";
        }
        model.addAttribute("question", question);
        return "editquiz";
    }

    @PutMapping("/editquiz")
    public String editQuiz(@ModelAttribute Question question) {
        questionsService.editQuiz(question);
        return "redirect:/home";
    }

    @DeleteMapping("/deletequiz/{id}")
    public String deleteQuiz(@PathVariable int id) {
        questionsService.deleteQuiz(id);
        return "redirect:/home";
    }

    @PostMapping("/submit")
    public String submit(@RequestParam Map<String, String> answers,
                         RedirectAttributes redirectAttributes) {
        List<Question> questions = questionsService.loadQuizzes();
        int score = 0;

        for (Question q : questions) {
            String answer = answers.get(String.valueOf(q.getId()));
            if (answer != null && answer.equals(q.getCorrectAnswer())) {
                score++;
            }
        }

        redirectAttributes.addFlashAttribute("score", score);
        redirectAttributes.addFlashAttribute("total", questions.size());
        return "redirect:/result";
    }

    @GetMapping("/result")
    public String result() {
        return "result";
    }
}

package com.belajar.quiz.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.belajar.quiz.model.Player;
import com.belajar.quiz.model.Quest;
import com.belajar.quiz.model.Question;
import com.belajar.quiz.repository.PlayerRepository;
import com.belajar.quiz.repository.QuestRepository;
import com.belajar.quiz.repository.QuestionRepository;

@Component
public class DataSeeder implements CommandLineRunner {

    private final PlayerRepository playerRepository;
    private final QuestRepository questRepository;
    private final QuestionRepository questionRepository;

    public DataSeeder(PlayerRepository playerRepository, QuestRepository questRepository,
            QuestionRepository questionRepository) {
        this.playerRepository = playerRepository;
        this.questRepository = questRepository;
        this.questionRepository = questionRepository;
    }

    @Override
    public void run(String... args) {
        if (playerRepository.count() == 0) {
            playerRepository.save(new Player("Adika Sigma"));
        }
        if (questRepository.count() > 0) {
            return; 
        }

        Quest function = questRepository.save(new Quest("Function", 1));
        Quest sejarah = questRepository.save(new Quest("Sejarah JavaScript", 2));
        Quest perulangan = questRepository.save(new Quest("Perulangan", 3));

        questionRepository.saveAll(List.of(
                // Quest 1: Function
                soal(function, "Kata kunci untuk membuat function di JavaScript adalah...",
                        "func", "define", "function", "method", "C"),
                soal(function, "Apa hasil dari: function tambah(a, b) { return a + b; } console.log(tambah(2, 3));",
                        "5", "23", "undefined", "error", "A"),
                soal(function, "Penulisan arrow function yang benar adalah...",
                        "(a, b) -> a + b", "(a, b) => a + b", "function => (a, b) a + b", "(a, b) = a + b", "B"),
                soal(function, "Function tanpa perintah return mengembalikan nilai...",
                        "0", "null", "\"\" (string kosong)", "undefined", "D"),
                soal(function, "Pada function tambah(a, b), kata a dan b disebut...",
                        "Argumen", "Parameter", "Variabel global", "Return value", "B"),

                // Quest 2: Sejarah JavaScript
                soal(sejarah, "Siapa pembuat JavaScript?",
                        "Brendan Eich", "James Gosling", "Guido van Rossum", "Bjarne Stroustrup", "A"),
                soal(sejarah, "JavaScript pertama kali dibuat pada tahun...",
                        "1989", "1991", "1995", "2005", "C"),
                soal(sejarah, "Apa nama awal JavaScript saat pertama dikembangkan?",
                        "Oak", "Ruby", "Delphi", "Mocha", "D"),
                soal(sejarah, "JavaScript pertama kali hadir di browser...",
                        "Internet Explorer", "Netscape Navigator", "Google Chrome", "Mozilla Firefox", "B"),
                soal(sejarah, "Standar resmi bahasa JavaScript disebut...",
                        "TypeScript", "CoffeeScript", "ECMAScript", "WebAssembly", "C"),

                // Quest 3: Perulangan
                soal(perulangan, "Perulangan yang cocok jika jumlah pengulangannya sudah diketahui adalah...",
                        "if", "for", "switch", "try", "B"),
                soal(perulangan, "Apa output dari: for (let i = 0; i < 3; i++) { console.log(i); }",
                        "1 2 3", "0 1 2 3", "0 1 2", "1 2", "C"),
                soal(perulangan, "Perulangan yang isinya dijalankan minimal satu kali adalah...",
                        "while", "for", "if", "do...while", "D"),
                soal(perulangan, "Kata kunci untuk menghentikan perulangan seketika adalah...",
                        "break", "stop", "exit", "end", "A"),
                soal(perulangan, "Fungsi continue di dalam perulangan adalah...",
                        "Menghentikan seluruh perulangan", "Keluar dari function",
                        "Melewati putaran saat ini dan lanjut ke putaran berikutnya",
                        "Mengulang perulangan dari awal", "C")));
    }

    private Question soal(Quest quest, String teks, String a, String b, String c, String d, String kunci) {
        Question q = new Question(null, teks, a, b, c, d, kunci);
        q.setQuest(quest);
        return q;
    }
}
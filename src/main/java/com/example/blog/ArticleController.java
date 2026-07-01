package com.example.blog;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/articles")
public class ArticleController {
    
    // Liste en mémoire (pas de base de données)
    private List<String> articles = new ArrayList<>();
    
    public ArticleController() {
        // Quelques articles de démo
        articles.add("Premier article");
        articles.add("Deuxième article");
    }
    
    @GetMapping
    public List<String> getArticles() {
        return articles;
    }
    
    @PostMapping
    public String addArticle(@RequestBody String article) {
        articles.add(article);
        return "Article ajouté : " + article;
    }
    
    @GetMapping("/health")
    public String health() {
        return "OK - Blog fonctionne !";
    }
}

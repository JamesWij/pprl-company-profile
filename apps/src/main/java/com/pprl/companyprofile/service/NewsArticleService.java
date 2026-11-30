package com.pprl.companyprofile.service;

import com.pprl.companyprofile.model.NewsArticle;
import com.pprl.companyprofile.repository.NewsArticleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class NewsArticleService {

    private final NewsArticleRepository newsArticleRepository;

    public NewsArticleService(NewsArticleRepository newsArticleRepository) {
        this.newsArticleRepository = newsArticleRepository;
    }

    public List<NewsArticle> getPublishedNews() {
        return newsArticleRepository.findByPublishedTrueOrderByPublishedDateDesc();
    }

    public List<NewsArticle> getTop3PublishedNews() {
        return newsArticleRepository.findTop3ByPublishedTrueOrderByPublishedDateDesc();
    }

    public List<NewsArticle> getAllNewsForAdmin() {
        return newsArticleRepository.findAllByOrderByPublishedDateDesc();
    }

    public Optional<NewsArticle> getById(Long id) {
        return newsArticleRepository.findById(id);
    }

    @Transactional
    public NewsArticle save(NewsArticle article) {
        if (article.getId() == null) {
            article.setCreatedAt(LocalDateTime.now());
        }
        article.setUpdatedAt(LocalDateTime.now());
        return newsArticleRepository.save(article);
    }

    @Transactional
    public void delete(Long id) {
        newsArticleRepository.deleteById(id);
    }

    public long countPublished() {
        return newsArticleRepository.countByPublishedTrue();
    }
}

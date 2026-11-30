package com.pprl.companyprofile.repository;

import com.pprl.companyprofile.model.NewsArticle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NewsArticleRepository extends JpaRepository<NewsArticle, Long> {
    List<NewsArticle> findByPublishedTrueOrderByPublishedDateDesc();
    List<NewsArticle> findTop3ByPublishedTrueOrderByPublishedDateDesc();
    List<NewsArticle> findAllByOrderByPublishedDateDesc();
    long countByPublishedTrue();
}

package sio.devoir2magazine.services;

import org.springframework.stereotype.Service;
import sio.devoir2magazine.dto.ArticlePigisteDto;
import sio.devoir2magazine.repositories.ArticleRepository;

import java.util.List;

@Service
public class ArticleService {
    private final ArticleRepository articleRepository;
    public ArticleService(ArticleRepository repo) { this.articleRepository = repo; }

    public List<ArticlePigisteDto> getByMagazineId(int numMag) {
        return articleRepository.findAllByMagazineId(numMag);
    }

    public int getTotalMontantByIdArticle(int numMag)
    {
        return articleRepository.getMontantByIdArticle(numMag);
    }

}

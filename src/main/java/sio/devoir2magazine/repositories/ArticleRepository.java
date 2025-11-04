package sio.devoir2magazine.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import sio.devoir2magazine.dto.ArticlePigisteDto;
import sio.devoir2magazine.entities.Article;

import java.util.List;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long>
{
    @Query("""
           select new sio.devoir2magazine.dto.ArticlePigisteDto(
               a.id,
               a.titreArticle,
               a.nbFeuillets,
               p.nomPigiste
           )
           from Article a
           join Pigiste p on p.id = a.numPig
           where a.numMag = :numMag
           order by a.id
           """)
    List<ArticlePigisteDto> findAllByMagazineId(@Param("numMag") int numMag);

    @Query("""
   select sum(p.prixFeuillet)
   from Article a
   join Pigiste p on p.id = a.numPig
   where a.id = :idArticle
""")
    Integer getMontantByIdArticle(@Param("id") Integer idArticle);
}

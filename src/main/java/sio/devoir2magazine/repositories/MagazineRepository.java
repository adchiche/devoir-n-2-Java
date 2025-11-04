package sio.devoir2magazine.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import sio.devoir2magazine.dto.MagazineSpecialiteDto;
import sio.devoir2magazine.entities.Magazine;

import java.util.List;

@Repository
public interface MagazineRepository extends JpaRepository<Magazine, Integer>
{
    @Query("""
       select new sio.devoir2magazine.dto.MagazineSpecialiteDto(
           m.id,
           m.nomMag,
           s.nomSpe
       )
       from Magazine m
       join Specialite s on s.id = m.numSpecialite
       """)
    List<MagazineSpecialiteDto> findAllMagazinesWithSpecialite();

    @Query("""
   select sum(a.nbFeuillets)
   from Article a
   join Pigiste p on p.id = a.numPig
   where a.numMag = :numMag
""")
    Integer sumMontantByIdMagazine(@Param("numMag") Integer numMag);
}
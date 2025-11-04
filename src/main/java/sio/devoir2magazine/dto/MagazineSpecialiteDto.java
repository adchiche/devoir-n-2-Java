package sio.devoir2magazine.dto;

public class MagazineSpecialiteDto {
    private Integer id;
    private String nomMag;
    private String nomSpecialite;

    public MagazineSpecialiteDto(Integer id, String nomMag, String nomSpecialite) {
        this.id = id;
        this.nomMag = nomMag;
        this.nomSpecialite = nomSpecialite;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNomMag() {
        return nomMag;
    }

    public void setNomMag(String nomMag) {
        this.nomMag = nomMag;
    }

    public String getNomSpecialite() {
        return nomSpecialite;
    }

    public void setNomSpecialite(String nomSpecialite) {
        this.nomSpecialite = nomSpecialite;
    }
}

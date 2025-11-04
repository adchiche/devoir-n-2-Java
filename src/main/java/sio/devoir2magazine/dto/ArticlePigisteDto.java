package sio.devoir2magazine.dto;

public class ArticlePigisteDto {
    private Integer id;
    private String  titreArticle;
    private Integer nbFeuillets;
    private String  nomPigiste;

    public ArticlePigisteDto(Integer id, String titreArticle, Integer nbFeuillets, String nomPigiste) {
        this.id = id;
        this.titreArticle = titreArticle;
        this.nbFeuillets = nbFeuillets;
        this.nomPigiste = nomPigiste;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitreArticle() {
        return titreArticle;
    }

    public void setTitreArticle(String titreArticle) {
        this.titreArticle = titreArticle;
    }

    public Integer getNbFeuillets() {
        return nbFeuillets;
    }

    public void setNbFeuillets(Integer nbFeuillets) {
        this.nbFeuillets = nbFeuillets;
    }

    public String getNomPigiste() {
        return nomPigiste;
    }

    public void setNomPigiste(String nomPigiste) {
        this.nomPigiste = nomPigiste;
    }
}

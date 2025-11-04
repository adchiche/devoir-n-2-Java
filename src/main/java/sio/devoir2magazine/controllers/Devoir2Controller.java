package sio.devoir2magazine.controllers;
import javafx.collections.FXCollections;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.springframework.stereotype.Component;
import sio.devoir2magazine.dto.ArticlePigisteDto;
import sio.devoir2magazine.dto.MagazineSpecialiteDto;
import sio.devoir2magazine.entities.Magazine;
import sio.devoir2magazine.services.ArticleService;
import sio.devoir2magazine.services.MagazineService;

import java.net.URL;
import java.util.ResourceBundle;

@Component
public class Devoir2Controller implements Initializable {

    private final ArticleService articleService;
    private Alert alert;

    private final MagazineService magazineService;
    @FXML
    private Button btnAjouterArticle;
    @FXML
    private TableColumn tcNomSpecialite;
    @FXML
    private TextField txtMontantMagazine;
    @FXML
    private ComboBox cboChoixPigiste;
    @FXML
    private TableColumn tcNbPages;
    @FXML
    private Slider sldNbPages;
    @FXML
    private TableView<MagazineSpecialiteDto> tvMagazines;
    @FXML
    private TableColumn tcNumeroMagazine;
    @FXML
    private TableView<ArticlePigisteDto> tvArticles;
    @FXML
    private TextField txtMontantArticle;
    @FXML
    private TableColumn tcNomMagazine;
    @FXML
    private TableColumn tcNomPigiste;
    @FXML
    private TableColumn tcNomArticle;
    @FXML
    private TextField txtNomArticle;
    @FXML
    private TableColumn tcNumeroArticle;

    public Devoir2Controller(MagazineService magazineService, ArticleService articleService) {
        this.magazineService = magazineService;
        this.articleService = articleService;
    }

    @FXML
    public void tvArticlesClicked(Event event) {
        txtMontantArticle.setText(String.valueOf(articleService.getTotalMontantByIdArticle(tvArticles.getSelectionModel().getSelectedItem().getId())));
    }

    @FXML
    public void btnAjouterArticleClicked(Event event) {
        // A vous de jouer

    }

    @FXML
    public void tvMagazinesClicked(Event event) {
        tvArticles.setItems(FXCollections.observableList(articleService.getByMagazineId(tvMagazines.getSelectionModel().getSelectedItem().getId())));
        txtMontantMagazine.setText(String.valueOf(magazineService.getTotalMontantByIdMagazine(tvMagazines.getSelectionModel().getSelectedItem().getId())));
        // cboChoixPigiste.setSelectionModel();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur" );
        alert.setHeaderText("");

        // Le TableView des magazines
        tcNumeroMagazine.setCellValueFactory( new PropertyValueFactory<>("id"));
        tcNomMagazine.setCellValueFactory( new PropertyValueFactory<>("nomMag"));
        tcNomSpecialite.setCellValueFactory( new PropertyValueFactory<>("nomSpecialite"));

        // Le TableView des articles
        tcNumeroArticle.setCellValueFactory( new PropertyValueFactory<>("id"));
        tcNomArticle.setCellValueFactory( new PropertyValueFactory<>("titreArticle"));
        tcNbPages.setCellValueFactory( new PropertyValueFactory<>("nbFeuillets"));
        tcNomPigiste.setCellValueFactory( new PropertyValueFactory<>("nomPigiste"));

        // A vous de jouer
        tvMagazines.setItems(FXCollections.observableList(magazineService.getAllMagazineDtos()));

    }
}
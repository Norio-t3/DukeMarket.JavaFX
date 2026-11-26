package br.eti.norio.dukemarket.javafx.controller;

import br.eti.norio.dukemarket.javafx.DAO.ClienteDAO;
import br.eti.norio.dukemarket.javafx.model.Cliente;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class ScrClientesController implements Initializable {

    @FXML
    TableView<Cliente> tblCliente;

    @FXML
    TableColumn<Cliente, Integer> tcoId;

    @FXML
    TableColumn<Cliente, Long> tcoCpf;

    @FXML
    TableColumn<Cliente, String> tcoNome;

    @FXML
    TableColumn<Cliente, String> tcoEndereco;

    @FXML
    TableColumn<Cliente, String> tcoCidade;

    @FXML
    TableColumn<Cliente, String> tcoUf;

    @FXML
    TableColumn<Cliente, Calendar> tcoDataCadastro;

    @FXML
    TextField txtId;

    @FXML
    TextField txtCpf;

    @FXML
    TextField txtNome;

    @FXML
    TextField txtEndereco;

    @FXML
    TextField txtCidade;

    @FXML
    TextField txtUf;

    @FXML
    DatePicker dtpDataCadastro;

    ClienteDAO cDAO;
    Cliente cClicked;

    boolean flagNovo = false;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        bindColumns();
        carregaDados();
    }

    private void bindColumns() {
        tcoId.setCellValueFactory(new PropertyValueFactory<>("id"));
        tcoId.setStyle("-fx-alignment: CENTER_RIGHT;");

        tcoCpf.setCellValueFactory(new PropertyValueFactory<>("cpf"));
        tcoCpf.setStyle("-fx-alignment: CENTER_RIGHT;");

        tcoNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        tcoEndereco.setCellValueFactory(new PropertyValueFactory<>("endereco"));
        tcoCidade.setCellValueFactory(new PropertyValueFactory<>("cidade"));

        tcoUf.setCellValueFactory(new PropertyValueFactory<>("uf"));
        tcoUf.setStyle("-fx-alignment: CENTER;");

        tcoDataCadastro.setCellValueFactory(new PropertyValueFactory<>("dataCadastro"));
        tcoDataCadastro.setStyle("-fx-alignment: CENTER_RIGHT;");
    }

    public void carregaDados() {
        try {
            this.cDAO = new ClienteDAO();
            List<Cliente> lista = cDAO.getResults();
            if (lista != null) {
                this.tblCliente.getItems().setAll(lista);
            }
        } catch (Exception e) {
            // Ignora falha caso a tabela ainda não exista no banco
        }
    }

    @FXML
    public void btnNovoClick() {
        txtId.setText("auto");
        txtId.setEditable(false);

        txtCpf.setText("");
        txtCpf.requestFocus();

        txtNome.setText("");
        txtEndereco.setText("");
        txtCidade.setText("");
        txtUf.setText("");
        dtpDataCadastro.setValue(null);

        this.flagNovo = true;
    }

    @FXML
    public void btnSalvarClick() {
        Cliente c = new Cliente();

        c.setCpf(Long.parseLong(txtCpf.getText()));
        c.setNome(txtNome.getText());
        c.setEndereco(txtEndereco.getText());
        c.setCidade(txtCidade.getText());
        c.setUf(txtUf.getText());

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        c.setDataCadastro(LocalDateTime.now().format(formatter));

        if (this.flagNovo) {
            c.setId(this.tblCliente.getItems().size() + 1);
            this.tblCliente.getItems().add(c);
            this.flagNovo = false;
        } else if (this.cClicked != null) {
            c.setId(this.cClicked.getId());
            int index = this.tblCliente.getItems().indexOf(this.cClicked);
            if (index >= 0) {
                this.tblCliente.getItems().set(index, c);
            }
        }
    }

    @FXML
    public void btnExcluirClick() {
        if (this.cClicked != null) {
            Alert alert = new Alert(AlertType.CONFIRMATION);
            alert.setTitle("Confirma Exclusão de Cliente?");
            alert.setHeaderText(cClicked.getNome());
            alert.setContentText("Tem certeza que deseja excluir ?");

            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                this.tblCliente.getItems().remove(this.cClicked);
            }
            this.tblCliente.getSelectionModel().clearSelection();
            cClicked = null;
        } else {
            Alert alert = new Alert(AlertType.WARNING);
            alert.setTitle("Ops!");
            alert.setHeaderText("Atenção");
            alert.setContentText("Você deve selecionar um registro antes de excluí-lo!");
            alert.showAndWait();
        }
    }

    @FXML
    public void tblClientesOnMouseClicked() {
        this.cClicked = tblCliente.getSelectionModel().getSelectedItem();

        if (cClicked != null) {
            txtId.setText(String.valueOf(cClicked.getId()));
            txtId.setEditable(false);

            txtCpf.setText(String.valueOf(cClicked.getCpf()));
            txtNome.setText(cClicked.getNome());
            txtEndereco.setText(cClicked.getEndereco());
            txtCidade.setText(cClicked.getCidade());
            txtUf.setText(cClicked.getUf());

            if (cClicked.getDataCadastro() != null && !cClicked.getDataCadastro().isEmpty()) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
                formatter = formatter.withLocale(Locale.US);
                LocalDate date = LocalDate.parse(cClicked.getDataCadastro(), formatter);
                dtpDataCadastro.setValue(date);
            }
            dtpDataCadastro.setEditable(false);

            this.flagNovo = false;
        }
    }
}
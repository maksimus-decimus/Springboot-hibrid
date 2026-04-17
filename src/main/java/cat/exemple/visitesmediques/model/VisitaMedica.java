package cat.exemple.visitesmediques.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "VisitesMediques")
public class VisitaMedica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id_Visita")
    private Long idVisita;

    @NotBlank(message = "El nom del pacient és obligatori")
    @Size(max = 40, message = "El nom del pacient no pot superar els 40 caràcters")
    @Column(name = "Nom_Pacient", nullable = false, length = 40)
    private String nomPacient;

    @NotBlank(message = "El nom del metge és obligatori")
    @Size(max = 40, message = "El nom del metge no pot superar els 40 caràcters")
    @Column(name = "Nom_Metge", nullable = false, length = 40)
    private String nomMetge;

    @NotNull(message = "La data és obligatòria")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "Data", nullable = false)
    private LocalDate data;

    @NotBlank(message = "El diagnòstic és obligatori")
    @Size(max = 250, message = "El diagnòstic no pot superar els 250 caràcters")
    @Column(name = "Diagnostic", nullable = false, length = 250)
    private String diagnostic;

    // Constructor buit
    public VisitaMedica() {
    }

    // Constructor amb paràmetres
    public VisitaMedica(String nomPacient, String nomMetge, LocalDate data, String diagnostic) {
        this.nomPacient = nomPacient;
        this.nomMetge = nomMetge;
        this.data = data;
        this.diagnostic = diagnostic;
    }

    // Getters i Setters
    public Long getIdVisita() {
        return idVisita;
    }

    public void setIdVisita(Long idVisita) {
        this.idVisita = idVisita;
    }

    public String getNomPacient() {
        return nomPacient;
    }

    public void setNomPacient(String nomPacient) {
        this.nomPacient = nomPacient;
    }

    public String getNomMetge() {
        return nomMetge;
    }

    public void setNomMetge(String nomMetge) {
        this.nomMetge = nomMetge;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getDiagnostic() {
        return diagnostic;
    }

    public void setDiagnostic(String diagnostic) {
        this.diagnostic = diagnostic;
    }

    @Override
    public String toString() {
        return "VisitaMedica{" +
                "idVisita=" + idVisita +
                ", nomPacient='" + nomPacient + '\'' +
                ", nomMetge='" + nomMetge + '\'' +
                ", data=" + data +
                ", diagnostic='" + diagnostic + '\'' +
                '}';
    }
}

package br.itb.projeto.app.model.entity;
 
import java.time.LocalDateTime;
 
import jakarta.persistence.*;
 
@Entity

@Table(name = "Presenca")

public class Presenca {
 
    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
 
    private LocalDateTime dataCadastro;

    private LocalDateTime dataCancelamento; // ✅ Novo campo para registrar cancelamento
 
    private String codigo;
 
    // Relacionamento com Usuario

    @ManyToOne

    @JoinColumn(name = "usuario_id")

    private Usuario usuario;
 
    // Relacionamento com Evento

    @ManyToOne

    @JoinColumn(name = "evento_id")

    private Evento evento;

    private String statusPresenca;
 
    // Getters e Setters
 
    public Long getId() {

        return id;

    }
 
    public void setId(Long id) {

        this.id = id;

    }
 
    public LocalDateTime getDataCadastro() {

        return dataCadastro;

    }
 
    public void setDataCadastro(LocalDateTime dataCadastro) {

        this.dataCadastro = dataCadastro;

    }
 
    public LocalDateTime getDataCancelamento() {

        return dataCancelamento;

    }
 
    public void setDataCancelamento(LocalDateTime dataCancelamento) {

        this.dataCancelamento = dataCancelamento;

    }
 
    public String getCodigo() {

        return codigo;

    }
 
    public void setCodigo(String codigo) {

        this.codigo = codigo;

    }
 
    public Usuario getUsuario() {

        return usuario;

    }
 
    public void setUsuario(Usuario usuario) {

        this.usuario = usuario;

    }
 
    public Evento getEvento() {

        return evento;

    }
 
    public void setEvento(Evento evento) {

        this.evento = evento;

    }
 
    public String getStatusPresenca() {

        return statusPresenca;

    }
 
    public void setStatusPresenca(String statusPresenca) {

        this.statusPresenca = statusPresenca;

    }

}

 
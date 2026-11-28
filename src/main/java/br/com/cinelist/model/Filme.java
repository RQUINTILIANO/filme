package br.com.cinelist.model;
 
import java.math.BigDecimal;
 
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
 
// >>> Annotations @Entity e @Table associa a tabela ao banco de dados. <<<
@Entity
@Table(name = "filmes")
public class Filme {
 
    // >>> Annotations @Id e @GeneratedValue -  id: é a chaves primaria da tabela.<<<
    // generateValue: é responsável por registrar um novo id automaticamente.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    // >>> Annotation @NotBlank - El <<<
    @NotBlank(message = "Informe o título.")
    private String titulo;
 
    @NotBlank(message = "Informe o gênero.")
    private String genero;
 
    @NotNull(message = "Informe o ano.")
    @Min(value = 1888, message = "Informe um ano válido.")
    @Max(value = 2100, message = "Informe um ano válido.")
    private Integer ano;
 
    @NotNull(message = "Informe a avaliação.")
    @DecimalMin(value = "0.0", message = "A avaliação mínima é 0.")
    @DecimalMax(value = "10.0", message = "A avaliação máxima é 10.")
    private BigDecimal avaliacao;
 
    // Construtor vazio exigido pelo JPA.
    public Filme() {
    }
 
    // Getters e Setters: permitem ler e alterar os atributos.
    public Long getId() {
        return id;
    }
 
    public void setId(Long id) {
        this.id = id;
    }
    public String getTitulo() {
        return titulo;
    }
 
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
 
    public String getGenero() {
        return genero;
    }
 
    public void setGenero(String genero) {
        this.genero = genero;
    }
 
    public Integer getAno() {
        return ano;
    }
 
    public void setAno(Integer ano) {
        this.ano = ano;
    }
 
    public BigDecimal getAvaliacao() {
        return avaliacao;
    }
 
    public void setAvaliacao(BigDecimal avaliacao) {
        this.avaliacao = avaliacao;
    }
}

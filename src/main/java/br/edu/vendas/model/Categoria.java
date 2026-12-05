package br.edu.vendas.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tb_categoria")
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Categoria implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @NotBlank(message = "O nome da categoria é obrigatório.")
    @Size(max = 100, message = "O nome da categoria deve ter no máximo 100 caracteres.")
    @Column(nullable = false, length = 100)
    private String nome;

    // auto-relacionamento: categoria pai (nulo quando é categoria raiz)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id")
    private Categoria categoriaPai;

    @OneToMany(mappedBy = "categoriaPai", cascade = CascadeType.ALL)
    private List<Categoria> subcategorias = new ArrayList<>();

    // nível na árvore (0 = raiz), usado para fazer a indentação no select
    public int getNivel() {
        int nivel = 0;
        Categoria pai = categoriaPai;
        while (pai != null) {
            nivel++;
            pai = pai.getCategoriaPai();
        }
        return nivel;
    }

    // ex: Informática > Periféricos > Mouses
    public String getCaminho() {
        if (categoriaPai == null) {
            return nome;
        }
        return categoriaPai.getCaminho() + " > " + nome;
    }

    // ex: "-- -- Mouses" para mostrar a hierarquia no selectOneMenu
    public String getNomeIndentado() {
        return "-- ".repeat(getNivel()) + nome;
    }
}

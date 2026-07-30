package com.generation.farmacia.model;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tb_produtos")
public class Produto {

	@Id // PRIMARY KEY
    @GeneratedValue(strategy = GenerationType.IDENTITY) // AUTO_INCREMENT
	private Long id;
	
	@NotBlank(message = "O atributo título é obrigatório!")
	@Size(min = 3, max = 100, message = "O atributo título deve ter no mínimo 3 e no máximo 100 caracteres")
	@Column(length = 100)
	private String titulo;
	
	@NotBlank(message = "O atributo imagem é obrigatório!")
	@Size(min = 10, max = 1000, message = "O atributo imagem deve ter no mínimo 10 e no máximo 1000 caracteres")
	@Column(length = 1000)
	private String imagem;
	
	@NotNull(message = "O atributo preço é obrigatório!")
	@Digits(integer = 3, fraction = 2)
	@Column(precision = 5, scale = 2)
	private BigDecimal preco;
	
	@NotNull(message = "O Atributo Quantidade em Estoque é Obrigatório!")
	@PositiveOrZero(message = "O Atributo Quantidade deve ser um valor maior ou igual a zero!")
	private Integer quantidade;
	
	@ManyToOne
	@JsonIgnoreProperties("produto")
	private Categoria categoria;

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

	public String getImagem() {
		return imagem;
	}

	public void setImagem(String imagem) {
		this.imagem = imagem;
	}

	public BigDecimal getPreco() {
		return preco;
	}

	public void setPreco(BigDecimal preco) {
		this.preco = preco;
	}

	public Integer getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(Integer quantidade) {
		this.quantidade = quantidade;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}
	
	
	
	
}

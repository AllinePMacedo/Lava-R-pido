package SENAI.ipiranga.com.lavaRapido.Model;

import java.util.Date;
import java.util.List;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name = "servico")

public class Servicos {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long idServico;
	private long idVeiculo;
	private double valor;
	private Date agendamento;
	private String descricaoServico;
	

	@Temporal(TemporalType.TIMESTAMP)
	private Date data = new java.sql.Date(System.currentTimeMillis());
	
	@ManyToOne
	@JsonIgnoreProperties("Servicos")
	private Usuario usuario;
	
	@ManyToOne
	@JsonIgnoreProperties("Servicos")
	private Veiculos veiculo;
	
	
	

}

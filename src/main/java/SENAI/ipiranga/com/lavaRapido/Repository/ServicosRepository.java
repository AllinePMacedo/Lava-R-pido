package SENAI.ipiranga.com.lavaRapido.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import SENAI.ipiranga.com.lavaRapido.Model.Servicos;

@Repository
public interface ServicosRepository extends JpaRepository<Servicos, Long> {
	public List <Servicos> findByIdServicoContainingIgnoreCase(String idServico);
	public List<Servicos> findById(long id);
	
	
}

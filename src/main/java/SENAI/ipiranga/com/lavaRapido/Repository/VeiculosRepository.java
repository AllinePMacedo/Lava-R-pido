package SENAI.ipiranga.com.lavaRapido.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import SENAI.ipiranga.com.lavaRapido.Model.Veiculos;

@Repository

public interface VeiculosRepository extends JpaRepository<Veiculos, Long> {
	public List<Veiculos> findByModeloContainingIgnoreCase (String modelo);
	public Optional<Veiculos> findById(Long id);

}

package SENAI.ipiranga.com.lavaRapido.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import SENAI.ipiranga.com.lavaRapido.Model.Usuario;

@Repository
public interface UsuarioLavaRepository extends JpaRepository <Usuario, Long> {
	public List<Usuario> findByNomeContainingIgnoreCase(String nome);
	public Optional<Usuario> findByUsuario (String Usuario);
	
	
	
	

}

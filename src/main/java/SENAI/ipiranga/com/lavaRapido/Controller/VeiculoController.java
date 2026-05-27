package SENAI.ipiranga.com.lavaRapido.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import SENAI.ipiranga.com.lavaRapido.Model.Veiculos;
import SENAI.ipiranga.com.lavaRapido.Repository.VeiculosRepository;

@RestController
@RequestMapping("/veiculos")
@CrossOrigin(origins="*", allowedHeaders="*")

public class VeiculoController { 
	@Autowired
	private VeiculosRepository repository;
	
	@GetMapping
	public ResponseEntity<List<Veiculos>> getAll(){
		return ResponseEntity.ok(repository.findAll());
	}
	@GetMapping("/{id}")
	public ResponseEntity<Veiculos> getById(@PathVariable long id){
		return repository.findById(id).map(resp->ResponseEntity.ok(resp))
				.orElse(ResponseEntity.notFound().build());
	}
	@GetMapping("/veiculos/{veiculos}")//entre parenteses sem chaves endereço, entre as chaves são os dados
	public ResponseEntity<List<Veiculos>> getByVeiculos(@PathVariable String veiculos){
		return ResponseEntity.ok(repository.findByModeloContainingIgnoreCase(veiculos));
	}
	@PostMapping
	public ResponseEntity<Veiculos> post(@RequestBody Veiculos veiculos){
		return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(veiculos));
		
	}
	@PutMapping
	public ResponseEntity<Veiculos> put(@RequestBody Veiculos veiculos){
		return ResponseEntity.status(HttpStatus.OK).body(repository.save(veiculos));		
	}
	@DeleteMapping("/{id}")
		public void delete(@PathVariable long id) {
			repository.deleteById(id);
	}
	
}

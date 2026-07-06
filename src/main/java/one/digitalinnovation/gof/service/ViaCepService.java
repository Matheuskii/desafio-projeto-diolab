package one.digitalinnovation.gof.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import one.digitalinnovation.gof.model.Endereco;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Component
@FeignClient(name = "viacep", url = "https://viacep.com.br/ws")
public interface ViaCepService {

	@Cacheable("enderecos")
	@CircuitBreaker(name = "viacep", fallbackMethod = "enderecoFallback")
	@GetMapping("/{cep}/json/")
	Endereco consultarCep(@PathVariable("cep") String cep);

	default Endereco enderecoFallback(String cep, Throwable t) {
		Endereco enderecoGenerico = new Endereco();
		enderecoGenerico.setCep(cep);
		enderecoGenerico.setLogradouro("Endereço indisponível no momento");
		return enderecoGenerico;
	}
}
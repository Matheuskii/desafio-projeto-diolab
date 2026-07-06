package one.digitalinnovation.gof.service.impl;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import one.digitalinnovation.gof.event.ClienteSalvoEvent;
import one.digitalinnovation.gof.model.Cliente;
import one.digitalinnovation.gof.model.ClienteRepository;
import one.digitalinnovation.gof.model.Endereco;
import one.digitalinnovation.gof.model.EnderecoRepository;
import one.digitalinnovation.gof.model.dto.ClienteDetalhesDTO;
import one.digitalinnovation.gof.service.ClienteService;
import one.digitalinnovation.gof.service.ViaCepService;

@Service
public class ClienteServiceImpl implements ClienteService {

	private final ClienteRepository clienteRepository;
	private final EnderecoRepository enderecoRepository;
	private final ViaCepService viaCepService;
	private final ApplicationEventPublisher eventPublisher;

	public ClienteServiceImpl(ClienteRepository repository,
							  EnderecoRepository enderecoRepository,
							  ViaCepService viaCepService,
							  ApplicationEventPublisher eventPublisher) {
		this.clienteRepository = repository;
		this.enderecoRepository = enderecoRepository;
		this.viaCepService = viaCepService;
		this.eventPublisher = eventPublisher;
	}

	@Override
	public Iterable<Cliente> buscarTodos() {
		return clienteRepository.findAll();
	}

	@Override
	public Cliente buscarPorId(Long id) {
		return clienteRepository.findById(id).orElseThrow();
	}

	@Override
	public ClienteDetalhesDTO inserir(ClienteDetalhesDTO dto) {
		Cliente cliente = new Cliente();
		cliente.setNome(dto.getNome());

		String cep = dto.getCep();
		Endereco endereco = enderecoRepository.findById(cep).orElseGet(() -> {
			Endereco novoEndereco = viaCepService.consultarCep(cep);
			enderecoRepository.save(novoEndereco);
			return novoEndereco;
		});

		cliente.setEndereco(endereco);
		clienteRepository.save(cliente);

		eventPublisher.publishEvent(new ClienteSalvoEvent(cliente.getNome()));

		return dto;
	}

	@Override
	public void atualizar(Long id, Cliente cliente) {
		if (clienteRepository.findById(id).isPresent()) {
			clienteRepository.save(cliente);
		}
	}

	@Override
	public void deletar(Long id) {
		clienteRepository.deleteById(id);
	}
}
package com.livro.livrospring;

import java.util.ArrayList;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class RepositoryTest implements ApplicationRunner {
	
	
	private static final long ID_CLIENTE_FERNANDO = 11L;
	private static final long ID_CLIENTE_ZE_PEQUENO = 22L;
	
	private static final long ID_ITEM1 = 100L;
	private static final long ID_ITEM2 = 101L;
	private static final long ID_ITEM3 = 102L;
	
	private static final long ID_PEDIDO1 = 1000L;
	private static final long ID_PEDIDO2 = 1001L;
	private static final long ID_PEDIDO3 = 1002L;

	private static final Logger logger = LoggerFactory.getLogger(RepositoryTest.class);

	private final ClienteRepository clienteRepository;
	private final ItemRepository itemRepository;

	public RepositoryTest(ClienteRepository clienteRepository, ItemRepository itemRepository) {
		this.clienteRepository = clienteRepository;
		this.itemRepository = itemRepository;
	}

	@Override
	public void run(ApplicationArguments applicationArguments) {
		logger.info(">>> Iniciando carga de dados...");

		var fernando = new Cliente(null, "Fernando Boaglio", "Sampa");
		var zepequeno = new Cliente(null, "Zé Pequeno", "Cidade de Deus");

		var dog1 = itemRepository.save(new Item(null, "Green Dog tradicional", 25d));
		var dog2 = itemRepository.save(new Item(null, "Green Dog tradicional picante", 27d));
		var dog3 = itemRepository.save(new Item(null, "Green Dog max salada", 30d));

		var listaPedidoFernando1 = new ArrayList<Item>();
		listaPedidoFernando1.add(dog1);

		var listaPedidoZePequeno1 = new ArrayList<Item>();
		listaPedidoZePequeno1.add(dog2);
		listaPedidoZePequeno1.add(dog3);

		var pedidoDoFernando = new Pedido(null, fernando, listaPedidoFernando1, dog1.getPreco());
		fernando.novoPedido(pedidoDoFernando);

		var pedidoDoZePequeno = new Pedido(null, zepequeno, listaPedidoZePequeno1, dog2.getPreco() + dog3.getPreco());
		zepequeno.novoPedido(pedidoDoZePequeno);

		logger.info(">>> Pedido 1 - Fernando : {}", pedidoDoFernando);
		logger.info(">>> Pedido 2 - Ze Pequeno: {}", pedidoDoZePequeno);

		clienteRepository.saveAndFlush(zepequeno);
		logger.info(">>> Gravado cliente 2: {}", zepequeno);

		var listaPedidoFernando2 = new ArrayList<Item>();
		listaPedidoFernando2.add(dog2);

		var pedido2DoFernando = new Pedido(null, fernando, listaPedidoFernando2, dog2.getPreco());
		fernando.novoPedido(pedido2DoFernando);

		logger.info(">>> Pedido 2 - Fernando : {}", pedido2DoFernando);

		clienteRepository.saveAndFlush(fernando);
		logger.info(">>> Gravado cliente 1: {}", fernando);
	}
}
package com.arlan.eitau.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.arlan.eitau.dto.ClienteDTO;
import com.arlan.eitau.entities.Cliente;
import com.arlan.eitau.repository.ClienteRepository;
import com.arlan.eitau.service.ClienteService;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

	@Autowired
	private ClienteRepository clienteRepository;

	@Autowired
	private ClienteService clienteService;

	@GetMapping({ "", "/" })
	public String getAll(Model model) {

		List<Cliente> clientes = this.clienteRepository.findAll();

		model.addAttribute("clientes", clientes);

		return "clientes/lista";
	}

	@GetMapping("/cadastro")
	public String novoForm(Model model) {
		model.addAttribute("cliente", new ClienteDTO());
		return "clientes/cadastro";
	}

	@PostMapping("/salvar")
	public String salvar(@ModelAttribute ClienteDTO cliente) throws Exception {
		try {

			clienteService.salvar(cliente);

		} catch (IllegalArgumentException e) {
			throw e;
		} catch (Exception e) {
			throw new Exception("Ocorreu um erro desconhecido ao salvar o cliente. Tente novamente.");
		}

		return "redirect:/clientes";
	}

    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Long id, Model model) throws Exception {

        ClienteDTO cliente = clienteService.getClienteDto(id);
        
        model.addAttribute("cliente", cliente);

        return "clientes/cadastro";
    }

	@GetMapping("/desativar-conta/{id}")
	public String editarConta(@PathVariable Long clienteId) {

		//clienteService.inativar(id);
		return "redirect:/clientes";
	}

}

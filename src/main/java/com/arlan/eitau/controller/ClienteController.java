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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.arlan.eitau.dto.ClienteDTO;
import com.arlan.eitau.entities.Cliente;
import com.arlan.eitau.service.ClienteService;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

	@Autowired
	private ClienteService clienteService;

	@GetMapping({ "", "/" })
	public String getAll(Model model) {

		List<Cliente> clientes = this.clienteService.pesquisar();
		model.addAttribute("clientes", clientes);

		return "clientes/lista";
	}

	@GetMapping("/cadastro")
	public String cadastro(Model model) {

		if (!model.containsAttribute("cliente"))
			model.addAttribute("cliente", new ClienteDTO());

		return "clientes/cadastro";
	}

	@PostMapping("/salvar")
	public String salvar(@ModelAttribute ClienteDTO cliente, RedirectAttributes redirect) {

		try {

			clienteService.salvar(cliente);
			redirect.addFlashAttribute("sucesso", "Cadastro realizado com sucesso!");
			return "redirect:/clientes";

		} catch (IllegalArgumentException e) {

			redirect.addFlashAttribute("erro", e.getMessage());

		} catch (Exception e) {

			redirect.addFlashAttribute("erro", "Ocorreu um erro inesperado, tente novamente.");
			e.printStackTrace();

		}

		redirect.addFlashAttribute("cliente", cliente);
		return "redirect:/clientes/cadastro";
	}

	@GetMapping("/editar/{id}")
	public String editarForm(@PathVariable Long id, Model model) throws Exception {

		ClienteDTO cliente = clienteService.getClienteDto(id);
		model.addAttribute("cliente", cliente);

		return "clientes/cadastro";
	}

	@GetMapping("/desativar-conta/{id}")
	public String editarConta(@PathVariable Long clienteId) {

		// clienteService.inativar(id);
		return "redirect:/clientes";
	}

}

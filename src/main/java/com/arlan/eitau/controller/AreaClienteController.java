package com.arlan.eitau.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.arlan.eitau.dto.ClienteDTO;
import com.arlan.eitau.service.ClienteService;

@Controller
@RequestMapping("/area-cliente")
public class AreaClienteController {

	@Autowired
	private ClienteService clienteService;

	@GetMapping({ "", "/" })
	public String index(Model model) {

		ClienteDTO cliente = this.clienteService.getClienteLogado();
		model.addAttribute("cliente", cliente);

		return "area-cliente/inicio";
	}

	@GetMapping("/saque")
	public String saque() {
		return "area-cliente/saque";
	}

	@GetMapping("/deposito")
	public String deposito() {
		return "area-cliente/deposito";
	}

	@GetMapping("/transferencia")
	public String transferencia() {
		return "area-cliente/transferencia";
	}

}

package com.arlan.eitau.controller;

import java.math.BigDecimal;

import javax.persistence.OptimisticLockException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.arlan.eitau.dto.ClienteDTO;
import com.arlan.eitau.model.TipoBuscaConta;
import com.arlan.eitau.service.ClienteService;
import com.arlan.eitau.service.ContaService;

@Controller
@RequestMapping("/area-cliente")
public class AreaClienteController {

	@Autowired
	private ClienteService clienteService;

	@Autowired
	private ContaService contaService;

	@GetMapping({ "", "/" })
	public String index(Model model) {

		ClienteDTO cliente = this.clienteService.getClienteLogadoDto();
		model.addAttribute("cliente", cliente);

		return "area-cliente/inicio";
	}

	@GetMapping("/saque")
	public String saque() {
		return "area-cliente/saque";
	}

	@PostMapping("/saque")
	public String realizarSaque(@RequestParam("valor") BigDecimal valor, RedirectAttributes redirect) {
		try {

			contaService.realizarSaque(valor);

			redirect.addFlashAttribute("sucesso", "Saque realizado com sucesso!");
			return "redirect:/area-cliente";

		} catch (OptimisticLockException | ObjectOptimisticLockingFailureException e) {

			redirect.addFlashAttribute("erro", "Já existe um saque em andamento, tente novamente.");

		} catch (IllegalArgumentException e) {

			redirect.addFlashAttribute("erro", e.getMessage());

		} catch (Exception e) {

			redirect.addFlashAttribute("erro", "Ocorreu um erro inesperado, tente novamente.");
			e.printStackTrace();
		}

		return "redirect:/area-cliente/saque";
	}

	@GetMapping("/deposito")
	public String deposito() {
		return "area-cliente/deposito";
	}

	@PostMapping("/deposito")
	public String realizarDeposito(@RequestParam("valor") BigDecimal valor) {

		try {
			this.contaService.realizarDeposito(valor);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return "redirect:/area-cliente";
	}

	@GetMapping("/transferencia")
	public String transferencia() {
		return "area-cliente/transferencia";
	}
	
	@PostMapping("/transferencia")
	public String transferir(@RequestParam BigDecimal valor, @RequestParam String destino,
			@RequestParam TipoBuscaConta tipoBusca, RedirectAttributes redirect) {

		try {

			contaService.realizarTransferencia(valor, destino, tipoBusca);
			redirect.addFlashAttribute("sucesso", "Transferência realizada com sucesso!");
			return "redirect:/area-cliente/transferencia";
		} catch (IllegalArgumentException e) {
			redirect.addFlashAttribute("erro", e.getMessage());
		} catch (Exception e) {
			redirect.addFlashAttribute("erro", "Algo deu errado durante a transferência.");
		}

		return "redirect:/area-cliente/transferencia";
	}

}

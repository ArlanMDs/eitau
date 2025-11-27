package com.arlan.eitau.core.config;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.arlan.eitau.entities.Usuario;
import com.arlan.eitau.model.Role;

@Component
public class CustomAuthSuccessHandler implements AuthenticationSuccessHandler {

	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
			Authentication authentication) throws IOException, ServletException {

		Usuario user = (Usuario) authentication.getPrincipal();

		if (user.getRole() == Role.ADMIN) {
			response.sendRedirect("/clientes");
		} else {
			response.sendRedirect("/area-cliente");
		}
	}
}

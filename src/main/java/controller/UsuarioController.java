package controller;

import java.util.List;
import exception.UsuarioException;
import model.Usuario;
import repository.UsuarioRepository;

public class UsuarioController {
	private static Usuario usuarioLogado;
	private UsuarioRepository usuarioRepository;

	public static Usuario getUsuarioLogado() {
		return usuarioLogado;
	}

	public UsuarioController() {
		this.usuarioRepository = new UsuarioRepository();
	}

	public void cadastrarUsuario(Usuario usuario) {

		validarUsuario(usuario);
		usuario.setSenha(Criptografia.gerarHash(usuario.getSenha()));
		usuarioRepository.cadastrarUsuario(usuario);
	}

	public Usuario buscarPorId(int id) {

		if (id <= 0) {
			throw new UsuarioException("ID do usuário inválido.");
		}
		return usuarioRepository.buscarPorId(id);
	}

	public List<Usuario> listarTodos() {

		return usuarioRepository.listarTodos();
	}

	public void atualizarUsuario(Usuario usuario) {

		if (usuario == null || usuario.getIdUsuario() <= 0) {
			throw new UsuarioException("Usuário inválido para atualização.");
		}
		validarUsuario(usuario);
		if (!usuario.getSenha().startsWith("$2a$")) {
			usuario.setSenha(Criptografia.gerarHash(usuario.getSenha()));
		}
		usuarioRepository.atualizarUsuario(usuario);
	}

	public void excluirUsuario(int id) {

		if (id <= 0) {
			throw new UsuarioException("ID do usuário inválido.");
		}
		usuarioRepository.excluirUsuario(id);
	}

	public Usuario login(String login, String senha) {
		if (login == null || login.trim().isEmpty()) {
			throw new UsuarioException("Informe o login.");
		}
		if (senha == null || senha.trim().isEmpty()) {
			throw new UsuarioException("Informe a senha.");
		}
		Usuario usuario = usuarioRepository.buscarPorLogin(login);
		if (usuario == null) {
			throw new UsuarioException("Usuário não encontrado.");
		}
		if (!Criptografia.verificarSenha(senha, usuario.getSenha())) {
			throw new UsuarioException("Senha incorreta.");
		}
		if (!usuario.getStatus().equalsIgnoreCase("Ativo")) {
			throw new UsuarioException("Usuário inativo. Entre em contato com o administrador.");
		}

		usuarioLogado = usuario;
		return usuario;
	}

	private void validarUsuario(Usuario usuario) {
		if (usuario == null) {
			throw new UsuarioException("Usuário não informado.");
		}
		if (usuario.getNome() == null || usuario.getNome().trim().isEmpty()) {
			throw new UsuarioException("Informe o nome do usuário.");
		}
		if (usuario.getLogin() == null || usuario.getLogin().trim().isEmpty()) {
			throw new UsuarioException("Informe o login do usuário.");
		}
		if (usuario.getSenha() == null || usuario.getSenha().trim().isEmpty()) {
			throw new UsuarioException("Informe a senha do usuário.");
		}
		if (usuario.getSenha().length() < 8) {
			throw new UsuarioException("A senha deve possuir no mínimo 8 caracteres.");
		}
		if (usuario.getRole() == null
				|| !(usuario.getRole().equalsIgnoreCase("admin") || usuario.getRole().equalsIgnoreCase("servidor geral")
						|| usuario.getRole().equalsIgnoreCase("motorista")
						|| usuario.getRole().equalsIgnoreCase("recepcionista"))) {
			throw new UsuarioException("Role inválida. Escolha: Admin, Servidor geral, Motorista ou Recepcionista.");
		}
		if (usuario.getStatus() == null || usuario.getStatus().trim().isEmpty()) {
			throw new UsuarioException("Informe o status do usuário.");
		}
	}
}

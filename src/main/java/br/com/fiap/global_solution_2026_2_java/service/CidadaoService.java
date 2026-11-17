package br.com.fiap.global_solution_2026_2_java.service;

import br.com.fiap.global_solution_2026_2_java.model.Cidadao;
import br.com.fiap.global_solution_2026_2_java.model.CidadaoRepositorio;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.NoSuchElementException;

public class CidadaoService {

    private final CidadaoRepositorio repositorio;
    private final BairroService bairroService;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public CidadaoService(CidadaoRepositorio repositorio,  BairroService bairroService) {
        this.repositorio = repositorio;
        this.bairroService = bairroService;
    }

    public void cadastroCidadao(Cidadao c) {
        if(c.getNomeCidadao() == null || c.getNomeCidadao().isBlank()){
            throw new IllegalArgumentException("Nome obrigatório!");
        }
        else if(c.getEmailCidadao() == null || !c.getEmailCidadao().contains("@")){
            throw new IllegalArgumentException("Preencha um email válido!");
        }
        else if(c.getSenha() == null || c.getSenha().length() < 6){
            throw new IllegalArgumentException("A senha preecisa de no mínimo 6 caracteres!");
        }

        String emailFormatado = c.getEmailCidadao().trim().toLowerCase();

        if(repositorio.buscarPorEmail(emailFormatado) != null){
            throw new IllegalStateException("E-mail já cadastrado.");
        }

        if (c.getBairro() != null) {
            c.setBairro(bairroService.buscar(c.getBairro().getIdBairro()));
        }

        c.setEmailCidadao(emailFormatado);
        c.setSenha(encoder.encode(c.getSenha()));
        repositorio.cadastrar(c);
    }

    public Cidadao loginAutenticacao(String email, String senha){
        if(email == null || email.isBlank() || senha == null || senha.isEmpty()){
            throw new IllegalArgumentException("Preencha os campos vazios.");
        }

        Cidadao cidadao = repositorio.buscarPorEmail(email.trim().toLowerCase());
        if(cidadao == null || !encoder.matches(senha, cidadao.getSenha())){
            throw new SecurityException("Email ou senha incorretos.");
        }
        return cidadao;
    }

    public Cidadao buscarPorId(int id) {
        Cidadao cidadao = repositorio.buscarPorId(id);
        if (cidadao == null) {
            throw new NoSuchElementException("Cidadao nao encontrado: " + id);
        }
        cidadao.setSenha(null);
        return cidadao;
    }
}

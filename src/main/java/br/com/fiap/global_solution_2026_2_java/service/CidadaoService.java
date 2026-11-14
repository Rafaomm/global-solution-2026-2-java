package br.com.fiap.global_solution_2026_2_java.service;

import br.com.fiap.global_solution_2026_2_java.model.Cidadao;
import br.com.fiap.global_solution_2026_2_java.model.CidadaoRepositorio;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.server.ResponseStatusException;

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
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nome obrigatório!");
        }
        else if(c.getEmailCidadao() == null || !c.getEmailCidadao().contains("@")){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Preencha um email válido!");
        }
        else if(c.getSenha() == null || c.getSenha().length() < 6){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A senha preecisa de no mínimo 6 caracteres!");
        }

        String emailFormatado = c.getEmailCidadao().trim().toLowerCase();

        if(repositorio.buscarPorEmail(emailFormatado) != null){
            throw new ResponseStatusException(HttpStatus.CONFLICT,"E-mail já cadastrado.");
        }
    }

    public Cidadao loginAutenticacao(String email, String senha){
        if(email == null || email.isBlank() || senha == null || senha.isEmpty()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Preencha os campos vazios.");
        }

        Cidadao cidadao = repositorio.buscarPorEmail(email.trim().toLowerCase());
        if(cidadao == null || !encoder.matches(senha, cidadao.getSenha())){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Email ou senha incorretos.");
        }
        return cidadao;
    }

    public Cidadao buscarPorId(int id) {
        Cidadao cidadao = repositorio.buscarPorId(id);
        if (cidadao == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cidadao nao encontrado: " + id);
        }
        cidadao.setSenha(null);
        return cidadao;
    }
}

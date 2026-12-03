package one.digitalinnovation.gof.service.impl;

import feign.FeignException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import one.digitalinnovation.gof.model.Endereco;
import one.digitalinnovation.gof.model.EnderecoRepository;
import one.digitalinnovation.gof.model.Fornecedor;
import one.digitalinnovation.gof.model.FornecedorRepository;
import one.digitalinnovation.gof.service.FornecedorService;
import one.digitalinnovation.gof.service.ViaCepService;

/**
 * Facade: quem chama so ve metodos simples (inserir, atualizar...).
 * Por baixo, esta classe coordena dois subsistemas: o banco (repositorios JPA)
 * e a API externa ViaCEP.
 *
 * Singleton: o Spring cria uma unica instancia desta classe (@Service) e das
 * dependencias abaixo, e as injeta com @Autowired.
 */
@Service
public class FornecedorServiceImpl implements FornecedorService {

    @Autowired
    private FornecedorRepository fornecedorRepository;

    @Autowired
    private EnderecoRepository enderecoRepository;

    @Autowired
    private ViaCepService viaCepService;

    @Override
    public Iterable<Fornecedor> buscarTodos() {
        return fornecedorRepository.findAll();
    }

    @Override
    public Fornecedor buscarPorId(Long id) {
        return fornecedorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Fornecedor nao encontrado"));
    }

    @Override
    public Fornecedor inserir(Fornecedor fornecedor) {
        fornecedor.setId(null);
        return salvarComEndereco(fornecedor);
    }

    @Override
    public Fornecedor atualizar(Long id, Fornecedor fornecedor) {
        buscarPorId(id); // lanca 404 se nao existir
        fornecedor.setId(id);
        return salvarComEndereco(fornecedor);
    }

    @Override
    public void deletar(Long id) {
        buscarPorId(id);
        fornecedorRepository.deleteById(id);
    }

    /**
     * O coracao da Facade: busca o endereco no banco; se nao tiver, consulta o ViaCEP
     * e salva. Depois grava o fornecedor ja com o endereco completo.
     */
    private Fornecedor salvarComEndereco(Fornecedor fornecedor) {
        if (fornecedor.getEndereco() == null || fornecedor.getEndereco().getCep() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe o CEP do endereco");
        }
        String cep = fornecedor.getEndereco().getCep().replaceAll("\\D", "");

        Endereco endereco = enderecoRepository.findById(cep).orElseGet(() -> {
            Endereco novo;
            try {
                novo = viaCepService.consultarCep(cep);
            } catch (FeignException e) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "CEP invalido: " + cep);
            }
            if (novo == null || novo.getCep() == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "CEP nao encontrado: " + cep);
            }
            novo.setCep(cep);
            return enderecoRepository.save(novo);
        });

        fornecedor.setEndereco(endereco);
        return fornecedorRepository.save(fornecedor);
    }
}

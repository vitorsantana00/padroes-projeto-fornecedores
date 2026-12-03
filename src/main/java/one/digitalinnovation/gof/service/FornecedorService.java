package one.digitalinnovation.gof.service;

import one.digitalinnovation.gof.model.Fornecedor;

/**
 * Strategy: define o "contrato" do servico. O controller conhece so esta interface;
 * a implementacao pode ser trocada sem mexer em quem a usa.
 */
public interface FornecedorService {

    Iterable<Fornecedor> buscarTodos();

    Fornecedor buscarPorId(Long id);

    Fornecedor inserir(Fornecedor fornecedor);

    Fornecedor atualizar(Long id, Fornecedor fornecedor);

    void deletar(Long id);
}

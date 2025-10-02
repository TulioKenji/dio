package com.desafiogof.desafio_dio_gof.service;

import com.desafiogof.desafio_dio_gof.model.Endereco;

import java.util.Optional;

public interface EnderecoService {
    Iterable<Endereco> buscarTodos();

    Optional<Endereco> buscarPorCep(String cep);

    void inserir(Endereco endereco);

    void atualizar(String cep, Endereco endereco);

    void deletar(String endereco);
}

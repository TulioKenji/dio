package com.desafiogof.desafio_dio_gof.service;

import com.desafiogof.desafio_dio_gof.model.Endereco;
import com.desafiogof.desafio_dio_gof.model.EnderecoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
class EnderecoImpl implements EnderecoService{

    @Autowired
    EnderecoRepository enderecoRepository;


    @Override
    public Iterable<Endereco> buscarTodos() {
        return enderecoRepository.findAll();
    }

    @Override
    public Optional<Endereco> buscarPorCep(String cep) {
        return enderecoRepository.findById(cep);
    }

    @Override
    public void inserir(Endereco endereco) {
        enderecoRepository.save(endereco);
    }

    @Override
    public void atualizar(String cep, Endereco endereco) {
        Optional<Endereco> findEndereco = enderecoRepository.findById(cep);
        if(findEndereco.isPresent()){
            enderecoRepository.save(endereco);
        }
    }

    @Override
    public void deletar(String cep) {
        enderecoRepository.deleteById(cep);
    }
}

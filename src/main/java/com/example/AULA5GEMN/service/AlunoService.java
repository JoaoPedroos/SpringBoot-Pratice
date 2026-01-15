package com.example.AULA5GEMN.service;

import com.example.AULA5GEMN.model.Aluno;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AlunoService {

    public AlunoService(){
    }
    private List<Aluno> lista = new ArrayList<>();

    public List<Aluno> listarTodos(){
        return this.lista;
    }

    public Boolean cadastrar(Aluno aluno){
        if(aluno.getNome() == null || aluno.getNome().trim().isEmpty()){
            return false;
        }
        else{
            this.lista.add(aluno);
            return true;
        }
    }


}

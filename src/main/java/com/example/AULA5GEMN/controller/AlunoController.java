package com.example.AULA5GEMN.controller;

import com.example.AULA5GEMN.model.Aluno;
import com.example.AULA5GEMN.service.AlunoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AlunoController {

    public AlunoService alunoService = new AlunoService();

    @GetMapping("/status")
    public String verificarStatus(){
        return ("API de Gestão de Alunos rodando com sucesso!");
    }

    @GetMapping("/listar-alunos")
    public List<Aluno> listarTodos(){
        return alunoService.listarTodos();
    }

    @PostMapping("/cadastrar-aluno")
    public String cadastrar(@RequestBody Aluno aluno){
        boolean sucesso = alunoService.cadastrar(aluno);
        if(sucesso) {
            return "Aluno: " + aluno.getNome() + " Cadastrado!";
        }
        else{
            return "Erro";
        }
    }

}

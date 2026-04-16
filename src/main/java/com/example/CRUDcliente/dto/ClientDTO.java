package com.example.CRUDcliente.dto;

import java.time.LocalDate;

import com.example.CRUDcliente.entities.Client;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public class ClientDTO {
    
    private Long id;

    @NotBlank(message="Campo requerido")
    @Size(min=3, max=80, message="Nome precisa ter entre 3 e 80 caracteres")
    private String name;

    @NotBlank
    @Size(min=11, max=11, message="CPF precisa estar completo")
    private String cpf;

    @Positive(message="O income deve ser positivo")
    private Double income;

    @PastOrPresent(message="A data de nascimento não pode ser no futuro")
    private LocalDate birthDate;

    @PositiveOrZero(message="O número de crianças não pode ser negativo")
    private Integer children;

    public ClientDTO() {}


    public ClientDTO(Long id, String name, String cpf, Double income, LocalDate birthDate, Integer children) {
        this.id = id;
        this.name = name;
        this.cpf = cpf;
        this.income = income;
        this.birthDate = birthDate;
        this.children = children;
    }

    public ClientDTO(Client entity) {
        id = entity.getId();
        name = entity.getName();
        cpf = entity.getCpf();
        income = entity.getIncome();
        birthDate = entity.getBirthDate();
        children = entity.getChildren();
    }


    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getCpf() {
        return this.cpf;
    }

    public Double getIncome() {
        return this.income;
    }

    public LocalDate getBirthDate() {
        return this.birthDate;
    }

    public Integer getChildren() {
        return this.children;
    }

}

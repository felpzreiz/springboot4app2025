package br.gov.sp.fatec.springboot4app2025.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "ant_anotacao")
public class Anotacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ant_id")
    private Long id;

    @Column(name = "ant_texto")
    private String texto;

    @Column(name = "ant_data_hora")
    private LocalDate dataHora;

    @Column(name = "ant_usr_id")
    private Long usuarioId;

    public Anotacao(){}

    public Anotacao(String texto, LocalDate dataHora){
        this();
        this.texto = texto;
        this.dataHora = dataHora;
    }
}
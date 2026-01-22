package com.github.v1ct0rsb.aegis.Cliente.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import com.github.v1ct0rsb.aegis.Incidente.entity.IncidenteModel;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tb_cliente")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class ClienteModel {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false, name = "telefone")
    private String telefone;
    @Column(nullable = false, name = "cpf", unique = true)
    private String cpf;
    @Column(nullable = false, name = "nome")
    private String nome;
    @Column(nullable = false, name = "data_nascimento")
    private LocalDate dataNascimento;
    @Column(nullable = false, name = "ativo")
    private Boolean ativo = true;
    @Column(nullable = false, name = "senha")
    private String senha;
    @CreatedDate
    @Column(nullable = false, updatable = false, name = "data_criacao")
    private LocalDateTime criadoEm;
    @LastModifiedDate
    @Column(nullable = false, name = "data_atualizacao")
    private LocalDateTime atualizadoEm;

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL)
    private List<IncidenteModel> incidentes = new ArrayList<>();
}

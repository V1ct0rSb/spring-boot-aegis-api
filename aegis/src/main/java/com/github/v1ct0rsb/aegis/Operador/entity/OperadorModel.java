package com.github.v1ct0rsb.aegis.Operador.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import com.github.v1ct0rsb.aegis.Incidente.entity.IncidenteModel;
import com.github.v1ct0rsb.aegis.Operador.entity.enums.TipoOperadorEnum;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tb_operador")
@NoArgsConstructor
@AllArgsConstructor
@Data
@EntityListeners(AuditingEntityListener.class)
public class OperadorModel {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "tipo_operador")
    private TipoOperadorEnum tipoOperador;
    @Column(nullable = false, name = "email", unique = true)
    private String email;
    @Column(nullable = false, name = "nome")
    private String nome;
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

    @OneToMany(mappedBy = "operadorResponsavel")
    private List<IncidenteModel> incidentesAtendidos = new ArrayList<>();

}

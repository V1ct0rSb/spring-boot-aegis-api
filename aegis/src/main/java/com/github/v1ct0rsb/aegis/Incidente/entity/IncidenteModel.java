package com.github.v1ct0rsb.aegis.Incidente.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import com.github.v1ct0rsb.aegis.Cliente.entity.ClienteModel;
import com.github.v1ct0rsb.aegis.Incidente.entity.enums.CategoriaEnum;
import com.github.v1ct0rsb.aegis.Operador.entity.OperadorModel;
import com.github.v1ct0rsb.aegis.Operador.entity.enums.StatusEnum;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tb_incidente")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class IncidenteModel {
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusEnum status = StatusEnum.RECEBIDO;
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CategoriaEnum categoria;
    @Column(nullable = false)
    private String descricao;
    @Column(nullable = false, length = 8)
    private String cep;
    @Column(nullable = false)
    private String endereco;
    @CreatedDate
    @Column(nullable = false, updatable = false, name = "criado_em")
    private LocalDateTime criadoEm;
    @LastModifiedDate
    @Column(nullable = false, name = "atualizado_em")
    private LocalDateTime atualizadoEm;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private ClienteModel cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "operador_id")
    private OperadorModel operadorResponsavel;


}

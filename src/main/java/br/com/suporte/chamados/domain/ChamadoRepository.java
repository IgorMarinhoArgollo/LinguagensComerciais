package br.com.suporte.chamados.domain;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChamadoRepository extends JpaRepository<Chamado, Long> {

    List<Chamado> findAllByOrderByIdAsc();

    List<Chamado> findBySetorIgnoreCaseOrderByIdAsc(String setor);

    List<Chamado> findByPrioridadeOrderByIdAsc(Prioridade prioridade);

    List<Chamado> findByTituloContainingIgnoreCaseOrderByIdAsc(String texto);

    List<Chamado> findByPrioridadeAndStatusNotOrderByIdAsc(Prioridade prioridade, Status status);

    long countByStatus(Status status);
}

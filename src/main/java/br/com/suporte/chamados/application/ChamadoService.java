package br.com.suporte.chamados.application;

import br.com.suporte.chamados.domain.Chamado;
import br.com.suporte.chamados.domain.ChamadoRepository;
import br.com.suporte.chamados.domain.Prioridade;
import br.com.suporte.chamados.domain.Status;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
@Transactional(readOnly = true)
public class ChamadoService {

    private final ChamadoRepository repository;

    public ChamadoService(ChamadoRepository repository) {
        this.repository = repository;
    }

    public List<Chamado> listarTodos() {
        return repository.findAllByOrderByIdAsc();
    }

    public Chamado buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ChamadoNaoEncontradoException(id));
    }

    public List<Chamado> filtrarPorSetor(String nome) {
        String setor = obrigatorio(nome, "Informe o nome do setor.");
        return repository.findBySetorIgnoreCaseOrderByIdAsc(setor);
    }

    public List<Chamado> filtrarPorPrioridade(String nivel) {
        return repository.findByPrioridadeOrderByIdAsc(converterPrioridade(nivel));
    }

    public List<Chamado> buscarPorTitulo(String texto) {
        String termo = obrigatorio(texto, "Informe o texto da busca.");
        return repository.findByTituloContainingIgnoreCaseOrderByIdAsc(termo);
    }

    public List<Chamado> listarCriticos() {
        return repository.findByPrioridadeAndStatusNotOrderByIdAsc(Prioridade.ALTA, Status.RESOLVIDO);
    }

    public ResumoChamados resumo() {
        return new ResumoChamados(
                repository.countByStatus(Status.ABERTO),
                repository.countByStatus(Status.EM_ANDAMENTO),
                repository.countByStatus(Status.RESOLVIDO),
                repository.count());
    }

    @Transactional
    public Chamado abrir(String titulo, String solicitante, String setor, String prioridade) {
        Chamado chamado = new Chamado(
                obrigatorio(titulo, "Título é obrigatório."),
                obrigatorio(solicitante, "Solicitante é obrigatório."),
                obrigatorio(setor, "Setor é obrigatório."),
                converterPrioridade(prioridade),
                Status.ABERTO);
        return repository.save(chamado);
    }

    @Transactional
    public Chamado atualizar(Long id, String titulo, String solicitante, String setor,
                             String prioridade, String status) {
        Chamado chamado = buscarPorId(id);
        chamado.atualizar(
                obrigatorio(titulo, "Título é obrigatório."),
                obrigatorio(solicitante, "Solicitante é obrigatório."),
                obrigatorio(setor, "Setor é obrigatório."),
                converterPrioridade(prioridade),
                status == null ? chamado.getStatus() : converterStatus(status));
        return repository.save(chamado);
    }

    @Transactional
    public void excluir(Long id) {
        if (!repository.existsById(id)) {
            throw new ChamadoNaoEncontradoException(id);
        }
        repository.deleteById(id);
    }

    private Prioridade converterPrioridade(String nivel) {
        String valor = obrigatorio(nivel, "Prioridade é obrigatória. Use BAIXA, MEDIA ou ALTA.");
        try {
            return Prioridade.valueOf(valor.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            throw new RegraDeNegocioException(
                    "Prioridade inválida: '" + nivel + "'. Use BAIXA, MEDIA ou ALTA.");
        }
    }

    private Status converterStatus(String valor) {
        String texto = obrigatorio(valor, "Status inválido. Use ABERTO, EM_ANDAMENTO ou RESOLVIDO.");
        try {
            return Status.valueOf(texto.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            throw new RegraDeNegocioException(
                    "Status inválido: '" + valor + "'. Use ABERTO, EM_ANDAMENTO ou RESOLVIDO.");
        }
    }

    private String obrigatorio(String valor, String mensagem) {
        if (valor == null || valor.isBlank()) {
            throw new RegraDeNegocioException(mensagem);
        }
        return valor.trim();
    }
}

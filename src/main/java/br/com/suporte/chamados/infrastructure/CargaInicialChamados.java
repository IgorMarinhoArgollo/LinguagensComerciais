package br.com.suporte.chamados.infrastructure;

import br.com.suporte.chamados.domain.Chamado;
import br.com.suporte.chamados.domain.ChamadoRepository;
import br.com.suporte.chamados.domain.Prioridade;
import br.com.suporte.chamados.domain.Status;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CargaInicialChamados implements CommandLineRunner {

    private final ChamadoRepository repository;

    public CargaInicialChamados(ChamadoRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        repository.saveAll(List.of(
                new Chamado("Impressora não imprime", "Ana Souza", "Financeiro", Prioridade.ALTA, Status.ABERTO),
                new Chamado("Computador lento ao iniciar", "Bruno Lima", "RH", Prioridade.MEDIA, Status.EM_ANDAMENTO),
                new Chamado("Sem acesso à rede Wi-Fi", "Carla Mendes", "Comercial", Prioridade.ALTA, Status.EM_ANDAMENTO),
                new Chamado("Reset de senha do e-mail", "Diego Rocha", "Financeiro", Prioridade.BAIXA, Status.RESOLVIDO),
                new Chamado("Impressora com papel atolado", "Elisa Martins", "Jurídico", Prioridade.MEDIA, Status.RESOLVIDO),
                new Chamado("Conta bloqueada no sistema ERP", "Fábio Costa", "Logística", Prioridade.ALTA, Status.RESOLVIDO),
                new Chamado("Monitor piscando", "Gabriela Alves", "Marketing", Prioridade.BAIXA, Status.ABERTO),
                new Chamado("Servidor de arquivos inacessível", "Henrique Dias", "TI", Prioridade.ALTA, Status.ABERTO),
                new Chamado("Instalação de software contábil", "Isabela Nunes", "Financeiro", Prioridade.MEDIA, Status.ABERTO),
                new Chamado("Cabo de rede danificado", "João Pereira", "Logística", Prioridade.BAIXA, Status.EM_ANDAMENTO),
                new Chamado("Criação de conta para novo colaborador", "Karina Ribeiro", "RH", Prioridade.MEDIA, Status.ABERTO),
                new Chamado("VPN não conecta em home office", "Lucas Ferreira", "Comercial", Prioridade.ALTA, Status.ABERTO)));
    }
}

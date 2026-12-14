package br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.impl;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos.TempoMedioExecucaoDTO;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.CalcularTempoMedioExecucaoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.OrdemServico;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.repository.OrdemServicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CalcularTempoMedioExecucaoUseCaseImpl implements CalcularTempoMedioExecucaoUseCase {

    private final OrdemServicoRepository repository;

    public CalcularTempoMedioExecucaoUseCaseImpl(OrdemServicoRepository repository) {
        this.repository = repository;
    }

    @Override
    public TempoMedioExecucaoDTO execute() {
        List<OrdemServico> ordensComTempo = repository.buscarOrdensComTempoExecucao();

        if (ordensComTempo.isEmpty()) {
            return new TempoMedioExecucaoDTO(
                    0L,
                    0L,
                    "Sem dados suficientes para cálculo",
                    0
            );
        }

        long somaMinutos = ordensComTempo.stream()
                .map(OrdemServico::getTempoExecucaoMinutos)
                .filter(tempo -> tempo != null)
                .mapToLong(Long::longValue)
                .sum();

        long quantidadeOrdens = ordensComTempo.stream()
                .filter(os -> os.getTempoExecucaoMinutos() != null)
                .count();

        if (quantidadeOrdens == 0) {
            return new TempoMedioExecucaoDTO(
                    0L,
                    0L,
                    "Sem dados suficientes para cálculo",
                    0
            );
        }

        long tempoMedioMinutos = somaMinutos / quantidadeOrdens;
        long tempoMedioHoras = tempoMedioMinutos / 60;
        long minutosRestantes = tempoMedioMinutos % 60;

        String tempoFormatado = formatarTempo(tempoMedioHoras, minutosRestantes);

        return new TempoMedioExecucaoDTO(
                tempoMedioMinutos,
                tempoMedioHoras,
                tempoFormatado,
                (int) quantidadeOrdens
        );
    }

    private String formatarTempo(long horas, long minutos) {
        if (horas == 0) {
            return minutos + " minuto(s)";
        } else if (minutos == 0) {
            return horas + " hora(s)";
        } else {
            return horas + " hora(s) e " + minutos + " minuto(s)";
        }
    }
}

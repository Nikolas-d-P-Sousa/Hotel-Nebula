package com.example.hotelNebula.controller

import com.example.hotelNebula.modelos.*
import com.example.hotelNebula.repositorio.*
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

// ==================== HÓSPEDES ====================
@RestController
@RequestMapping("/hospedes")
class HospedeController(
    private val hospedeRepo: HospedeRepository,
    private val reservaRepo: ReservaRepository,
    private val hospedagemRepo: HospedagemRepository,
    private val avaliacaoRepo: AvaliacaoRepository
) {
    @GetMapping
    fun listarTodos(): List<Hospede> = hospedeRepo.findAll()

    @GetMapping("/{id}")
    fun buscarPorId(@PathVariable id: String): ResponseEntity<Hospede> =
        hospedeRepo.findById(id).map { ResponseEntity.ok(it) }
            .orElse(ResponseEntity.notFound().build())

    @GetMapping("/email/{email}")
    fun buscarPorEmail(@PathVariable email: String): ResponseEntity<Hospede> =
        hospedeRepo.findByEmail(email)?.let { ResponseEntity.ok(it) }
            ?: ResponseEntity.notFound().build()

    @GetMapping("/historico/{id}")
    fun historicoHospede(@PathVariable id: String): ResponseEntity<Any> {
        val hospede = hospedeRepo.findById(id).orElse(null)
            ?: return ResponseEntity.notFound().build()

        val historico = mapOf(
            "hospede" to hospede,
            "reservas" to reservaRepo.findByHospedeId(id),
            "hospedagens" to hospedagemRepo.findByHospedeId(id),
            "avaliacoes" to avaliacaoRepo.findByHospedeId(id)
        )
        return ResponseEntity.ok(historico)
    }

    @PostMapping
    fun criar(@RequestBody hospede: Hospede): ResponseEntity<Hospede> =
        ResponseEntity.status(HttpStatus.CREATED).body(hospedeRepo.save(hospede))

    @PutMapping("/{id}")
    fun atualizar(@PathVariable id: String, @RequestBody dados: Hospede): ResponseEntity<Hospede> {
        val existente = hospedeRepo.findById(id).orElse(null)
            ?: return ResponseEntity.notFound().build()
        val atualizado = dados.copy(id = existente.id)
        return ResponseEntity.ok(hospedeRepo.save(atualizado))
    }

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: String): ResponseEntity<Void> {
        if (!hospedeRepo.existsById(id)) return ResponseEntity.notFound().build()
        hospedeRepo.deleteById(id)
        return ResponseEntity.noContent().build()
    }
}

// ==================== QUARTOS ====================
@RestController
@RequestMapping("/quartos")
class QuartoController(private val repo: QuartoRepository) {

    @GetMapping
    fun listarTodos(): List<Quarto> = repo.findAll()

    @GetMapping("/disponiveis")
    fun listarDisponiveis(): List<Quarto> = repo.findByStatus("disponivel")

    @GetMapping("/{id}")
    fun buscarPorId(@PathVariable id: String): ResponseEntity<Quarto> =
        repo.findById(id).map { ResponseEntity.ok(it) }.orElse(ResponseEntity.notFound().build())

    @PostMapping
    fun criar(@RequestBody quarto: Quarto): ResponseEntity<Quarto> =
        ResponseEntity.status(HttpStatus.CREATED).body(repo.save(quarto))

    @PutMapping("/{id}")
    fun atualizar(@PathVariable id: String, @RequestBody dados: Quarto): ResponseEntity<Quarto> {
        val existente = repo.findById(id).orElse(null) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(repo.save(dados.copy(id = existente.id)))
    }

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: String): ResponseEntity<Void> {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build()
        repo.deleteById(id)
        return ResponseEntity.noContent().build()
    }
}

// ==================== RESERVAS ====================
@RestController
@RequestMapping("/reservas")
class ReservaController(private val repo: ReservaRepository) {

    @GetMapping
    fun listarTodas(): List<Reserva> = repo.findAll()

    @GetMapping("/ativas")
    fun listarAtivas(): List<Reserva> {
        // Como o repositório novo não tem StatusIn, filtramos confirmadas e ativas
        val confirmadas = repo.findByStatus("confirmada")
        val ativas = repo.findByStatus("ativa")
        return confirmadas + ativas
    }

    @GetMapping("/{id}")
    fun buscarPorId(@PathVariable id: String): ResponseEntity<Reserva> =
        repo.findById(id).map { ResponseEntity.ok(it) }.orElse(ResponseEntity.notFound().build())

    @PostMapping
    fun criar(@RequestBody reserva: Reserva): ResponseEntity<Reserva> =
        ResponseEntity.status(HttpStatus.CREATED).body(repo.save(reserva))

    @PutMapping("/{id}")
    fun atualizar(@PathVariable id: String, @RequestBody dados: Reserva): ResponseEntity<Reserva> {
        val existente = repo.findById(id).orElse(null) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(repo.save(dados.copy(id = existente.id)))
    }

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: String): ResponseEntity<Void> {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build()
        repo.deleteById(id)
        return ResponseEntity.noContent().build()
    }
}

// ==================== HOSPEDAGENS ====================
@RestController
@RequestMapping("/hospedagens")
class HospedagemController(private val repo: HospedagemRepository) {

    @GetMapping
    fun listarTodas(): List<Hospedagem> = repo.findAll()

    @GetMapping("/{id}")
    fun buscarPorId(@PathVariable id: String): ResponseEntity<Hospedagem> =
        repo.findById(id).map { ResponseEntity.ok(it) }.orElse(ResponseEntity.notFound().build())

    @PostMapping
    fun criar(@RequestBody hospedagem: Hospedagem): ResponseEntity<Hospedagem> =
        ResponseEntity.status(HttpStatus.CREATED).body(repo.save(hospedagem))

    @PutMapping("/{id}")
    fun atualizar(@PathVariable id: String, @RequestBody dados: Hospedagem): ResponseEntity<Hospedagem> {
        val existente = repo.findById(id).orElse(null) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(repo.save(dados.copy(id = existente.id)))
    }

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: String): ResponseEntity<Void> {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build()
        repo.deleteById(id)
        return ResponseEntity.noContent().build()
    }
}

// ==================== SERVIÇOS ====================
@RestController
@RequestMapping("/servicos")
class ServicoController(private val repo: ServicoRepository) {

    @GetMapping
    fun listarTodos(): List<Servico> = repo.findAll()

    @GetMapping("/disponiveis")
    fun listarDisponiveis(): List<Servico> = repo.findByDisponivelTrue()

    @GetMapping("/{id}")
    fun buscarPorId(@PathVariable id: String): ResponseEntity<Servico> =
        repo.findById(id).map { ResponseEntity.ok(it) }.orElse(ResponseEntity.notFound().build())

    @PostMapping
    fun criar(@RequestBody servico: Servico): ResponseEntity<Servico> =
        ResponseEntity.status(HttpStatus.CREATED).body(repo.save(servico))

    @PutMapping("/{id}")
    fun atualizar(@PathVariable id: String, @RequestBody dados: Servico): ResponseEntity<Servico> {
        val existente = repo.findById(id).orElse(null) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(repo.save(dados.copy(id = existente.id)))
    }

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: String): ResponseEntity<Void> {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build()
        repo.deleteById(id)
        return ResponseEntity.noContent().build()
    }
}

// ==================== AVALIAÇÕES (FEEDBACKS) ====================
@RestController
@RequestMapping("/avaliacoes")
class AvaliacaoController(private val repo: AvaliacaoRepository) {

    @GetMapping
    fun listarTodas(): List<Avaliacao> = repo.findAll()

    @GetMapping("/resumo")
    fun resumoAvaliacoes(): Map<String, Any> {
        val todas = repo.findAll()
        val notas = todas.mapNotNull { it.notaGeral }
        val media = if (notas.isNotEmpty()) notas.average() else 0.0

        // Agrupa e arredonda as notas para contar a distribuição corretamente (ex: 4.5)
        val porNota = todas.groupingBy { it.notaGeral ?: 0.0 }.eachCount()

        return mapOf(
            "totalAvaliacoes" to todas.size,
            "mediaGeral" to String.format("%.2f", media),
            "distribuicaoPorNota" to porNota
        )
    }

    @GetMapping("/{id}")
    fun buscarPorId(@PathVariable id: String): ResponseEntity<Avaliacao> =
        repo.findById(id).map { ResponseEntity.ok(it) }.orElse(ResponseEntity.notFound().build())

    @PostMapping
    fun criar(@RequestBody avaliacao: Avaliacao): ResponseEntity<Avaliacao> =
        ResponseEntity.status(HttpStatus.CREATED).body(repo.save(avaliacao))

    @PutMapping("/{id}")
    fun atualizar(@PathVariable id: String, @RequestBody dados: Avaliacao): ResponseEntity<Avaliacao> {
        val existente = repo.findById(id).orElse(null) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(repo.save(dados.copy(id = existente.id)))
    }

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: String): ResponseEntity<Void> {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build()
        repo.deleteById(id)
        return ResponseEntity.noContent().build()
    }
}

// ==================== DASHBOARD ====================
@RestController
@RequestMapping("/dashboard")
class DashboardController(
    private val hospedagemRepo: HospedagemRepository,
    private val quartoRepo: QuartoRepository,
    private val reservaRepo: ReservaRepository
) {
    @GetMapping("/faturamento")
    fun obterFaturamento(): Map<String, Any> {
        val hospedagens = hospedagemRepo.findAll()

        // Faturamento total baseado no campo 'total_geral' que existe no seu JSON
        val faturamentoConfirmado = hospedagens.sumOf { it.totalGeral ?: 0.0 }

        // Receita de serviços baseada no campo 'total_servicos'
        val receitaServicos = hospedagens.sumOf { it.totalServicos ?: 0.0 }

        // Como o status no JSON dos quartos está em minúsculo ("disponivel")
        val totalQuartos = quartoRepo.count()
        val quartosDisponiveis = quartoRepo.findByStatus("disponivel").size

        return mapOf(
            "faturamentoTotalConfirmado" to faturamentoConfirmado,
            "receitaServicosExtras" to receitaServicos,
            "totalHospedagensRegistradas" to hospedagens.size,
            "totalReservas" to reservaRepo.count(),
            "quartosDisponiveis" to quartosDisponiveis,
            "totalQuartos" to totalQuartos
        )
    }
}
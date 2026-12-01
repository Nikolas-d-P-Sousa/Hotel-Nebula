package com.example.hotelNebula.repositorio

import com.example.hotelNebula.modelos.Avaliacao
import com.example.hotelNebula.modelos.Hospedagem
import com.example.hotelNebula.modelos.Hospede
import com.example.hotelNebula.modelos.Quarto
import com.example.hotelNebula.modelos.Reserva
import com.example.hotelNebula.modelos.Servico
import org.springframework.stereotype.Repository
import org.springframework.data.mongodb.repository.MongoRepository

@Repository
interface HospedeRepository : MongoRepository<Hospede, String> {
    fun findByEmail(email: String): Hospede?
    // Remova findByIdHospede se não houver esse campo no banco, ou use:
    fun findByCpf(cpf: String): Hospede?
}

@Repository
interface QuartoRepository : MongoRepository<Quarto, String> {
    fun findByStatus(status: String): List<Quarto>
    fun findByNumero(numero: String): Quarto?
}

@Repository
interface ReservaRepository : MongoRepository<Reserva, String> {
    fun findByStatus(status: String): List<Reserva>
    fun findByHospedeId(hospedeId: String): List<Reserva>
}

@Repository
interface HospedagemRepository : MongoRepository<Hospedagem, String> {
    fun findByHospedeId(hospedeId: String): List<Hospedagem>
}

@Repository
interface ServicoRepository : MongoRepository<Servico, String> {
    fun findByDisponivelTrue(): List<Servico>
}

@Repository
interface AvaliacaoRepository : MongoRepository<Avaliacao, String> {
    fun findByHospedeId(hospedeId: String): List<Avaliacao>
}
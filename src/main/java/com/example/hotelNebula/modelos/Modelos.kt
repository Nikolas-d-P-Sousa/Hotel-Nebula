package com.example.hotelNebula.modelos

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document
import org.springframework.data.mongodb.core.mapping.Field

// ==================== HÓSPEDES ====================
data class Endereco(
    val logradouro: String? = null,
    val cidade: String? = null,
    val estado: String? = null,
    val cep: String? = null,
    val pais: String? = null
)

data class Preferencias(
    @Field("tipo_quarto") val tipoQuarto: String? = null,
    @Field("andar_alto") val andarAlto: Boolean? = null,
    val fumante: Boolean? = null,
    val cama: String? = null
)

@Document(collection = "hospedes")
data class Hospede(
    @Id val id: String? = null, // Mapeia o _id (String)
    val idHospede: Int? = null, // Adicionado apenas por causa da sua imagem no Compass
    val nome: String? = null,
    val cpf: String? = null,
    val email: String? = null,
    val telefone: String? = null,
    @Field("data_nascimento") val dataNascimento: String? = null,
    val nacionalidade: String? = null,
    val endereco: Endereco? = null,
    val preferencias: Preferencias? = null,
    @Field("data_cadastro") val dataCadastro: String? = null,
    val ativo: Boolean? = null
)

// ==================== QUARTOS ====================
data class CaracteristicasQuarto(
    val vista: String? = null,
    val banheira: Boolean? = null,
    val varanda: Boolean? = null,
    @Field("area_m2") val areaM2: Int? = null
)

@Document(collection = "quartos")
data class Quarto(
    @Id val id: String? = null,
    val idQuarto: Int? = null, // Mantido caso você use
    val numero: String? = null,
    val andar: Int? = null,
    val tipo: String? = null,
    val categoria: String? = null,
    @Field("capacidade_max") val capacidadeMax: Int? = null,
    @Field("preco_diaria") val precoDiaria: Double? = null,
    val descricao: String? = null,
    val comodidades: List<String>? = null,
    val caracteristicas: CaracteristicasQuarto? = null,
    val status: String? = null,
    val fotos: List<String>? = null,
    @Field("ultima_limpeza") val ultimaLimpeza: String? = null
)

// ==================== RESERVAS ====================
data class HospedeSnapshot(
    val nome: String? = null,
    val email: String? = null,
    val telefone: String? = null
)

data class QuartoSnapshot(
    val numero: String? = null,
    val tipo: String? = null,
    @Field("preco_diaria") val precoDiaria: Double? = null
)

@Document(collection = "reservas")
data class Reserva(
    @Id val id: String? = null,
    val idReserva: Int? = null, // Mantido caso você use
    @Field("hospede_id") val hospedeId: String? = null,
    @Field("hospede_snapshot") val hospedeSnapshot: HospedeSnapshot? = null,
    @Field("quarto_id") val quartoId: String? = null,
    @Field("quarto_snapshot") val quartoSnapshot: QuartoSnapshot? = null,
    @Field("data_checkin") val dataCheckin: String? = null,
    @Field("data_checkout") val dataCheckout: String? = null,
    @Field("num_noites") val numNoites: Int? = null,
    @Field("num_hospedes") val numHospedes: Int? = null,
    @Field("valor_total") val valorTotal: Double? = null,
    val status: String? = null,
    val canal: String? = null,
    @Field("codigo_reserva") val codigoReserva: String? = null,
    val observacoes: String? = null,
    @Field("data_criacao") val dataCriacao: String? = null,
    @Field("data_atualizacao") val dataAtualizacao: String? = null
)

// ==================== HOSPEDAGENS ====================
data class ServicoConsumido(
    @Field("servico_id") val servicoId: String? = null,
    val nome: String? = null,
    val quantidade: Int? = null,
    @Field("preco_unitario") val precoUnitario: Double? = null,
    val total: Double? = null,
    val data: String? = null
)

@Document(collection = "hospedagens")
data class Hospedagem(
    @Id val id: String? = null,
    val idHospedagem: Int? = null, // Mantido caso você use
    @Field("reserva_id") val reservaId: String? = null,
    @Field("hospede_id") val hospedeId: String? = null,
    @Field("quarto_id") val quartoId: String? = null,
    @Field("checkin_real") val checkinReal: String? = null,
    @Field("checkout_real") val checkoutReal: String? = null,
    val status: String? = null,
    @Field("funcionario_checkin_id") val funcionarioCheckinId: String? = null,
    @Field("funcionario_checkout_id") val funcionarioCheckoutId: String? = null,
    @Field("servicos_consumidos") val servicosConsumidos: List<ServicoConsumido>? = null,
    @Field("total_servicos") val totalServicos: Double? = null,
    @Field("total_diarias") val totalDiarias: Double? = null,
    @Field("total_geral") val totalGeral: Double? = null,
    val observacoes: String? = null
)

// ==================== SERVIÇOS ====================
data class HorarioDisponivel(
    val inicio: String? = null,
    val fim: String? = null
)

@Document(collection = "servicos")
data class Servico(
    @Id val id: String? = null,
    val idServico: Int? = null, // Mantido caso você use
    val nome: String? = null,
    val categoria: String? = null,
    val descricao: String? = null,
    val preco: Double? = null,
    val unidade: String? = null,
    val disponivel: Boolean? = null,
    @Field("horario_disponivel") val horarioDisponivel: HorarioDisponivel? = null,
    val tags: List<String>? = null
)

// ==================== AVALIAÇÕES (FEEDBACKS) ====================
data class NotasDetalhadas(
    val limpeza: Double? = null,
    val atendimento: Double? = null,
    val conforto: Double? = null,
    @Field("custo_beneficio") val custoBeneficio: Double? = null,
    val localizacao: Double? = null
)

data class RespostaHotel(
    val texto: String? = null,
    val data: String? = null,
    @Field("funcionario_id") val funcionarioId: String? = null
)

@Document(collection = "feedbacks")
data class Avaliacao(
    @Id val id: String? = null,
    val idAvaliacao: Int? = null, // Mantido caso você use
    @Field("hospede_id") val hospedeId: String? = null,
    @Field("hospedagem_id") val hospedagemId: String? = null,
    @Field("quarto_id") val quartoId: String? = null,
    @Field("data_avaliacao") val dataAvaliacao: String? = null,
    @Field("nota_geral") val notaGeral: Double? = null,
    @Field("notas_detalhadas") val notasDetalhadas: NotasDetalhadas? = null,
    val comentario: String? = null,
    @Field("resposta_hotel") val respostaHotel: RespostaHotel? = null,
    val visivel: Boolean? = null
)
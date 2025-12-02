package com.example.huerto_app.presentation.ui.state

import com.example.huerto_app.domain.model.ErrorFormulario
import com.example.huerto_app.domain.model.FormularioR

data class RegistroUiState(
    val formulario: FormularioR = FormularioR(),
    val errores:  ErrorFormulario = ErrorFormulario(),
    val estaGuardando: Boolean = false,
    val registroExitoso: Boolean = false
)

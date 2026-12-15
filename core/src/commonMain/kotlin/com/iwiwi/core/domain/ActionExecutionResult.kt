package com.iwiwi.core.domain

sealed interface ActionExecutionResult {

    data class Success(
        val result: ActionResult
    ) : ActionExecutionResult

    data class Failure(
        val error: ActionError
    ) : ActionExecutionResult
}
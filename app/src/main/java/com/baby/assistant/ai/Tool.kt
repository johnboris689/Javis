package com.baby.assistant.ai

data class ToolRequest(val name: String, val arguments: Map<String, String> = emptyMap())
data class ToolResult(val success: Boolean, val message: String)

interface BabyTool {
    val name: String
    suspend fun execute(request: ToolRequest): ToolResult
}

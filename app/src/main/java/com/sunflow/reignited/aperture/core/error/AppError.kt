package com.sunflow.reignited.aperture.core.error

/**
 * Application error hierarchy — mirrors iOS AppError enum.
 */
sealed class AppError(
    override val message: String,
    val recoverySuggestion: String? = null,
) : Exception(message) {

    class NetworkError(msg: String) : AppError(
        message = "Network Error: $msg",
        recoverySuggestion = "Check your internet connection and try again"
    )

    class AuthenticationFailed(msg: String) : AppError(
        message = "Authentication Failed: $msg",
        recoverySuggestion = "Please check your email and password"
    )

    data object InvalidCredentials : AppError(
        message = "Invalid email or password",
        recoverySuggestion = "Please check your email and password"
    )

    data object UserNotFound : AppError(
        message = "User not found. Please sign up first.",
        recoverySuggestion = "Create an account to get started"
    )

    data object EmailAlreadyExists : AppError(
        message = "An account with this email already exists",
        recoverySuggestion = "Try signing in instead, or use a different email"
    )

    data object WeakPassword : AppError(
        message = "Password must be at least 8 characters",
        recoverySuggestion = "Use a stronger password with at least 8 characters"
    )

    data object InvalidEmail : AppError(
        message = "Please enter a valid email address",
        recoverySuggestion = "Enter a valid email address like user@example.com"
    )

    class ServerError(msg: String) : AppError(
        message = "Server Error: $msg",
        recoverySuggestion = "Please try again or contact support"
    )

    data object DecodingError : AppError(
        message = "Failed to decode data from server"
    )

    data object EncodingError : AppError(
        message = "Failed to encode data for server"
    )

    data object Unknown : AppError(
        message = "An unknown error occurred. Please try again.",
        recoverySuggestion = "Please try again or contact support if the problem persists"
    )
}

/**
 * Repository error — mirrors iOS RepositoryError.
 */
sealed class RepositoryError(override val message: String) : Exception(message) {
    class NotFound(id: String) : RepositoryError("Item not found: $id")
    data object SaveFailed : RepositoryError("Failed to save data")
    data object LoadFailed : RepositoryError("Failed to load data")
    data object InvalidData : RepositoryError("Invalid data format")
}

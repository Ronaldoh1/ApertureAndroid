package com.sunflow.reignited.aperture.core.auth

import com.sunflow.reignited.aperture.core.data.StorageService
import com.sunflow.reignited.aperture.core.data.loadJson
import com.sunflow.reignited.aperture.core.data.saveJson
import com.sunflow.reignited.aperture.core.entity.User

/**
 * Current user manager interface — mirrors iOS CurrentUserType.
 */
interface CurrentUser {
    suspend fun saveUser(user: User)
    suspend fun getCurrentUser(): User?
    suspend fun clearUser()
    suspend fun updateUser(user: User)
}

/**
 * Implementation backed by StorageService — mirrors iOS CurrentUser.
 */
class CurrentUserImpl(
    private val storageService: StorageService,
) : CurrentUser {

    private companion object {
        const val USER_KEY = "current_user"
    }

    override suspend fun saveUser(user: User) {
        storageService.saveJson(USER_KEY, user)
    }

    override suspend fun getCurrentUser(): User? {
        return storageService.loadJson<User>(USER_KEY)
    }

    override suspend fun clearUser() {
        storageService.remove(USER_KEY)
    }

    override suspend fun updateUser(user: User) {
        storageService.saveJson(USER_KEY, user)
    }
}

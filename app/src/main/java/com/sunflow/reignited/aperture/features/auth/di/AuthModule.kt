package com.sunflow.reignited.aperture.features.auth.di

import com.sunflow.reignited.aperture.features.auth.contract.CheckAuthUseCase
import com.sunflow.reignited.aperture.features.auth.contract.GoogleSignInUseCase
import com.sunflow.reignited.aperture.features.auth.contract.ResetPasswordUseCase
import com.sunflow.reignited.aperture.features.auth.contract.SignInUseCase
import com.sunflow.reignited.aperture.features.auth.contract.SignUpUseCase
import com.sunflow.reignited.aperture.features.auth.usecase.CheckAuthUseCaseImpl
import com.sunflow.reignited.aperture.features.auth.usecase.GoogleSignInUseCaseImpl
import com.sunflow.reignited.aperture.features.auth.usecase.ResetPasswordUseCaseImpl
import com.sunflow.reignited.aperture.features.auth.usecase.SignInUseCaseImpl
import com.sunflow.reignited.aperture.features.auth.usecase.SignUpUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
abstract class AuthModule {

    @Binds
    abstract fun bindSignIn(impl: SignInUseCaseImpl): SignInUseCase

    @Binds
    abstract fun bindSignUp(impl: SignUpUseCaseImpl): SignUpUseCase

    @Binds
    abstract fun bindResetPassword(impl: ResetPasswordUseCaseImpl): ResetPasswordUseCase

    @Binds
    abstract fun bindCheckAuth(impl: CheckAuthUseCaseImpl): CheckAuthUseCase

    @Binds
    abstract fun bindGoogleSignIn(impl: GoogleSignInUseCaseImpl): GoogleSignInUseCase
}

package com.sunflow.reignited.aperture.core.review
object ReviewManager { var sessionsCount: Int = 0; fun shouldPromptReview(): Boolean = sessionsCount > 0 && sessionsCount % 10 == 0 }
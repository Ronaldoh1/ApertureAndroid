package com.sunflow.reignited.aperture.core.haptics
import android.content.Context
import android.os.VibrationEffect
import android.os.Vibrator

object HapticManager {
    private var vibrator: Vibrator? = null
    fun init(context: Context) { vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator }
    fun light() { vibrator?.vibrate(VibrationEffect.createOneShot(30, 80)) }
    fun medium() { vibrator?.vibrate(VibrationEffect.createOneShot(50, 150)) }
    fun heavy() { vibrator?.vibrate(VibrationEffect.createOneShot(80, 255)) }
    fun tabChanged() { light() }
    fun success() { vibrator?.vibrate(VibrationEffect.createWaveform(longArrayOf(0, 40, 60, 40), intArrayOf(0, 100, 0, 200), -1)) }
}

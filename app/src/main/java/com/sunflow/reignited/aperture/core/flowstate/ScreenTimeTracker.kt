package com.sunflow.reignited.aperture.core.flowstate
object ScreenTimeTracker { var dailyMinutes: Int = 0; fun track(minutes: Int) { dailyMinutes += minutes }; fun reset() { dailyMinutes = 0 } }
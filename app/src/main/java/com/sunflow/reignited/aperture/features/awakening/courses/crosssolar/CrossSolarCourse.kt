package com.sunflow.reignited.aperture.features.awakening.courses.crosssolar
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun crossSolarCourse() = GenericCourseData(
    id = "cross_solar", title = "The Cross: Solar Symbol", subtitle = "Not Punishment \u2014 Cosmic Portal",
    icon = "\u2600\uFE0F", accentColor = ApertureColors.Orange,
    lessons = listOf(
        GenericLesson("Before It Was Torture", "The cross as cosmic calendar", "Long before torture, the cross was a symbol of life.\n\nDRUIDS: Solar calendar \u2014 equinoxes and solstices.\nEGYPTIANS: The ankh \u2014 key of life.\nSUMERIANS: Intersection of cosmic forces.\nHINDUS: The solar cross.\n\nThe cross was cosmic order. Only centuries later did Rome turn it into an executioner.", "The cross predates Christianity by millennia \u2014 it was life, sun, cosmic order."),
        GenericLesson("Crucifixion as Transmutation", "Where matter dies for spirit to be reborn", "The cross = intersection of vertical (spirit) and horizontal (matter).\n\nTHE THREE DAYS:\nFriday (death) = Nigredo\nSaturday (tomb) = Dark womb\nSunday (resurrection) = Rubedo\n\nTHIS MIRRORS EVERY INITIATION:\n\u2022 Egyptian: 3 days in sarcophagus\n\u2022 Eleusinian Mysteries: 3-day death-rebirth\n\u2022 Shamanic: The shaman 'dies' and is reassembled", "The crucifixion mirrors every initiation tradition \u2014 3 days of death and rebirth."),
        GenericLesson("Reclaiming the Symbol", "The cross you wear", "ANKH vs CRUCIFIX:\nThe ankh has a loop \u2014 eternal life, unbroken cycle. Held by gods as a key between worlds.\n\nThe crucifix has a dead body. The loop is removed. The key became a weapon.\n\nWhat if Christianity took the most powerful symbol \u2014 the solar cross of life \u2014 and inverted it from LIFE to DEATH?\n\nReclaim it. See the four directions. See the intersection of heaven and earth. See the solar portal.", "The cross was hijacked from life to death \u2014 reclaim its original meaning.")
    ),
    quiz = listOf(
        CourseQuizQuestion("What did the cross symbolize BEFORE Christianity?", listOf("Punishment","Life, the sun, and cosmic order","Death","Military conquest"), 1, "The cross was a solar symbol of life."),
        CourseQuizQuestion("What does the Egyptian ankh represent?", listOf("Death","Eternal life and the key between worlds","A weapon","Punishment"), 1, "The ankh is the key of eternal life.")
    )
)

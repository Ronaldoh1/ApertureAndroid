package com.sunflow.reignited.aperture.features.awakening.courses.colonial
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun colonialChristianityCourse() = GenericCourseData(
    id = "colonial_christianity", title = "Colonial Christianity", subtitle = "Faith as a Weapon of Conquest",
    icon = "\u26EA", accentColor = ApertureColors.Orange,
    lessons = listOf(
        GenericLesson("The Doctrine of Discovery", "Papal decrees that justified genocide", "In 1452-1493, papal bulls granted European monarchs the right to claim non-Christian lands, enslave peoples, seize resources.\n\nCited by U.S. Supreme Court as recently as 2005. The Vatican did not repudiate until March 2023. 571 years.", "Papal decrees sanctified colonization \u2014 influenced U.S. law until 2023."),
        GenericLesson("Residential Schools", "Kill the Indian, save the man", "From the 1800s through 1990s, residential schools forcibly removed indigenous children.\n\nCANADA: Over 150,000 children. Last closed 1996. 1,800+ unmarked graves found.\nUS: Over 400 schools. 40,000+ children estimated dead.\n\nChurches used Christian education as cultural destruction.", "Residential schools used Christianity to destroy indigenous culture."),
        GenericLesson("The Americas Before Columbus", "What colonizers destroyed", "AZTEC: 5-6 million population. Tenochtitlan 200,000+ residents.\nINCA: 2,500 miles along the Andes. Built Machu Picchu.\nMAYA: Invented zero. Most accurate pre-telescope calendar.\n\nWithin 100 years of Columbus, 90% of indigenous peoples had died.", "Pre-contact civilizations were advanced \u2014 colonizers destroyed, not 'civilized.'"),
        GenericLesson("The Scramble for Africa", "Christianity as colonial infrastructure", "THE PATTERN:\n1. Missionaries arrive\n2. Teach European languages and obedience\n3. Map territory and identify resources\n4. Colonial administration follows\n5. Resources extracted, resistance crushed\n\nAs Jomo Kenyatta said: 'When the missionaries arrived, the Africans had the land and the missionaries had the Bible. They taught us to pray with our eyes closed. When we opened them, they had the land and we had the Bible.'", "Christianity served as colonial infrastructure."),
        GenericLesson("Decolonizing Spirituality", "Reclaiming authentic connection", "QUESTIONS:\n\u2022 Did my ancestors practice this religion before colonization?\n\u2022 Was this faith adopted freely or imposed through violence?\n\u2022 Does this theology serve my liberation or my compliance?\n\nYou can honor Jesus's actual teachings while rejecting the colonial church.", "Decolonizing spirituality means separating truth from colonial packaging.")
    ),
    quiz = listOf(
        CourseQuizQuestion("What was the Doctrine of Discovery?", listOf("Scientific theory","Papal decrees granting right to claim non-Christian lands","Trade agreement","Peace treaty"), 1, "Papal bulls from the 1450s sanctified colonization."),
        CourseQuizQuestion("When did the last residential school close in Canada?", listOf("1892","1945","1996","2010"), 2, "Last Canadian residential school closed in 1996."),
        CourseQuizQuestion("What was the Berlin Conference?", listOf("Peace negotiation","Europeans dividing Africa without African representation","African summit","Missionary meeting"), 1, "1884-85: Europeans divided Africa without Africans present.")
    )
)

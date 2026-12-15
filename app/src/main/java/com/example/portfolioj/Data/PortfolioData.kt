package com.example.portfolioapp

data class Project(
    val title: String,
    val description: String,
    val techStack: List<String>,
    val githubUrl: String
)

data class UserProfile(
    val fullName: String,
    val role: String,
    val bio: String,
    val location: String,
    val email: String,
    val githubUrl: String,
    val linkedinUrl: String,
    val telegramUrl: String,
    val skills: List<String>,
    val projects: List<Project>
)

object SamplePortfolio {
    val myProfile = UserProfile(
        fullName = "Azizbek Karimov",
        role = "Android Native Developer",
        bio = "Kotlin va Jetpack Compose yordamida tezkor, zamonaviy va foydalanuvchilar uchun qulay mobil ilovalar yarataman. Clean Architecture va MVVM tamoyillari asosida ishlayman.",
        location = "Toshkent, O'zbekiston",
        email = "azizbek.dev@example.com",
        githubUrl = "https://github.com",
        linkedinUrl = "https://linkedin.com",
        telegramUrl = "https://t.me/telegram",
        skills = listOf(
            "Kotlin", "Jetpack Compose", "Coroutines & Flow",
            "MVVM / Clean Architecture", "Room DB", "Retrofit",
            "Dagger Hilt", "Git & GitHub", "Firebase"
        ),
        projects = listOf(
            Project(
                title = "E-Commerce App",
                description = "Onlayn do'kon uchun to'liq funksional mobil ilova. Savatcha, to'lov tizimlari va buyurtmalarni kuzatish imkoniyati mavjud.",
                techStack = listOf("Jetpack Compose", "Hilt", "Retrofit", "Room"),
                githubUrl = "https://github.com"
            ),
            Project(
                title = "Ob-havo Ilovasi",
                description = "OpenWeather API orqali real vaqt rejimidagi ob-havo ma'lumotlari va haftalik prognozni ko'rsatuvchi ilova.",
                techStack = listOf("Kotlin", "Coroutines", "Material 3"),
                githubUrl = "https://github.com"
            ),
            Project(
                title = "Xarajatlar Nazorati",
                description = "Shaxsiy moliya va kunlik xarajatlarni tahlil qilish, grafiklar orqali hisobot olish dasturi.",
                techStack = listOf("Compose", "Room DB", "Canvas Charts"),
                githubUrl = "https://github.com"
            )
        )
    )
}
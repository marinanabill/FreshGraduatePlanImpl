package KotlinLanguageBasics.ClassesAndObjects

sealed class NotificationType {
    object EMAIL : NotificationType()
    object SMS : NotificationType()
}

package KotlinLanguageBasics.ClassesAndObjects

class SmsNotifier : Notifier {
    override fun send(message: String) {
        println("Sending SMS: $message")
    }
}
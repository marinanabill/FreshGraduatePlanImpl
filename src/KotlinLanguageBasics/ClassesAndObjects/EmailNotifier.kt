package KotlinLanguageBasics.ClassesAndObjects

class EmailNotifier : Notifier {
    override fun send(message: String) {
        println("Sending EMAIL: $message")
    }
}



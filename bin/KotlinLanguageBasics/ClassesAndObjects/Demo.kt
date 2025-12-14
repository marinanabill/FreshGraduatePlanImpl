package KotlinLanguageBasics.ClassesAndObjects

class Demo {

   fun sendNotification(type: NotificationType, data: NotificationData) {
       val notifier: Notifier = when(type) {
          NotificationType.EMAIL -> EmailNotifier()
          NotificationType.SMS -> SmsNotifier()
        }

        notifier.send("${data.title}: ${data.body}")
    }

    fun main() {
       val data = NotificationData("Welcome", "Hello Marina!")
       sendNotification(NotificationType.EMAIL, data)
    }
}

package Testing

import java.util.Scanner

import scala.collection.mutable.ArrayBuffer

object NotificationSystem {
  private case class Schedule(start: String = "", mid: String = "", end: String = "")
  private case class Users(name: String ="", plan: String ="", account_date: Int = 0, duration: Int = 0, changed: Int = 0)

  def main(args: Array[String]): Unit = {
    val scanner = new Scanner(System.in)

    val entries = scanner.nextInt()
    scanner.nextLine()

    val schedule = Schedule()
    var daysPrior = 0
    val finalSchedule = (1 to entries).foldLeft(schedule)((s, ind) => {
      val str = scanner.nextLine().split(" ")
      if (ind == 1) {
        s.copy(start = str(1))
      } else if ( ind == 2 ) {
        daysPrior = str(0).toInt
        s.copy(mid = str(1))
      } else {
        s.copy(end = str(1))
      }
    })

    val userEntries = scanner.nextInt()
    scanner.nextLine()

    val users = ArrayBuffer[Users]()
    (1 to userEntries).foreach(_ => {
      val str = scanner.nextLine().split(" ")
      val user = Users(name = str(0), plan = str(1), account_date = str(2).toInt, duration = str(3).toInt)
      users += user
    })

    users.toArray.flatMap(user => {
      // For start
      val start = (user.account_date, s"${user.account_date}: ${finalSchedule.start} Subscription for ${user.name} (${user.plan})")

      // Warning
      val day = user.account_date + user.duration + daysPrior
      val warning = (day, s"${day}: ${finalSchedule.mid} Subscription for ${user.name} (${user.plan})")

      // end
      val endDay = user.account_date + user.duration
      val end = (endDay, s"${endDay}: ${finalSchedule.end} Subscription for ${user.name} (${user.plan})")

      Array(start, warning, end)
    }).sortBy(_._1).foreach(x => println(x._2))
  }
}

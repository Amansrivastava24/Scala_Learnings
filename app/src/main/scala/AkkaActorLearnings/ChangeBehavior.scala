package AkkaActorLearnings

import AkkaActorLearnings.ChangeBehavior.Mom.MomStart
import akka.actor.{Actor, ActorRef, ActorSystem, Props}

object ChangeBehavior extends App {

   object fuzzyKid {
     val HAPPY = "happy"
     val SAD = "sad"
     case object KidAccepted
     case object KidRejected
   }
   class fuzzyKid extends Actor{
     import fuzzyKid._
     import Mom._

     var state = HAPPY
     override def receive: Receive = {
       case Food(VEGETABLES) =>
         println("Received VEGETABLES")
         state = SAD
       case Food(CHOCOLATE) => state = HAPPY
       case ask(_) => {
         if (state == SAD) sender() ! KidRejected
         else sender() ! KidAccepted
       }
     }
   }

  object Mom {
    case class Food(food:String)
    case class MomStart(fuzzyKidref:ActorRef)
    case class ask(message:String)
    val VEGETABLES = "veggies"
    val CHOCOLATE = "chocolate"
  }

  class Mom extends Actor{
    import fuzzyKid._
    import Mom._
    override def receive: Receive = {
      case MomStart(ref) => {
        ref ! Food(VEGETABLES)
//        ref ! Food(CHOCOLATE)
        ref ! ask("Do you want to play the game?")
      }
      case KidAccepted=> println("Kid is Happy")
      case KidRejected => println("Kid Sad")
    }
  }

  val system = ActorSystem("thisActorSystem")
  val kidActor = system.actorOf(Props[fuzzyKid],"kidActor")
  val momActor = system.actorOf(Props[Mom],"momActor")

  momActor ! MomStart(kidActor)

}

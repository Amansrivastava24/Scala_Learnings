package AkkaActorLearnings

import akka.actor.{Actor, ActorRef, ActorSystem, Props}

object ActorCapabalities extends App {

   class SimpleActor extends Actor{
     override def receive: Receive = {
       case "Hi" => context.sender() ! "Hi there Whatsup"
     case message: String => println(s"$self I have received $message")
     case num: Int => println(s"[SimpleActor] I have received $num")
     case SpecialMessage(contents) => println(s"[Simple Actor] I have received something : $contents")
     case SendMessageToYourself(content) => self ! content
     case SayHiTo(ref) => ref ! "Hi"
       case WirelessPhoneMessage(content,ref) => ref forward (content+"s") //i keep the original   sender of the WPM
     }
   }

  val system = ActorSystem("firstActorSytem")
  val simpleActor = system.actorOf(Props[SimpleActor],"simpleActor")
  simpleActor !"Hello Actor bhai Kya haal hai"
  simpleActor ! 43

  //1- Messages can be of any type
//    conditions:
//      messages must be immutable
//      messages must be serializable
//      we generally use case classes or case object for messages

  case class SpecialMessage(contents: String)
  simpleActor ! SpecialMessage("Lala What's up Actor Model")


   //2- Actors have information about their context and themselves
  // context.self === this in oops

  case class SendMessageToYourself(content: String)
  simpleActor ! SendMessageToYourself("Hi bro I am a pro actor");

  // 3 - Actors can reply to messages

  val alice = system.actorOf(Props[SimpleActor],"alice")
  val bob = system.actorOf(Props[SimpleActor],"bob")

  case class SayHiTo(ref:ActorRef)
 alice ! SayHiTo(bob)
  // 4- dead letters
  alice ! "Hi"  //reply to me

  //5- forwarding messages
  //D-> A -> B => forwarding = sending a message with the original sender

  case class WirelessPhoneMessage(content: String, ref:ActorRef)
  alice ! WirelessPhoneMessage("Hi",bob) //noSender



  /*
  A counter Actor:
   -increment
   -decrement
   print counter

  */
  import CounterActor._
  class CounterActor extends Actor {
    var counter =0
    override def receive: Receive = {

      case Increment => counter+=1
      case Decrement => counter-=1
      case Print => println(s"my counter has value $counter")
    }
  }
//Domain of the CounterActor -- use companion object to store the message we will be using to pass
 case object CounterActor {
   case object Increment
   case object Decrement
   case object Print
 }


  val incdecActor = system.actorOf(Props[CounterActor],"incdecActor")
  incdecActor ! Increment
  incdecActor ! Increment
  incdecActor ! Decrement
  (1 to 5).foreach(_=>incdecActor!Increment)
  (1 to 3).foreach(_=>incdecActor!Decrement)
  incdecActor!Print



   /*
    A bank account as an actor
    receives
    -Deposit an amount
    -Withdraw an amount
    -Statement
    replies with
    -success
    -failure

     interact with come other kind of actor

   * */


}

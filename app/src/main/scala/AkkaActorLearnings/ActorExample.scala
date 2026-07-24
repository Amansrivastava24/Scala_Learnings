package AkkaActorLearnings
import akka.actor.{Actor, ActorSystem, Props}

import scala.concurrent.Await
import scala.concurrent.duration.DurationInt
object ActorExample extends App {

  class SampleActor extends Actor{
    override def receive: Receive = {
      case a:String => println("String: "+ a)
      case i:Int => println("Int: "+ i)
    }
  }
}

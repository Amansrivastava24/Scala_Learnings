package AkkaActorLearnings

import akka.actor.{Actor, ActorSystem, Props}

object Lec8AkkaRWM extends App {
  // step 1 - ActorSystem create karo
  val actorSystem = ActorSystem("firstActorSystem")
  println(actorSystem.name)
 // Step 2 - Actor banao
  class WordCounter extends Actor{
   //Internal Data
    var totalCount =0

   //Behaviours
    override def receive: PartialFunction[Any,Unit] = {
      case message : String => {
        totalCount += message.split(" ").length
        println(s"[wordCount] I can understand this $message with total Word count as $totalCount ")
      }
      case msg => println(s"${totalCount} I can the message ${msg}")
    }
  }


  //step 3 - Instantiate the actor
  val wordCount = actorSystem.actorOf(Props[WordCounter],"wordCount")
  val anotherWordCount = actorSystem.actorOf(Props[WordCounter],"anotherWordCount")


  //step 4 - Communicate with the actor
  wordCount ! "I am learning scala that is very cool language and I want to become pro at it"
  anotherWordCount ! "Another word count"

  // if the  class has parameters

  object Person {
    def props(name:String) =  Props(new Person(name))
  }
  class Person(name:String) extends Actor{
    override def receive: Receive = {
      case "hi" => println(s"Hi my name is $name")
      case _ =>println("Nothing to print")
    }
  }

  // this is not a best practice --> sol is to create a companion object
  val newActor = actorSystem.actorOf(Person.props("Bob"))
    newActor ! "hi"

}

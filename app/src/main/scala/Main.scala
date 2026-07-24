import AkkaActorLearnings.ActorExample.SampleActor
import akka.actor.{ActorSystem, Props}

import scala.concurrent.Await
import scala.concurrent.duration.DurationInt

object Main extends App{
   println("My first Gradle Project in Scala")

  println("Lets see Actor system");

  val system = ActorSystem("MyActorSystem")
  val actor = system.actorOf(Props[SampleActor],"MyActorSystem");

  actor ! "Aman"
  actor ! 42

  Await.result(system.terminate(), 10.seconds)
}

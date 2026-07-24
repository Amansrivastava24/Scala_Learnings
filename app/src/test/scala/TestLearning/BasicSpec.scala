package TestLearning

import TestLearning.BasicSpec.LabTestActor
import akka.actor.{Actor, ActorSystem, Props}
import akka.testkit.TestActors.BlackholeActor
import org.scalatest.BeforeAndAfterAll
import akka.testkit.{ImplicitSender, TestKit}
import org.junit.runner.RunWith
import org.scalatest.wordspec.AnyWordSpecLike
import org.scalatestplus.junit.JUnitRunner

import scala.concurrent.duration._
@RunWith(classOf[JUnitRunner])
class BasicSpec extends TestKit(ActorSystem("BasicSpec"))
  with ImplicitSender  // This is passing the implicitsender to every single message we pass to Actors
  with AnyWordSpecLike
  with BeforeAndAfterAll {

  //setup
  override def afterAll(): Unit = {
    TestKit.shutdownActorSystem(system)
  }

  "The SimpleActor" should {
    "send back the same message" in {
      //testing scenario
      import BasicSpec._
      val echoActor = system.actorOf(Props[SimpleActor])
      val message = "Hi, There"
      echoActor ! message //Implicitsender send

      expectMsg(message) // Who receive the expected message ? -- Test Actor
    }
  }
  "A Blackhole Actor " should {
    "send back a message" in {
      import BasicSpec._
      val blackholeActor = system.actorOf(Props[Blackhole])
      val message = "Hi, There"
      blackholeActor ! message
      expectNoMessage(1.second)

    }
  }
  //message assertions
  "A LabtestActor " should {
    val labTestActor = system.actorOf(Props[LabTestActor])
    "turn string to UpperCase" in {
      val msg = "I am doing akka actors"
      labTestActor ! msg
//      expectMsg(msg.toUpperCase())

      val reply = expectMsgType[String]
      assert(reply == msg.toUpperCase())
    }
  }
}
    object BasicSpec {
      class SimpleActor extends Actor {
        override def receive: Receive = {
          case message => sender() ! message
        }
      }
      class Blackhole extends Actor {
        override def receive: Receive = Actor.emptyBehavior
      }

      class LabTestActor extends Actor{
        override def receive: Receive = {
          case message :String => sender() ! message.toUpperCase()
        }
      }
    }




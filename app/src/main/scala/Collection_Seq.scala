
import scala.collection.immutable.Seq

object Collection_Seq extends App {
  val aSequence = Seq(1,2,3,4);
  println(aSequence)
  println(aSequence(2))//apply method takes ind and return element at that ind
  println(aSequence ++ Seq(5,6,7,8));
  println(aSequence.reverse)
  println(aSequence.sorted);
  println(aSequence.size)



  val aRange: Seq[Int] = 1 to 10 // 10 exclusive when untill ...
  aRange.foreach(println)
//  (1 to 10).foreach(println)



  //List

  val aList = List(1,2,3,4);
  println(aList)
//  val predefined = 42 ::aList;
  val prepend = 42 +: aList :+ 84
  println(prepend)

  val apples = List.fill(5)("apple")
  println(apples);



}

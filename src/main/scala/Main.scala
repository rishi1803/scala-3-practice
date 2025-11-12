import Example.*
import TrafficLight.*
import Triathlon.*

@main def hello: Unit =
  println("Hello world")
  println(drivingSignal(Green))
  println(howManyMetres(Cycle))
  println(Population(Country("India", 1400000000)))

object Example {

  enum TrafficLight:
    case Red, Yellow, Green

  import TrafficLight.*
  def drivingSignal(light: TrafficLight): String = light match {
      case Red => "Stop"
      case Yellow => "Caution"
      case Green => "Go"
  }

  enum Triathlon(val metres:Int):
    case Swim extends Triathlon(400)
    case Cycle extends Triathlon(5000)
    case Run extends Triathlon(2500)


  import Triathlon.*
  def howManyMetres(tri: Triathlon): Int = tri match {
    case swim @Swim => swim.metres
    case cycle @ Cycle => cycle.metres
    case run @ Run => run.metres
  }

  case class Country(name:String, population:Int)

  def Population(c:Country):Int = c.population
}




















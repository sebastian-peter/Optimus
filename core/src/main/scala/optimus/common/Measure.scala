package optimus.common

import com.typesafe.scalalogging.LazyLogging

object Measure extends LazyLogging {

  private def ms2Text(nanoseconds: Long): String = {
    val milliseconds = nanoseconds / 1000000
    val time = milliseconds / 1000
    val seconds = time % 60
    val minutes = (time % 3600) / 60
    val hours = time / 3600
    s"${hours}h ${minutes}m ${seconds}s ${milliseconds % 1000}ms"
  }

  /**
   * Calculates the time passed from a given starting value.
   *
   * @param start starting time in nanoseconds
   * @return the total time passed in seconds
   */
  def measureTime(start: Long): String = ms2Text(System.nanoTime - start)

  /**
   * Measure the time passed for a given process to run.
   *
   * @param msg a message to print along measured time
   * @param process the process to run
   * @tparam T type of the resulting value
   *
   * @return the result of the process
   */
  def measureTime[T](msg: String)(process: => T): T = {
    val start = System.nanoTime
    val result = process
    logger.info(s"$msg ${measureTime(start)}")
    result
  }

  /**
   * Measure the time passed for a given process to run.
   *
   * @param process the process to run
   * @tparam T type of the resulting value
   *
   * @return the result of the process along the time
   *         passed in milliseconds
   */
  def measureTime[T](process: => T): (T, Long) = {
    val start = System.nanoTime
    (process, System.nanoTime - start)
  }

  /**
   * Measurements of time of relevant processes in
   * nanoseconds.
   *
   * @param variables the time to create all variables
   *                  in ns
   * @param objectiveFunction the time to create the
   *                          objective function in ns
   * @param constraints the time to create constraints
   *                    in ns
   * @param solution the time to find a solution for
   *                 the optimization problem in ns
   */
  final case class TimeMeasurements(
    variables: Long,
    objectiveFunction: Long,
    constraints: Long,
    solution: Long)

  object TimeMeasurements {
    def apply(): TimeMeasurements = TimeMeasurements(-1L, -1L, -1L, -1L)
  }

}

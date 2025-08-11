package bolt

import org.apache.storm.topology.base.BaseBasicBolt
import org.apache.storm.topology.{BasicOutputCollector, OutputFieldsDeclarer}
import org.apache.storm.tuple.Tuple

import java.time.LocalTime
import java.time.format.DateTimeFormatter
import scala.collection.mutable.ListBuffer

class StatsBolt extends BaseBasicBolt {
  private var lastEmitTime = System.currentTimeMillis
  private val list = ListBuffer[Float]()
  private var highAlertCount = 0
  private var lowAlertCount = 0

  override def execute(tuple: Tuple, collector: BasicOutputCollector): Unit = {
    val now = System.currentTimeMillis
    val temperature = tuple.getFloatByField("temperature")
    val alert = tuple.getStringByField("alert")

    list += temperature
    if (alert == "High") highAlertCount += 1
    else if (alert == "Low") lowAlertCount += 1

    if (list.size > 50)
      list.remove(0)

    if (now - lastEmitTime >= 10000) {
      println(s"Number of High Alert :- ${highAlertCount}")
      println(s"Number of Low Alert :- ${lowAlertCount}")
      println(f"Average Temperature :- ${list.sum / list.size}%.2f")
      println(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")))
      lastEmitTime = now
      System.out.flush()
    }
  }

  override def declareOutputFields(declarer: OutputFieldsDeclarer): Unit = {}
}

package bolt

import org.apache.storm.topology.base.BaseBasicBolt
import org.apache.storm.topology.{BasicOutputCollector, OutputFieldsDeclarer}
import org.apache.storm.tuple.Tuple

class LoggerBolt extends BaseBasicBolt {

  override def execute(tuple: Tuple, collector: BasicOutputCollector): Unit = {
    val sensorId = tuple.getStringByField("sensorId")
    val time = tuple.getStringByField("time")
    val temperature = tuple.getFloatByField("temperature")
    val alert = tuple.getStringByField("alert")

    println(f"----------->>>> SensorId :- $sensorId, Time :- $time, Temperature :- ${temperature}%.1f, Alert :- $alert <<<<-----------")
    System.out.flush()
  }

  override def declareOutputFields(declarer: OutputFieldsDeclarer): Unit = {}
}

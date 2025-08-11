package bolt

import org.apache.storm.topology.base.BaseBasicBolt
import org.apache.storm.topology.{BasicOutputCollector, OutputFieldsDeclarer}
import org.apache.storm.tuple.{Fields, Tuple, Values}

class FilterBolt extends BaseBasicBolt {

  override def declareOutputFields(declarer: OutputFieldsDeclarer): Unit = {
    declarer.declareStream("logger-stream", new Fields("sensorId", "time", "temperature", "alert"))
    declarer.declareStream("stats-stream", new Fields("temperature", "alert"))
  }

  override def execute(tuple: Tuple, collector: BasicOutputCollector): Unit = {
    val sensorId = tuple.getStringByField("sensorId")
    val time = tuple.getStringByField("time")
    val temperature = tuple.getFloatByField("temperature")

    if (temperature > 45) {
      collector.emit("logger-stream", new Values(sensorId, time, temperature, "High"))
      collector.emit("stats-stream", new Values(temperature, "High"))
    }
    else if (temperature < 15) {
      collector.emit("logger-stream", new Values(sensorId, time, temperature, "Low"))
      collector.emit("stats-stream", new Values(temperature, "Low"))
    }
    else
      collector.emit("stats-stream", new Values(temperature, "Normal"))
  }
}

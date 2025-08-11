package spout

import org.apache.storm.spout.SpoutOutputCollector
import org.apache.storm.task.TopologyContext
import org.apache.storm.topology.OutputFieldsDeclarer
import org.apache.storm.topology.base.BaseRichSpout
import org.apache.storm.tuple.{Fields, Values}
import java.util.{Map => JMap, UUID}
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import com.typesafe.scalalogging.Logger

class SensorDataSimulatorSpout extends BaseRichSpout {
  @transient var collector: SpoutOutputCollector = _
  @transient lazy val logger = Logger(getClass)

  override def nextTuple(): Unit = {
    Thread.sleep(1000)

    val id = Math.abs(UUID.randomUUID().hashCode) % 1000
    val formatter = DateTimeFormatter.ofPattern("HH:mm:ss")
    val currentTime: String = LocalTime.now().format(formatter)
    val temperature = 10 + scala.util.Random.nextFloat() * 40

    collector.emit(new Values(f"S-$id%03d", currentTime, temperature))

    logger.info(s"----->>>>> Emitted tuple:- ${Tuple3(f"S-$id%03d", currentTime, temperature)}")
  }

  override def declareOutputFields(declarer: OutputFieldsDeclarer): Unit = {
    declarer.declare(new Fields("sensorId", "time", "temperature"))
  }

  override def open(conf: JMap[String, AnyRef], context: TopologyContext, collector: SpoutOutputCollector): Unit = {
    this.collector = collector
    logger.info("Spout initialized...")
  }
}

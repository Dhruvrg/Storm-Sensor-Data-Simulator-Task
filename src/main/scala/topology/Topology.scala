package topology

import bolt.{FilterBolt, LoggerBolt, StatsBolt}
import org.apache.storm.{Config, LocalCluster}
import org.apache.storm.topology.TopologyBuilder
import org.apache.storm.tuple.Fields
import spout.SensorDataSimulatorSpout

object Topology {
  def main(args: Array[String]): Unit = {

    val builder = new TopologyBuilder()

    builder.setSpout("sensor-data-simulator-spout", new SensorDataSimulatorSpout(), 1)
    builder.setBolt("filter-bolt", new FilterBolt(), 1).shuffleGrouping("sensor-data-simulator-spout")
    builder.setBolt("logger-bolt", new LoggerBolt(), 1).shuffleGrouping("filter-bolt", "logger-stream")
    builder.setBolt("stats-bolt", new StatsBolt(), 1).shuffleGrouping("filter-bolt", "stats-stream")

    val config = new Config()
    config.setDebug(true)

    val cluster = new LocalCluster()
    cluster.submitTopology("topology", config, builder.createTopology())

    Thread.sleep(600000)
    cluster.shutdown()
  }
}



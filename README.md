Sensor Data Simulator Spout:
•	Emit random temperature readings (e.g., values between 10°C to 50°C).
•	Each tuple should include:
•	Sensor ID
•	Timestamp
•	Temperature value
(Example Output: {sensorId: "S-101", time: "10:23:45", temp: 42.1})
Filter Bolt (Anomaly Detector):
•	Detect anomalies:
•	Temperature > 45°C → High Alert
•	Temperature < 15°C → Low Alert
•	Tag the record with alert level if it’s anomalous.
•	Pass only anomalous readings to the next bolt.
Logger Bolt (Output):
•	Print anomalous readings to the console or save to a file.
•	Example log line:
ALERT [High]: Sensor S-101 reported 47.5°C at 10:23:45
Stats Bolt (Optional):
•	Maintain a sliding window of last N readings (e.g., 50).
•	Compute:
•	Average Temperature
•	Count of High / Low Alerts in that window
•	Emit stats every 30 seconds.
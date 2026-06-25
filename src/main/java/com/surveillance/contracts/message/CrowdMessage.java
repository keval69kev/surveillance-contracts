package com.surveillance.contracts.message;

/**
 * Payload published to the {@code surveillance.crowd} Kafka topic and broadcast
 * over the gateway's {@code /ws/crowd} WebSocket.
 */
public class CrowdMessage {

    private String cameraId;
    private long timestamp;
    private int count;
    private String source;

    public CrowdMessage() {
    }

    public CrowdMessage(String cameraId, long timestamp, int count, String source) {
        this.cameraId = cameraId;
        this.timestamp = timestamp;
        this.count = count;
        this.source = source;
    }

    public String getCameraId() { return cameraId; }
    public void setCameraId(String cameraId) { this.cameraId = cameraId; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }

    public int getCount() { return count; }
    public void setCount(int count) { this.count = count; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
}

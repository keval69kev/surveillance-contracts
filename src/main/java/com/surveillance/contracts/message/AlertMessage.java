package com.surveillance.contracts.message;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Payload published to the {@code surveillance.alerts} Kafka topic and broadcast
 * over the gateway's {@code /ws/alerts} WebSocket. Carries the alert id and the
 * snapshot key so the UI can fetch the cropped object image.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AlertMessage {

    private String alertId;
    private String cameraId;
    private String trackedId;
    private String className;
    private long timestamp;
    private String snapshotKey;
    private String message;

    public AlertMessage() {
    }

    public String getAlertId() { return alertId; }
    public void setAlertId(String alertId) { this.alertId = alertId; }

    public String getCameraId() { return cameraId; }
    public void setCameraId(String cameraId) { this.cameraId = cameraId; }

    public String getTrackedId() { return trackedId; }
    public void setTrackedId(String trackedId) { this.trackedId = trackedId; }

    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }

    public String getSnapshotKey() { return snapshotKey; }
    public void setSnapshotKey(String snapshotKey) { this.snapshotKey = snapshotKey; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}

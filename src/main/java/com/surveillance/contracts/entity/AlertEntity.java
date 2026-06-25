package com.surveillance.contracts.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;

/**
 * A persisted abandoned-object alert. Written by streamprocess, read by the gateway.
 * Bounding box is in the model's 640x640 coordinate space.
 */
@Entity
@Table(name = "alert", indexes = {
        @Index(name = "idx_alert_camera_time", columnList = "cameraId, alertTime")
})
public class AlertEntity {

    @Id
    @Column(length = 64)
    private String id;

    @Column(nullable = false, length = 64)
    private String cameraId;

    @Column(length = 64)
    private String trackedId;

    @Column(nullable = false, length = 64)
    private String className;

    /** When the object was first seen (epoch ms). */
    private long firstSeen;

    /** When the abandonment alert fired (epoch ms). */
    private long alertTime;

    private float xMin;
    private float yMin;
    private float xMax;
    private float yMax;

    /** Object-store / filesystem key for the cropped object snapshot JPEG. */
    @Column(length = 256)
    private String snapshotKey;

    /** NEW or ACK. */
    @Column(nullable = false, length = 16)
    private String status = "NEW";

    public AlertEntity() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCameraId() { return cameraId; }
    public void setCameraId(String cameraId) { this.cameraId = cameraId; }

    public String getTrackedId() { return trackedId; }
    public void setTrackedId(String trackedId) { this.trackedId = trackedId; }

    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }

    public long getFirstSeen() { return firstSeen; }
    public void setFirstSeen(long firstSeen) { this.firstSeen = firstSeen; }

    public long getAlertTime() { return alertTime; }
    public void setAlertTime(long alertTime) { this.alertTime = alertTime; }

    public float getxMin() { return xMin; }
    public void setxMin(float xMin) { this.xMin = xMin; }

    public float getyMin() { return yMin; }
    public void setyMin(float yMin) { this.yMin = yMin; }

    public float getxMax() { return xMax; }
    public void setxMax(float xMax) { this.xMax = xMax; }

    public float getyMax() { return yMax; }
    public void setyMax(float yMax) { this.yMax = yMax; }

    public String getSnapshotKey() { return snapshotKey; }
    public void setSnapshotKey(String snapshotKey) { this.snapshotKey = snapshotKey; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

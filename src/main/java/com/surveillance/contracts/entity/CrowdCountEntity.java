package com.surveillance.contracts.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;

/**
 * A persisted crowd-count sample for a camera at a point in time. Written by
 * streamprocess, read by the gateway for the /api/crowd time-series charts.
 */
@Entity
@Table(name = "crowd_count", indexes = {
        @Index(name = "idx_crowd_camera_time", columnList = "cameraId, timestamp")
})
public class CrowdCountEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 64)
    private String cameraId;

    /** Sample time (epoch ms). */
    @Column(name = "timestamp", nullable = false)
    private long timestamp;

    // Maps to the existing "person_count" column in the shared schema.
    @Column(name = "person_count", nullable = false)
    private int count;

    /** Counting strategy that produced this sample: "detector" or "density". */
    @Column(length = 16)
    private String source;

    public CrowdCountEntity() {
    }

    public CrowdCountEntity(String cameraId, long timestamp, int count, String source) {
        this.cameraId = cameraId;
        this.timestamp = timestamp;
        this.count = count;
        this.source = source;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCameraId() { return cameraId; }
    public void setCameraId(String cameraId) { this.cameraId = cameraId; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }

    public int getCount() { return count; }
    public void setCount(int count) { this.count = count; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
}

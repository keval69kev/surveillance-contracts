package com.surveillance.contracts.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * A managed camera. The single source of truth for cameras across the platform: the gateway
 * (surveillance-backend) writes these via the Admin UI; streamprocess reads them and starts /
 * stops processing live. Replaces the static {@code surveillance.cameras[N]} properties.
 */
@Entity
@Table(name = "camera")
public class CameraEntity {

    /** Stable camera id, carried on every frame / alert / crowd / sighting. */
    @Id
    @Column(length = 64)
    private String id;

    @Column(length = 128)
    private String label;

    /** RTSP source url streamprocess connects to. */
    @Column(nullable = false, length = 512)
    private String rtspUrl;

    /** MediaMTX path for browser live view (HLS/WebRTC) + clip playback. Optional. */
    @Column(length = 128)
    private String mediaPath;

    /** Per-camera feature toggles. */
    private boolean reidEnabled;
    private boolean crowdEnabled = true;
    private boolean abandonmentEnabled = true;
    /** Master on/off: when false, streamprocess does not process this camera at all. */
    private boolean enabled = true;

    private long createdAt;
    private long updatedAt;

    public CameraEntity() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }

    public String getRtspUrl() { return rtspUrl; }
    public void setRtspUrl(String rtspUrl) { this.rtspUrl = rtspUrl; }

    public String getMediaPath() { return mediaPath; }
    public void setMediaPath(String mediaPath) { this.mediaPath = mediaPath; }

    public boolean isReidEnabled() { return reidEnabled; }
    public void setReidEnabled(boolean reidEnabled) { this.reidEnabled = reidEnabled; }

    public boolean isCrowdEnabled() { return crowdEnabled; }
    public void setCrowdEnabled(boolean crowdEnabled) { this.crowdEnabled = crowdEnabled; }

    public boolean isAbandonmentEnabled() { return abandonmentEnabled; }
    public void setAbandonmentEnabled(boolean abandonmentEnabled) { this.abandonmentEnabled = abandonmentEnabled; }

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }

    public long getCreatedAt() { return createdAt; }
    public void setCreatedAt(long createdAt) { this.createdAt = createdAt; }

    public long getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(long updatedAt) { this.updatedAt = updatedAt; }
}

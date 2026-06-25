package com.surveillance.contracts.model;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * One continuous appearance of a person on a single camera (a tracklet), stored as a
 * point in the Qdrant {@code person_sightings} collection. {@code personId} is the
 * emergent global identity that links the same person across cameras.
 *
 * This is a plain POJO (no JPA / no Qdrant types) shared by the producer and the
 * gateway. The vector data (reid / cloth embeddings) lives on the Qdrant point, not
 * here; this carries only the payload + identifiers used on both sides.
 */
public class PersonSighting {

    /** Qdrant point id (UUID string). */
    private String id;
    private String personId;
    private String cameraId;
    private String mediaPath;
    private long startTime;
    private long endTime;
    private String snapshotKey;
    private float score;

    /** Pedestrian attributes keyed by {@link SightingFields} ATTR_* names. */
    private Map<String, String> attributes = new LinkedHashMap<>();

    public PersonSighting() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getPersonId() { return personId; }
    public void setPersonId(String personId) { this.personId = personId; }

    public String getCameraId() { return cameraId; }
    public void setCameraId(String cameraId) { this.cameraId = cameraId; }

    public String getMediaPath() { return mediaPath; }
    public void setMediaPath(String mediaPath) { this.mediaPath = mediaPath; }

    public long getStartTime() { return startTime; }
    public void setStartTime(long startTime) { this.startTime = startTime; }

    public long getEndTime() { return endTime; }
    public void setEndTime(long endTime) { this.endTime = endTime; }

    public String getSnapshotKey() { return snapshotKey; }
    public void setSnapshotKey(String snapshotKey) { this.snapshotKey = snapshotKey; }

    public float getScore() { return score; }
    public void setScore(float score) { this.score = score; }

    public Map<String, String> getAttributes() { return attributes; }
    public void setAttributes(Map<String, String> attributes) {
        this.attributes = (attributes != null) ? attributes : new LinkedHashMap<>();
    }
}

package com.surveillance.contracts.model;

/**
 * Single source of truth for the Qdrant {@code person_sightings} collection schema:
 * the named vectors, the payload field names, and the pedestrian-attribute keys.
 *
 * Both the producer (streamprocess, which writes sighting points) and the gateway
 * (surveillance-backend, which reads/searches them) reference these constants so the
 * payload contract can never drift between the two services.
 */
public final class SightingFields {

    private SightingFields() {
    }

    /** Qdrant collection name. */
    public static final String COLLECTION = "person_sightings";

    // ---- Named vectors (both cosine, 512-d by default) ----
    /** OSNet appearance embedding used for cross-camera identity matching. */
    public static final String VECTOR_REID = "reid";
    /** CLIP image embedding (shared space with text) used for cloth-description search. */
    public static final String VECTOR_CLOTH = "cloth";

    // ---- Payload fields ----
    /** Emergent global person id; the grouping key. */
    public static final String PERSON_ID = "personId";
    public static final String CAMERA_ID = "cameraId";
    /** MediaMTX path, used to resolve the recording for clip playback. */
    public static final String MEDIA_PATH = "mediaPath";
    /** Epoch-ms window this appearance was visible — drives clip extraction + match time filter. */
    public static final String START_TIME = "startTime";
    public static final String END_TIME = "endTime";
    /** Snapshot store key for the representative cropped JPEG (thumbnail). */
    public static final String SNAPSHOT_KEY = "snapshotKey";
    /** Best match/quality score for this sighting. */
    public static final String SCORE = "score";

    // ---- Pedestrian attributes (PAR model output) ----
    public static final String ATTR_UPPER_COLOR = "upperColor";
    public static final String ATTR_UPPER_TYPE = "upperType";
    public static final String ATTR_LOWER_COLOR = "lowerColor";
    public static final String ATTR_LOWER_TYPE = "lowerType";
    public static final String ATTR_GENDER = "gender";
    public static final String ATTR_HAS_BAG = "hasBag";
}

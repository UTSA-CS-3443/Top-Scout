package edu.utsa.cs3443.topscout.model.fields;

import com.google.gson.JsonObject;

/**
 * Holds a field whose kind has no class yet (table, summary, resource) exactly
 * as it appeared in the JSON, so loading and saving a project never loses it.
 * It never counts as filled. Replace it with real classes when the Before and
 * After stages are built.
 */
public class RawField extends Field {

    /** The field exactly as it was written in the JSON file. */
    private final JsonObject json;

    /**
     * Constructs a RawField that keeps the original JSON untouched.
     *
     * @param id the unique identifier of the field
     * @param label the display label of the field
     * @param hint the hint or instructional text for the field
     * @param required whether the field is required
     * @param json the original JSON for this field
     */
    public RawField(String id, String label, String hint, boolean required, JsonObject json) {
        super(id, label, hint, required);
        this.json = json;
    }

    /**
     * Retrieves the original JSON, so it can be written back out unchanged.
     *
     * @return the field's original JSON
     */
    public JsonObject getJson() {
        return json;
    }

    /**
     * A RawField is never considered filled, because the app has no screen
     * where the Scout can answer it.
     *
     * @return always false
     */
    @Override
    public boolean isFilled() {
        return false;
    }
}

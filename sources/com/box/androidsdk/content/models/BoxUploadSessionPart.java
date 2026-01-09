package com.box.androidsdk.content.models;

import com.eclipsesource.json.d;
/* loaded from: classes.dex */
public class BoxUploadSessionPart extends BoxJsonObject {
    public static final String FIELD_OFFSET = "offset";
    public static final String FIELD_PART = "part";
    public static final String FIELD_PART_ID = "part_id";
    public static final String FIELD_SHA1 = "sha1";
    public static final String FIELD_SIZE = "size";
    private long offset;
    private String partId;
    private String sha1;
    private long size;

    public BoxUploadSessionPart(d dVar) {
        super(dVar);
    }

    @Override // com.box.androidsdk.content.models.BoxJsonObject
    public void createFromJson(d dVar) {
        if (dVar.z(FIELD_PART) != null) {
            dVar = dVar.z(FIELD_PART).g();
        }
        super.createFromJson(dVar);
    }

    public long getOffset() {
        return getPropertyAsLong("offset").longValue();
    }

    public String getPartId() {
        return getPropertyAsString(FIELD_PART_ID);
    }

    public String getSha1() {
        return getPropertyAsString("sha1");
    }

    public long getSize() {
        return getPropertyAsLong("size").longValue();
    }

    public BoxUploadSessionPart() {
    }
}

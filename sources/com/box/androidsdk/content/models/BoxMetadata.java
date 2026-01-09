package com.box.androidsdk.content.models;

import com.eclipsesource.json.d;
import java.util.List;
/* loaded from: classes.dex */
public class BoxMetadata extends BoxJsonObject {
    public static final String FIELD_PARENT = "parent";
    public static final String FIELD_SCOPE = "scope";
    public static final String FIELD_TEMPLATE = "template";
    private List<String> mMetadataKeys;

    public BoxMetadata() {
    }

    public String getParent() {
        return getPropertyAsString("parent");
    }

    public String getScope() {
        return getPropertyAsString("scope");
    }

    public String getTemplate() {
        return getPropertyAsString("template");
    }

    public BoxMetadata(d dVar) {
        super(dVar);
    }
}

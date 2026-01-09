package com.box.androidsdk.content.models;

import com.eclipsesource.json.d;
/* loaded from: classes.dex */
public class BoxEnterprise extends BoxEntity {
    public static final String FIELD_NAME = "name";
    public static final String TYPE = "enterprise";
    private static final long serialVersionUID = -3453999549970888942L;

    public BoxEnterprise() {
    }

    public String getName() {
        return getPropertyAsString("name");
    }

    public BoxEnterprise(d dVar) {
        super(dVar);
    }
}

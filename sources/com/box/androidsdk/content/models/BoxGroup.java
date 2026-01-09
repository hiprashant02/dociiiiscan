package com.box.androidsdk.content.models;

import com.eclipsesource.json.d;
/* loaded from: classes.dex */
public class BoxGroup extends BoxCollaborator {
    public static final String TYPE = "group";
    private static final long serialVersionUID = 5872741782856508553L;

    public BoxGroup() {
    }

    public static BoxGroup createFromId(String str) {
        d dVar = new d();
        dVar.y("id", str);
        dVar.y("type", BoxUser.TYPE);
        return new BoxGroup(dVar);
    }

    public BoxGroup(d dVar) {
        super(dVar);
    }
}

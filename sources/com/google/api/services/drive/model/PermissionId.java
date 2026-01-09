package com.google.api.services.drive.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
/* loaded from: classes3.dex */
public final class PermissionId extends GenericJson {
    @Key

    /* renamed from: id  reason: collision with root package name */
    private String f18147id;
    @Key
    private String kind;

    public String getId() {
        return this.f18147id;
    }

    public String getKind() {
        return this.kind;
    }

    public PermissionId setId(String str) {
        this.f18147id = str;
        return this;
    }

    public PermissionId setKind(String str) {
        this.kind = str;
        return this;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public PermissionId set(String str, Object obj) {
        return (PermissionId) super.set(str, obj);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public PermissionId clone() {
        return (PermissionId) super.clone();
    }
}

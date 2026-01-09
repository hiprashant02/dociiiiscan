package com.google.api.services.drive.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
/* loaded from: classes3.dex */
public final class ParentReference extends GenericJson {
    @Key

    /* renamed from: id  reason: collision with root package name */
    private String f18145id;
    @Key
    private Boolean isRoot;
    @Key
    private String kind;
    @Key
    private String parentLink;
    @Key
    private String selfLink;

    public String getId() {
        return this.f18145id;
    }

    public Boolean getIsRoot() {
        return this.isRoot;
    }

    public String getKind() {
        return this.kind;
    }

    public String getParentLink() {
        return this.parentLink;
    }

    public String getSelfLink() {
        return this.selfLink;
    }

    public ParentReference setId(String str) {
        this.f18145id = str;
        return this;
    }

    public ParentReference setIsRoot(Boolean bool) {
        this.isRoot = bool;
        return this;
    }

    public ParentReference setKind(String str) {
        this.kind = str;
        return this;
    }

    public ParentReference setParentLink(String str) {
        this.parentLink = str;
        return this;
    }

    public ParentReference setSelfLink(String str) {
        this.selfLink = str;
        return this;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public ParentReference set(String str, Object obj) {
        return (ParentReference) super.set(str, obj);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public ParentReference clone() {
        return (ParentReference) super.clone();
    }
}

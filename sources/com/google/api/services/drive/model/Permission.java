package com.google.api.services.drive.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import java.util.List;
/* loaded from: classes3.dex */
public final class Permission extends GenericJson {
    @Key
    private List<String> additionalRoles;
    @Key
    private String authKey;
    @Key
    private String domain;
    @Key
    private String emailAddress;
    @Key
    private String etag;
    @Key

    /* renamed from: id  reason: collision with root package name */
    private String f18146id;
    @Key
    private String kind;
    @Key
    private String name;
    @Key
    private String photoLink;
    @Key
    private String role;
    @Key
    private String selfLink;
    @Key
    private String type;
    @Key
    private String value;
    @Key
    private Boolean withLink;

    public List<String> getAdditionalRoles() {
        return this.additionalRoles;
    }

    public String getAuthKey() {
        return this.authKey;
    }

    public String getDomain() {
        return this.domain;
    }

    public String getEmailAddress() {
        return this.emailAddress;
    }

    public String getEtag() {
        return this.etag;
    }

    public String getId() {
        return this.f18146id;
    }

    public String getKind() {
        return this.kind;
    }

    public String getName() {
        return this.name;
    }

    public String getPhotoLink() {
        return this.photoLink;
    }

    public String getRole() {
        return this.role;
    }

    public String getSelfLink() {
        return this.selfLink;
    }

    public String getType() {
        return this.type;
    }

    public String getValue() {
        return this.value;
    }

    public Boolean getWithLink() {
        return this.withLink;
    }

    public Permission setAdditionalRoles(List<String> list) {
        this.additionalRoles = list;
        return this;
    }

    public Permission setAuthKey(String str) {
        this.authKey = str;
        return this;
    }

    public Permission setDomain(String str) {
        this.domain = str;
        return this;
    }

    public Permission setEmailAddress(String str) {
        this.emailAddress = str;
        return this;
    }

    public Permission setEtag(String str) {
        this.etag = str;
        return this;
    }

    public Permission setId(String str) {
        this.f18146id = str;
        return this;
    }

    public Permission setKind(String str) {
        this.kind = str;
        return this;
    }

    public Permission setName(String str) {
        this.name = str;
        return this;
    }

    public Permission setPhotoLink(String str) {
        this.photoLink = str;
        return this;
    }

    public Permission setRole(String str) {
        this.role = str;
        return this;
    }

    public Permission setSelfLink(String str) {
        this.selfLink = str;
        return this;
    }

    public Permission setType(String str) {
        this.type = str;
        return this;
    }

    public Permission setValue(String str) {
        this.value = str;
        return this;
    }

    public Permission setWithLink(Boolean bool) {
        this.withLink = bool;
        return this;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public Permission set(String str, Object obj) {
        return (Permission) super.set(str, obj);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public Permission clone() {
        return (Permission) super.clone();
    }
}

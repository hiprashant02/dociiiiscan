package com.google.api.services.drive.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.json.JsonString;
import com.google.api.client.util.DateTime;
import com.google.api.client.util.Key;
/* loaded from: classes3.dex */
public final class Change extends GenericJson {
    @Key
    private Boolean deleted;
    @Key
    private File file;
    @Key
    private String fileId;
    @JsonString
    @Key

    /* renamed from: id  reason: collision with root package name */
    private Long f18141id;
    @Key
    private String kind;
    @Key
    private DateTime modificationDate;
    @Key
    private String selfLink;

    public Boolean getDeleted() {
        return this.deleted;
    }

    public File getFile() {
        return this.file;
    }

    public String getFileId() {
        return this.fileId;
    }

    public Long getId() {
        return this.f18141id;
    }

    public String getKind() {
        return this.kind;
    }

    public DateTime getModificationDate() {
        return this.modificationDate;
    }

    public String getSelfLink() {
        return this.selfLink;
    }

    public Change setDeleted(Boolean bool) {
        this.deleted = bool;
        return this;
    }

    public Change setFile(File file) {
        this.file = file;
        return this;
    }

    public Change setFileId(String str) {
        this.fileId = str;
        return this;
    }

    public Change setId(Long l10) {
        this.f18141id = l10;
        return this;
    }

    public Change setKind(String str) {
        this.kind = str;
        return this;
    }

    public Change setModificationDate(DateTime dateTime) {
        this.modificationDate = dateTime;
        return this;
    }

    public Change setSelfLink(String str) {
        this.selfLink = str;
        return this;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public Change set(String str, Object obj) {
        return (Change) super.set(str, obj);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public Change clone() {
        return (Change) super.clone();
    }
}

package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CopyNotebookModel implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32581a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32582b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: c  reason: collision with root package name */
    public String f32583c;
    @a
    @c(alternate = {"CreatedByIdentity"}, value = "createdByIdentity")

    /* renamed from: d  reason: collision with root package name */
    public IdentitySet f32584d;
    @a
    @c(alternate = {"CreatedTime"}, value = "createdTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f32585e;
    @a
    @c(alternate = {"Id"}, value = "id")

    /* renamed from: f  reason: collision with root package name */
    public String f32586f;
    @a
    @c(alternate = {"IsDefault"}, value = "isDefault")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f32587g;
    @a
    @c(alternate = {"IsShared"}, value = "isShared")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f32588h;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: i  reason: collision with root package name */
    public String f32589i;
    @a
    @c(alternate = {"LastModifiedByIdentity"}, value = "lastModifiedByIdentity")

    /* renamed from: j  reason: collision with root package name */
    public IdentitySet f32590j;
    @a
    @c(alternate = {"LastModifiedTime"}, value = "lastModifiedTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f32591k;
    @a
    @c(alternate = {"Links"}, value = "links")

    /* renamed from: l  reason: collision with root package name */
    public NotebookLinks f32592l;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: m  reason: collision with root package name */
    public String f32593m;
    @a
    @c(alternate = {"SectionGroupsUrl"}, value = "sectionGroupsUrl")

    /* renamed from: n  reason: collision with root package name */
    public String f32594n;
    @a
    @c(alternate = {"SectionsUrl"}, value = "sectionsUrl")

    /* renamed from: o  reason: collision with root package name */
    public String f32595o;
    @a
    @c(alternate = {"Self"}, value = "self")

    /* renamed from: p  reason: collision with root package name */
    public String f32596p;
    @a
    @c(alternate = {"UserRole"}, value = "userRole")

    /* renamed from: q  reason: collision with root package name */
    public OnenoteUserRole f32597q;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32582b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SharingDetail implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37060a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37061b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"SharedBy"}, value = "sharedBy")

    /* renamed from: c  reason: collision with root package name */
    public InsightIdentity f37062c;
    @a
    @c(alternate = {"SharedDateTime"}, value = "sharedDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f37063d;
    @a
    @c(alternate = {"SharingReference"}, value = "sharingReference")

    /* renamed from: e  reason: collision with root package name */
    public ResourceReference f37064e;
    @a
    @c(alternate = {"SharingSubject"}, value = "sharingSubject")

    /* renamed from: f  reason: collision with root package name */
    public String f37065f;
    @a
    @c(alternate = {"SharingType"}, value = "sharingType")

    /* renamed from: g  reason: collision with root package name */
    public String f37066g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37061b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

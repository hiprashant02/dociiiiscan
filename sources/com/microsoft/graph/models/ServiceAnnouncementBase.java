package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ServiceAnnouncementBase extends Entity {
    @a
    @c(alternate = {"Details"}, value = "details")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<KeyValuePair> f36849d;
    @a
    @c(alternate = {"EndDateTime"}, value = "endDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f36850e;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f36851f;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f36852g;
    @a
    @c(alternate = {"Title"}, value = b9.h.D0)

    /* renamed from: h  reason: collision with root package name */
    public String f36853h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

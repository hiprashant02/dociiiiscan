package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.c9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Location implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34515a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34516b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Address"}, value = "address")

    /* renamed from: c  reason: collision with root package name */
    public PhysicalAddress f34517c;
    @a
    @c(alternate = {"Coordinates"}, value = c9.f23822f)

    /* renamed from: d  reason: collision with root package name */
    public OutlookGeoCoordinates f34518d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f34519e;
    @a
    @c(alternate = {"LocationEmailAddress"}, value = "locationEmailAddress")

    /* renamed from: f  reason: collision with root package name */
    public String f34520f;
    @a
    @c(alternate = {"LocationType"}, value = "locationType")

    /* renamed from: g  reason: collision with root package name */
    public LocationType f34521g;
    @a
    @c(alternate = {"LocationUri"}, value = "locationUri")

    /* renamed from: h  reason: collision with root package name */
    public String f34522h;
    @a
    @c(alternate = {"UniqueId"}, value = "uniqueId")

    /* renamed from: i  reason: collision with root package name */
    public String f34523i;
    @a
    @c(alternate = {"UniqueIdType"}, value = "uniqueIdType")

    /* renamed from: j  reason: collision with root package name */
    public LocationUniqueIdType f34524j;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34516b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

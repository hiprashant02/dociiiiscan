package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class GeoCoordinates implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33866a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33867b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Altitude"}, value = "altitude")

    /* renamed from: c  reason: collision with root package name */
    public Double f33868c;
    @a
    @c(alternate = {"Latitude"}, value = "latitude")

    /* renamed from: d  reason: collision with root package name */
    public Double f33869d;
    @a
    @c(alternate = {"Longitude"}, value = "longitude")

    /* renamed from: e  reason: collision with root package name */
    public Double f33870e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33867b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

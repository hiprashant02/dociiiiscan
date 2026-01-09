package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OutlookGeoCoordinates implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35492a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35493b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Accuracy"}, value = "accuracy")

    /* renamed from: c  reason: collision with root package name */
    public Double f35494c;
    @a
    @c(alternate = {"Altitude"}, value = "altitude")

    /* renamed from: d  reason: collision with root package name */
    public Double f35495d;
    @a
    @c(alternate = {"AltitudeAccuracy"}, value = "altitudeAccuracy")

    /* renamed from: e  reason: collision with root package name */
    public Double f35496e;
    @a
    @c(alternate = {"Latitude"}, value = "latitude")

    /* renamed from: f  reason: collision with root package name */
    public Double f35497f;
    @a
    @c(alternate = {"Longitude"}, value = "longitude")

    /* renamed from: g  reason: collision with root package name */
    public Double f35498g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35493b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

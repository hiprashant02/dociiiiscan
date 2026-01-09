package com.microsoft.graph.models;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceGeoLocation implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33077a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33078b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Altitude"}, value = "altitude")

    /* renamed from: c  reason: collision with root package name */
    public Double f33079c;
    @a
    @c(alternate = {"Heading"}, value = "heading")

    /* renamed from: d  reason: collision with root package name */
    public Double f33080d;
    @a
    @c(alternate = {"HorizontalAccuracy"}, value = "horizontalAccuracy")

    /* renamed from: e  reason: collision with root package name */
    public Double f33081e;
    @a
    @c(alternate = {"LastCollectedDateTime"}, value = "lastCollectedDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f33082f;
    @a
    @c(alternate = {"Latitude"}, value = "latitude")

    /* renamed from: g  reason: collision with root package name */
    public Double f33083g;
    @a
    @c(alternate = {"Longitude"}, value = "longitude")

    /* renamed from: h  reason: collision with root package name */
    public Double f33084h;
    @a
    @c(alternate = {"Speed"}, value = "speed")

    /* renamed from: i  reason: collision with root package name */
    public Double f33085i;
    @a
    @c(alternate = {"VerticalAccuracy"}, value = FusedLocationProviderClient.KEY_VERTICAL_ACCURACY)

    /* renamed from: j  reason: collision with root package name */
    public Double f33086j;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33078b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SignInLocation implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37135a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37136b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"City"}, value = "city")

    /* renamed from: c  reason: collision with root package name */
    public String f37137c;
    @a
    @c(alternate = {"CountryOrRegion"}, value = "countryOrRegion")

    /* renamed from: d  reason: collision with root package name */
    public String f37138d;
    @a
    @c(alternate = {"GeoCoordinates"}, value = "geoCoordinates")

    /* renamed from: e  reason: collision with root package name */
    public GeoCoordinates f37139e;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: f  reason: collision with root package name */
    public String f37140f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37136b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

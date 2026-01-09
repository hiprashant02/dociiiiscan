package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PrinterLocation implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36057a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36058b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AltitudeInMeters"}, value = "altitudeInMeters")

    /* renamed from: c  reason: collision with root package name */
    public Integer f36059c;
    @a
    @c(alternate = {"Building"}, value = "building")

    /* renamed from: d  reason: collision with root package name */
    public String f36060d;
    @a
    @c(alternate = {"City"}, value = "city")

    /* renamed from: e  reason: collision with root package name */
    public String f36061e;
    @a
    @c(alternate = {"CountryOrRegion"}, value = "countryOrRegion")

    /* renamed from: f  reason: collision with root package name */
    public String f36062f;
    @a
    @c(alternate = {"Floor"}, value = "floor")

    /* renamed from: g  reason: collision with root package name */
    public String f36063g;
    @a
    @c(alternate = {"FloorDescription"}, value = "floorDescription")

    /* renamed from: h  reason: collision with root package name */
    public String f36064h;
    @a
    @c(alternate = {"Latitude"}, value = "latitude")

    /* renamed from: i  reason: collision with root package name */
    public Double f36065i;
    @a
    @c(alternate = {"Longitude"}, value = "longitude")

    /* renamed from: j  reason: collision with root package name */
    public Double f36066j;
    @a
    @c(alternate = {"Organization"}, value = "organization")

    /* renamed from: k  reason: collision with root package name */
    public java.util.List<String> f36067k;
    @a
    @c(alternate = {"PostalCode"}, value = "postalCode")

    /* renamed from: l  reason: collision with root package name */
    public String f36068l;
    @a
    @c(alternate = {"RoomDescription"}, value = "roomDescription")

    /* renamed from: m  reason: collision with root package name */
    public String f36069m;
    @a
    @c(alternate = {"RoomName"}, value = "roomName")

    /* renamed from: n  reason: collision with root package name */
    public String f36070n;
    @a
    @c(alternate = {"Site"}, value = "site")

    /* renamed from: o  reason: collision with root package name */
    public String f36071o;
    @a
    @c(alternate = {"StateOrProvince"}, value = "stateOrProvince")

    /* renamed from: p  reason: collision with root package name */
    public String f36072p;
    @a
    @c(alternate = {"StreetAddress"}, value = "streetAddress")

    /* renamed from: q  reason: collision with root package name */
    public String f36073q;
    @a
    @c(alternate = {"Subdivision"}, value = "subdivision")

    /* renamed from: r  reason: collision with root package name */
    public java.util.List<String> f36074r;
    @a
    @c(alternate = {"Subunit"}, value = "subunit")

    /* renamed from: s  reason: collision with root package name */
    public java.util.List<String> f36075s;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36058b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

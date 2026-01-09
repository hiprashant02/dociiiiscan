package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PhysicalOfficeAddress implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35703a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35704b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"City"}, value = "city")

    /* renamed from: c  reason: collision with root package name */
    public String f35705c;
    @a
    @c(alternate = {"CountryOrRegion"}, value = "countryOrRegion")

    /* renamed from: d  reason: collision with root package name */
    public String f35706d;
    @a
    @c(alternate = {"OfficeLocation"}, value = "officeLocation")

    /* renamed from: e  reason: collision with root package name */
    public String f35707e;
    @a
    @c(alternate = {"PostalCode"}, value = "postalCode")

    /* renamed from: f  reason: collision with root package name */
    public String f35708f;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: g  reason: collision with root package name */
    public String f35709g;
    @a
    @c(alternate = {"Street"}, value = "street")

    /* renamed from: h  reason: collision with root package name */
    public String f35710h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35704b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

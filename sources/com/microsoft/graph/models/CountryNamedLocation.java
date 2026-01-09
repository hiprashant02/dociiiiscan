package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CountryNamedLocation extends NamedLocation {
    @a
    @c(alternate = {"CountriesAndRegions"}, value = "countriesAndRegions")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<String> f32598g;
    @a
    @c(alternate = {"CountryLookupMethod"}, value = "countryLookupMethod")

    /* renamed from: h  reason: collision with root package name */
    public CountryLookupMethodType f32599h;
    @a
    @c(alternate = {"IncludeUnknownCountriesAndRegions"}, value = "includeUnknownCountriesAndRegions")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f32600i;

    @Override // com.microsoft.graph.models.NamedLocation, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

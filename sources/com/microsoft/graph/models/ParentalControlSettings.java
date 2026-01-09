package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ParentalControlSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35511a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35512b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CountriesBlockedForMinors"}, value = "countriesBlockedForMinors")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<String> f35513c;
    @a
    @c(alternate = {"LegalAgeGroupRule"}, value = "legalAgeGroupRule")

    /* renamed from: d  reason: collision with root package name */
    public String f35514d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35512b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IpNamedLocation extends NamedLocation {
    @a
    @c(alternate = {"IpRanges"}, value = "ipRanges")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<IpRange> f34320g;
    @a
    @c(alternate = {"IsTrusted"}, value = "isTrusted")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f34321h;

    @Override // com.microsoft.graph.models.NamedLocation, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

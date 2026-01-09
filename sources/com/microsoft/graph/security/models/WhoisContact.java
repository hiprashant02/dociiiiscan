package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.models.PhysicalAddress;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WhoisContact implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f40056a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f40057b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Address"}, value = "address")

    /* renamed from: c  reason: collision with root package name */
    public PhysicalAddress f40058c;
    @a
    @c(alternate = {"Email"}, value = "email")

    /* renamed from: d  reason: collision with root package name */
    public String f40059d;
    @a
    @c(alternate = {"Fax"}, value = "fax")

    /* renamed from: e  reason: collision with root package name */
    public String f40060e;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: f  reason: collision with root package name */
    public String f40061f;
    @a
    @c(alternate = {"Organization"}, value = "organization")

    /* renamed from: g  reason: collision with root package name */
    public String f40062g;
    @a
    @c(alternate = {"Telephone"}, value = "telephone")

    /* renamed from: h  reason: collision with root package name */
    public String f40063h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f40057b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

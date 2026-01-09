package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Admin implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31072a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31073b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Edge"}, value = "edge")

    /* renamed from: c  reason: collision with root package name */
    public Edge f31074c;
    @a
    @c(alternate = {"Sharepoint"}, value = "sharepoint")

    /* renamed from: d  reason: collision with root package name */
    public Sharepoint f31075d;
    @a
    @c(alternate = {"ServiceAnnouncement"}, value = "serviceAnnouncement")

    /* renamed from: e  reason: collision with root package name */
    public ServiceAnnouncement f31076e;
    @a
    @c(alternate = {"People"}, value = "people")

    /* renamed from: f  reason: collision with root package name */
    public PeopleAdminSettings f31077f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31073b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

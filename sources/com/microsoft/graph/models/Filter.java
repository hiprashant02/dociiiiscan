package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Filter implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33823a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33824b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CategoryFilterGroups"}, value = "categoryFilterGroups")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<FilterGroup> f33825c;
    @a
    @c(alternate = {"Groups"}, value = "groups")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<FilterGroup> f33826d;
    @a
    @c(alternate = {"InputFilterGroups"}, value = "inputFilterGroups")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<FilterGroup> f33827e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33824b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

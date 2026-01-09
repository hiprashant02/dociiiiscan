package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class FolderView implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33847a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33848b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"SortBy"}, value = "sortBy")

    /* renamed from: c  reason: collision with root package name */
    public String f33849c;
    @a
    @c(alternate = {"SortOrder"}, value = "sortOrder")

    /* renamed from: d  reason: collision with root package name */
    public String f33850d;
    @a
    @c(alternate = {"ViewType"}, value = "viewType")

    /* renamed from: e  reason: collision with root package name */
    public String f33851e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33848b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

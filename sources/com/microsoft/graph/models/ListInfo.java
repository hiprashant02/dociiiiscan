package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ListInfo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34488a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34489b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ContentTypesEnabled"}, value = "contentTypesEnabled")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f34490c;
    @a
    @c(alternate = {"Hidden"}, value = "hidden")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f34491d;
    @a
    @c(alternate = {"Template"}, value = "template")

    /* renamed from: e  reason: collision with root package name */
    public String f34492e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34489b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

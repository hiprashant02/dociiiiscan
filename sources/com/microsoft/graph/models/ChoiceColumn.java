package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ChoiceColumn implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32265a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32266b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AllowTextEntry"}, value = "allowTextEntry")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f32267c;
    @a
    @c(alternate = {"Choices"}, value = "choices")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<String> f32268d;
    @a
    @c(alternate = {"DisplayAs"}, value = "displayAs")

    /* renamed from: e  reason: collision with root package name */
    public String f32269e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32266b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ContentTypeInfo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32537a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32538b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Id"}, value = "id")

    /* renamed from: c  reason: collision with root package name */
    public String f32539c;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: d  reason: collision with root package name */
    public String f32540d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32538b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

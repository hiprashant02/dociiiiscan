package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DateTimeColumn implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32722a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32723b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DisplayAs"}, value = "displayAs")

    /* renamed from: c  reason: collision with root package name */
    public String f32724c;
    @a
    @c(alternate = {"Format"}, value = "format")

    /* renamed from: d  reason: collision with root package name */
    public String f32725d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32723b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

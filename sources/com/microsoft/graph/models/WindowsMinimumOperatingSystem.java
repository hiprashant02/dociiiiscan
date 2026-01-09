package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WindowsMinimumOperatingSystem implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39010a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39011b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"V10_0"}, value = "v10_0")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f39012c;
    @a
    @c(alternate = {"V8_0"}, value = "v8_0")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f39013d;
    @a
    @c(alternate = {"V8_1"}, value = "v8_1")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f39014e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39011b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

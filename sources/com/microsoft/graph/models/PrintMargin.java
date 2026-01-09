package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PrintMargin implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35949a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35950b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Bottom"}, value = "bottom")

    /* renamed from: c  reason: collision with root package name */
    public Integer f35951c;
    @a
    @c(alternate = {"Left"}, value = "left")

    /* renamed from: d  reason: collision with root package name */
    public Integer f35952d;
    @a
    @c(alternate = {"Right"}, value = "right")

    /* renamed from: e  reason: collision with root package name */
    public Integer f35953e;
    @a
    @c(alternate = {"Top"}, value = "top")

    /* renamed from: f  reason: collision with root package name */
    public Integer f35954f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35950b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

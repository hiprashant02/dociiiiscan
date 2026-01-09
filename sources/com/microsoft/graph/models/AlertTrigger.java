package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AlertTrigger implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31168a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31169b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: c  reason: collision with root package name */
    public String f31170c;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: d  reason: collision with root package name */
    public String f31171d;
    @a
    @c(alternate = {"Value"}, value = "value")

    /* renamed from: e  reason: collision with root package name */
    public String f31172e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31169b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

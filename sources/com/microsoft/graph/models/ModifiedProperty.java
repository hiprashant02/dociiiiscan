package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ModifiedProperty implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35134a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35135b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: c  reason: collision with root package name */
    public String f35136c;
    @a
    @c(alternate = {"NewValue"}, value = "newValue")

    /* renamed from: d  reason: collision with root package name */
    public String f35137d;
    @a
    @c(alternate = {"OldValue"}, value = "oldValue")

    /* renamed from: e  reason: collision with root package name */
    public String f35138e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35135b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class LobbyBypassSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34501a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34502b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"IsDialInBypassEnabled"}, value = "isDialInBypassEnabled")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f34503c;
    @a
    @c(alternate = {"Scope"}, value = "scope")

    /* renamed from: d  reason: collision with root package name */
    public LobbyBypassScope f34504d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34502b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

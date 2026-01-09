package com.microsoft.graph.serializer;

import java.lang.reflect.Type;
import java.math.BigDecimal;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class c0 implements com.google.gson.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ng.b f40083a;

    public /* synthetic */ c0(ng.b bVar) {
        this.f40083a = bVar;
    }

    @Override // com.google.gson.h
    public final Object deserialize(com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        BigDecimal G;
        G = e0.G(this.f40083a, iVar, type, gVar);
        return G;
    }
}

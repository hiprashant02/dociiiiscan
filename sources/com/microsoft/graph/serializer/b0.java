package com.microsoft.graph.serializer;

import java.lang.reflect.Type;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class b0 implements com.google.gson.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ng.b f40081a;

    public /* synthetic */ b0(ng.b bVar) {
        this.f40081a = bVar;
    }

    @Override // com.google.gson.h
    public final Object deserialize(com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        String F;
        F = e0.F(this.f40081a, iVar, type, gVar);
        return F;
    }
}

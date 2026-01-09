package com.microsoft.graph.serializer;

import java.lang.reflect.Type;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class o implements com.google.gson.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ng.b f40099a;

    public /* synthetic */ o(ng.b bVar) {
        this.f40099a = bVar;
    }

    @Override // com.google.gson.h
    public final Object deserialize(com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        byte[] M;
        M = e0.M(this.f40099a, iVar, type, gVar);
        return M;
    }
}

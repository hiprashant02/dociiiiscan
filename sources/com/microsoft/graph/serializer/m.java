package com.microsoft.graph.serializer;

import java.lang.reflect.Type;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class m implements com.google.gson.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ng.b f40097a;

    public /* synthetic */ m(ng.b bVar) {
        this.f40097a = bVar;
    }

    @Override // com.google.gson.h
    public final Object deserialize(com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        Float L;
        L = e0.L(this.f40097a, iVar, type, gVar);
        return L;
    }
}

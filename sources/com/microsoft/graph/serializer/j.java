package com.microsoft.graph.serializer;

import java.lang.reflect.Type;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class j implements com.google.gson.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ng.b f40092a;

    public /* synthetic */ j(ng.b bVar) {
        this.f40092a = bVar;
    }

    @Override // com.google.gson.h
    public final Object deserialize(com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        Long I;
        I = e0.I(this.f40092a, iVar, type, gVar);
        return I;
    }
}

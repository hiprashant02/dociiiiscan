package com.microsoft.graph.serializer;

import java.lang.reflect.Type;
import java.util.EnumSet;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class s implements com.google.gson.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f40102a;

    public /* synthetic */ s(h hVar) {
        this.f40102a = hVar;
    }

    @Override // com.google.gson.h
    public final Object deserialize(com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        EnumSet Q;
        Q = e0.Q(this.f40102a, iVar, type, gVar);
        return Q;
    }
}

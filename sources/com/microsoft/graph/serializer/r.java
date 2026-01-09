package com.microsoft.graph.serializer;

import java.lang.reflect.Type;
import java.util.EnumSet;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class r implements com.google.gson.o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f40101a;

    public /* synthetic */ r(h hVar) {
        this.f40101a = hVar;
    }

    @Override // com.google.gson.o
    public final com.google.gson.i serialize(Object obj, Type type, com.google.gson.n nVar) {
        com.google.gson.i P;
        P = e0.P(this.f40101a, (EnumSet) obj, type, nVar);
        return P;
    }
}

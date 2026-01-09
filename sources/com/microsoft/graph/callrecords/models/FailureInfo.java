package com.microsoft.graph.callrecords.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class FailureInfo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30343a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30344b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Reason"}, value = "reason")

    /* renamed from: c  reason: collision with root package name */
    public String f30345c;
    @a
    @c(alternate = {"Stage"}, value = b9.h.f23640q)

    /* renamed from: d  reason: collision with root package name */
    public FailureStage f30346d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30344b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

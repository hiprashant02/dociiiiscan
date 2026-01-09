package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AlteredQueryToken implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31179a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31180b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Length"}, value = "length")

    /* renamed from: c  reason: collision with root package name */
    public Integer f31181c;
    @a
    @c(alternate = {"Offset"}, value = "offset")

    /* renamed from: d  reason: collision with root package name */
    public Integer f31182d;
    @a
    @c(alternate = {"Suggestion"}, value = "suggestion")

    /* renamed from: e  reason: collision with root package name */
    public String f31183e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31180b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

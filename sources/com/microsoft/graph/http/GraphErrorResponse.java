package com.microsoft.graph.http;

import com.google.gson.k;
import com.microsoft.graph.serializer.a;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.Objects;
import kg.i;
import md.c;
/* loaded from: classes4.dex */
public class GraphErrorResponse implements f0 {

    /* renamed from: a  reason: collision with root package name */
    private a f30556a = new a(this);
    @md.a
    @c("error")

    /* renamed from: b  reason: collision with root package name */
    public i f30557b;
    @md.a(deserialize = false, serialize = false)

    /* renamed from: c  reason: collision with root package name */
    public k f30558c;

    @Override // com.microsoft.graph.serializer.f0
    public final a c() {
        return this.f30556a;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        Objects.requireNonNull(kVar, "parameter json cannot be null");
        this.f30558c = kVar;
    }
}

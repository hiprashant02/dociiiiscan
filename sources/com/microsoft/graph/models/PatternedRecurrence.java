package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PatternedRecurrence implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35568a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35569b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Pattern"}, value = "pattern")

    /* renamed from: c  reason: collision with root package name */
    public RecurrencePattern f35570c;
    @a
    @c(alternate = {"Range"}, value = "range")

    /* renamed from: d  reason: collision with root package name */
    public RecurrenceRange f35571d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35569b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

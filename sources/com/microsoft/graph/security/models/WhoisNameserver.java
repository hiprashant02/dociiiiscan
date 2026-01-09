package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WhoisNameserver implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f40064a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f40065b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"FirstSeenDateTime"}, value = "firstSeenDateTime")

    /* renamed from: c  reason: collision with root package name */
    public OffsetDateTime f40066c;
    @a
    @c(alternate = {"LastSeenDateTime"}, value = "lastSeenDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f40067d;
    @a
    @c(alternate = {"Host"}, value = "host")

    /* renamed from: e  reason: collision with root package name */
    public Host f40068e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f40065b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

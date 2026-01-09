package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class HostPortComponent implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39676a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39677b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"FirstSeenDateTime"}, value = "firstSeenDateTime")

    /* renamed from: c  reason: collision with root package name */
    public OffsetDateTime f39678c;
    @a
    @c(alternate = {"IsRecent"}, value = "isRecent")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f39679d;
    @a
    @c(alternate = {"LastSeenDateTime"}, value = "lastSeenDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f39680e;
    @a
    @c(alternate = {"Component"}, value = "component")

    /* renamed from: f  reason: collision with root package name */
    public HostComponent f39681f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39677b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

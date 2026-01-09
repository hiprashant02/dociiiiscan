package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class HostPortBanner implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39669a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39670b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Banner"}, value = "banner")

    /* renamed from: c  reason: collision with root package name */
    public String f39671c;
    @a
    @c(alternate = {"FirstSeenDateTime"}, value = "firstSeenDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f39672d;
    @a
    @c(alternate = {"LastSeenDateTime"}, value = "lastSeenDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f39673e;
    @a
    @c(alternate = {"ScanProtocol"}, value = "scanProtocol")

    /* renamed from: f  reason: collision with root package name */
    public String f39674f;
    @a
    @c(alternate = {"TimesObserved"}, value = "timesObserved")

    /* renamed from: g  reason: collision with root package name */
    public Integer f39675g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39670b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OsVersionCount implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35485a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35486b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DeviceCount"}, value = "deviceCount")

    /* renamed from: c  reason: collision with root package name */
    public Integer f35487c;
    @a
    @c(alternate = {"LastUpdateDateTime"}, value = "lastUpdateDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f35488d;
    @a
    @c(alternate = {"OsVersion"}, value = "osVersion")

    /* renamed from: e  reason: collision with root package name */
    public String f35489e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35486b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

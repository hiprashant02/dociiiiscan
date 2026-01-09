package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class LicenseUnitsDetail implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34468a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34469b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Enabled"}, value = "enabled")

    /* renamed from: c  reason: collision with root package name */
    public Integer f34470c;
    @a
    @c(alternate = {"LockedOut"}, value = "lockedOut")

    /* renamed from: d  reason: collision with root package name */
    public Integer f34471d;
    @a
    @c(alternate = {"Suspended"}, value = "suspended")

    /* renamed from: e  reason: collision with root package name */
    public Integer f34472e;
    @a
    @c(alternate = {"Warning"}, value = "warning")

    /* renamed from: f  reason: collision with root package name */
    public Integer f34473f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34469b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

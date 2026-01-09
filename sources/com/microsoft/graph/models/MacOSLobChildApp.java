package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MacOSLobChildApp implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34608a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34609b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"BuildNumber"}, value = "buildNumber")

    /* renamed from: c  reason: collision with root package name */
    public String f34610c;
    @a
    @c(alternate = {"BundleId"}, value = "bundleId")

    /* renamed from: d  reason: collision with root package name */
    public String f34611d;
    @a
    @c(alternate = {"VersionNumber"}, value = "versionNumber")

    /* renamed from: e  reason: collision with root package name */
    public String f34612e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34609b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

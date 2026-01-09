package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IosHomeScreenFolderPage implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34230a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34231b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Apps"}, value = "apps")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<IosHomeScreenApp> f34232c;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f34233d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34231b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

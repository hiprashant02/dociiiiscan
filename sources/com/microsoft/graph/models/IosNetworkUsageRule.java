package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IosNetworkUsageRule implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34262a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34263b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CellularDataBlocked"}, value = "cellularDataBlocked")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f34264c;
    @a
    @c(alternate = {"CellularDataBlockWhenRoaming"}, value = "cellularDataBlockWhenRoaming")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f34265d;
    @a
    @c(alternate = {"ManagedApps"}, value = "managedApps")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<AppListItem> f34266e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34263b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

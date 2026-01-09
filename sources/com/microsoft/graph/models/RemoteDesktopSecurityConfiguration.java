package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.TargetDeviceGroupCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RemoteDesktopSecurityConfiguration extends Entity {
    @a
    @c(alternate = {"IsRemoteDesktopProtocolEnabled"}, value = "isRemoteDesktopProtocolEnabled")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f36367d;
    @a
    @c(alternate = {"TargetDeviceGroups"}, value = "targetDeviceGroups")

    /* renamed from: e  reason: collision with root package name */
    public TargetDeviceGroupCollectionPage f36368e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("targetDeviceGroups")) {
            this.f36368e = (TargetDeviceGroupCollectionPage) g0Var.b(kVar.s("targetDeviceGroups"), TargetDeviceGroupCollectionPage.class);
        }
    }
}

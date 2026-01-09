package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Win32LobAppInstallExperience implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38634a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38635b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DeviceRestartBehavior"}, value = "deviceRestartBehavior")

    /* renamed from: c  reason: collision with root package name */
    public Win32LobAppRestartBehavior f38636c;
    @a
    @c(alternate = {"RunAsAccount"}, value = "runAsAccount")

    /* renamed from: d  reason: collision with root package name */
    public RunAsAccountType f38637d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38635b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

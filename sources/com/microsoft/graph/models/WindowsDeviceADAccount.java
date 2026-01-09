package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WindowsDeviceADAccount extends WindowsDeviceAccount {
    @a
    @c(alternate = {"DomainName"}, value = "domainName")

    /* renamed from: d  reason: collision with root package name */
    public String f38871d;
    @a
    @c(alternate = {"UserName"}, value = "userName")

    /* renamed from: e  reason: collision with root package name */
    public String f38872e;

    @Override // com.microsoft.graph.models.WindowsDeviceAccount, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

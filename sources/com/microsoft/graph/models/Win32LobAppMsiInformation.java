package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.im;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Win32LobAppMsiInformation implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38638a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38639b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"PackageType"}, value = "packageType")

    /* renamed from: c  reason: collision with root package name */
    public Win32LobAppMsiPackageType f38640c;
    @a
    @c(alternate = {"ProductCode"}, value = "productCode")

    /* renamed from: d  reason: collision with root package name */
    public String f38641d;
    @a
    @c(alternate = {"ProductName"}, value = "productName")

    /* renamed from: e  reason: collision with root package name */
    public String f38642e;
    @a
    @c(alternate = {"ProductVersion"}, value = "productVersion")

    /* renamed from: f  reason: collision with root package name */
    public String f38643f;
    @a
    @c(alternate = {"Publisher"}, value = im.f24805b)

    /* renamed from: g  reason: collision with root package name */
    public String f38644g;
    @a
    @c(alternate = {"RequiresReboot"}, value = "requiresReboot")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f38645h;
    @a
    @c(alternate = {"UpgradeCode"}, value = "upgradeCode")

    /* renamed from: i  reason: collision with root package name */
    public String f38646i;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38639b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

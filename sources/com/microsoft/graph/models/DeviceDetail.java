package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceDetail implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33030a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33031b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Browser"}, value = "browser")

    /* renamed from: c  reason: collision with root package name */
    public String f33032c;
    @a
    @c(alternate = {"DeviceId"}, value = "deviceId")

    /* renamed from: d  reason: collision with root package name */
    public String f33033d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f33034e;
    @a
    @c(alternate = {"IsCompliant"}, value = "isCompliant")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f33035f;
    @a
    @c(alternate = {"IsManaged"}, value = "isManaged")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f33036g;
    @a
    @c(alternate = {"OperatingSystem"}, value = "operatingSystem")

    /* renamed from: h  reason: collision with root package name */
    public String f33037h;
    @a
    @c(alternate = {"TrustType"}, value = "trustType")

    /* renamed from: i  reason: collision with root package name */
    public String f33038i;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33031b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

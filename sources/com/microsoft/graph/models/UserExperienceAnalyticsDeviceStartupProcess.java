package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.im;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserExperienceAnalyticsDeviceStartupProcess extends Entity {
    @a
    @c(alternate = {"ManagedDeviceId"}, value = "managedDeviceId")

    /* renamed from: d  reason: collision with root package name */
    public String f38300d;
    @a
    @c(alternate = {"ProcessName"}, value = "processName")

    /* renamed from: e  reason: collision with root package name */
    public String f38301e;
    @a
    @c(alternate = {"ProductName"}, value = "productName")

    /* renamed from: f  reason: collision with root package name */
    public String f38302f;
    @a
    @c(alternate = {"Publisher"}, value = im.f24805b)

    /* renamed from: g  reason: collision with root package name */
    public String f38303g;
    @a
    @c(alternate = {"StartupImpactInMs"}, value = "startupImpactInMs")

    /* renamed from: h  reason: collision with root package name */
    public Integer f38304h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

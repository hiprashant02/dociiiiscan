package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.ge;
import com.ironsource.im;
import com.microsoft.graph.requests.ManagedDeviceCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DetectedApp extends Entity {
    @a
    @c(alternate = {"DeviceCount"}, value = "deviceCount")

    /* renamed from: d  reason: collision with root package name */
    public Integer f32809d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f32810e;
    @a
    @c(alternate = {"Platform"}, value = ge.G)

    /* renamed from: f  reason: collision with root package name */
    public DetectedAppPlatformType f32811f;
    @a
    @c(alternate = {"Publisher"}, value = im.f24805b)

    /* renamed from: g  reason: collision with root package name */
    public String f32812g;
    @a
    @c(alternate = {"SizeInByte"}, value = "sizeInByte")

    /* renamed from: h  reason: collision with root package name */
    public Long f32813h;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: i  reason: collision with root package name */
    public String f32814i;

    /* renamed from: j  reason: collision with root package name */
    public ManagedDeviceCollectionPage f32815j;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("managedDevices")) {
            this.f32815j = (ManagedDeviceCollectionPage) g0Var.b(kVar.s("managedDevices"), ManagedDeviceCollectionPage.class);
        }
    }
}

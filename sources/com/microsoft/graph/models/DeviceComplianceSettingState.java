package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceComplianceSettingState extends Entity {
    @a
    @c(alternate = {"ComplianceGracePeriodExpirationDateTime"}, value = "complianceGracePeriodExpirationDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f32942d;
    @a
    @c(alternate = {"DeviceId"}, value = "deviceId")

    /* renamed from: e  reason: collision with root package name */
    public String f32943e;
    @a
    @c(alternate = {"DeviceModel"}, value = b9.i.f23682l)

    /* renamed from: f  reason: collision with root package name */
    public String f32944f;
    @a
    @c(alternate = {"DeviceName"}, value = "deviceName")

    /* renamed from: g  reason: collision with root package name */
    public String f32945g;
    @a
    @c(alternate = {"Setting"}, value = "setting")

    /* renamed from: h  reason: collision with root package name */
    public String f32946h;
    @a
    @c(alternate = {"SettingName"}, value = "settingName")

    /* renamed from: i  reason: collision with root package name */
    public String f32947i;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: j  reason: collision with root package name */
    public ComplianceStatus f32948j;
    @a
    @c(alternate = {"UserEmail"}, value = "userEmail")

    /* renamed from: k  reason: collision with root package name */
    public String f32949k;
    @a
    @c(alternate = {"UserId"}, value = "userId")

    /* renamed from: l  reason: collision with root package name */
    public String f32950l;
    @a
    @c(alternate = {"UserName"}, value = "userName")

    /* renamed from: m  reason: collision with root package name */
    public String f32951m;
    @a
    @c(alternate = {"UserPrincipalName"}, value = "userPrincipalName")

    /* renamed from: n  reason: collision with root package name */
    public String f32952n;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

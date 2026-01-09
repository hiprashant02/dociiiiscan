package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceConfigurationSettingState implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32998a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32999b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CurrentValue"}, value = "currentValue")

    /* renamed from: c  reason: collision with root package name */
    public String f33000c;
    @a
    @c(alternate = {"ErrorCode"}, value = "errorCode")

    /* renamed from: d  reason: collision with root package name */
    public Long f33001d;
    @a
    @c(alternate = {"ErrorDescription"}, value = "errorDescription")

    /* renamed from: e  reason: collision with root package name */
    public String f33002e;
    @a
    @c(alternate = {"InstanceDisplayName"}, value = "instanceDisplayName")

    /* renamed from: f  reason: collision with root package name */
    public String f33003f;
    @a
    @c(alternate = {"Setting"}, value = "setting")

    /* renamed from: g  reason: collision with root package name */
    public String f33004g;
    @a
    @c(alternate = {"SettingName"}, value = "settingName")

    /* renamed from: h  reason: collision with root package name */
    public String f33005h;
    @a
    @c(alternate = {"Sources"}, value = "sources")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<SettingSource> f33006i;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: j  reason: collision with root package name */
    public ComplianceStatus f33007j;
    @a
    @c(alternate = {"UserEmail"}, value = "userEmail")

    /* renamed from: k  reason: collision with root package name */
    public String f33008k;
    @a
    @c(alternate = {"UserId"}, value = "userId")

    /* renamed from: l  reason: collision with root package name */
    public String f33009l;
    @a
    @c(alternate = {"UserName"}, value = "userName")

    /* renamed from: m  reason: collision with root package name */
    public String f33010m;
    @a
    @c(alternate = {"UserPrincipalName"}, value = "userPrincipalName")

    /* renamed from: n  reason: collision with root package name */
    public String f33011n;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32999b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UpdateWindowsDeviceAccountActionParameter implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38055a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38056b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CalendarSyncEnabled"}, value = "calendarSyncEnabled")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f38057c;
    @a
    @c(alternate = {"DeviceAccount"}, value = "deviceAccount")

    /* renamed from: d  reason: collision with root package name */
    public WindowsDeviceAccount f38058d;
    @a
    @c(alternate = {"DeviceAccountEmail"}, value = "deviceAccountEmail")

    /* renamed from: e  reason: collision with root package name */
    public String f38059e;
    @a
    @c(alternate = {"ExchangeServer"}, value = "exchangeServer")

    /* renamed from: f  reason: collision with root package name */
    public String f38060f;
    @a
    @c(alternate = {"PasswordRotationEnabled"}, value = "passwordRotationEnabled")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f38061g;
    @a
    @c(alternate = {"SessionInitiationProtocalAddress"}, value = "sessionInitiationProtocalAddress")

    /* renamed from: h  reason: collision with root package name */
    public String f38062h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38056b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

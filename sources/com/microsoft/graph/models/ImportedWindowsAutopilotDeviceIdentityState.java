package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ImportedWindowsAutopilotDeviceIdentityState implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34032a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34033b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DeviceErrorCode"}, value = "deviceErrorCode")

    /* renamed from: c  reason: collision with root package name */
    public Integer f34034c;
    @a
    @c(alternate = {"DeviceErrorName"}, value = "deviceErrorName")

    /* renamed from: d  reason: collision with root package name */
    public String f34035d;
    @a
    @c(alternate = {"DeviceImportStatus"}, value = "deviceImportStatus")

    /* renamed from: e  reason: collision with root package name */
    public ImportedWindowsAutopilotDeviceIdentityImportStatus f34036e;
    @a
    @c(alternate = {"DeviceRegistrationId"}, value = "deviceRegistrationId")

    /* renamed from: f  reason: collision with root package name */
    public String f34037f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34033b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

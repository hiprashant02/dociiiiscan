package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.ImportedWindowsAutopilotDeviceIdentityCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ImportedWindowsAutopilotDeviceIdentityUpload extends Entity {
    @a
    @c(alternate = {"CreatedDateTimeUtc"}, value = "createdDateTimeUtc")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f34038d;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: e  reason: collision with root package name */
    public ImportedWindowsAutopilotDeviceIdentityUploadStatus f34039e;
    @a
    @c(alternate = {"DeviceIdentities"}, value = "deviceIdentities")

    /* renamed from: f  reason: collision with root package name */
    public ImportedWindowsAutopilotDeviceIdentityCollectionPage f34040f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("deviceIdentities")) {
            this.f34040f = (ImportedWindowsAutopilotDeviceIdentityCollectionPage) g0Var.b(kVar.s("deviceIdentities"), ImportedWindowsAutopilotDeviceIdentityCollectionPage.class);
        }
    }
}

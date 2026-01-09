package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.DeviceManagementExportJobCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceManagementReports extends Entity {
    @a
    @c(alternate = {"ExportJobs"}, value = "exportJobs")

    /* renamed from: d  reason: collision with root package name */
    public DeviceManagementExportJobCollectionPage f33207d;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("exportJobs")) {
            this.f33207d = (DeviceManagementExportJobCollectionPage) g0Var.b(kVar.s("exportJobs"), DeviceManagementExportJobCollectionPage.class);
        }
    }
}

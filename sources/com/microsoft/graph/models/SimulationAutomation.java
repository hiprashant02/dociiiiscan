package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.SimulationAutomationRunCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SimulationAutomation extends Entity {
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: d  reason: collision with root package name */
    public EmailIdentity f37173d;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f37174e;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: f  reason: collision with root package name */
    public String f37175f;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: g  reason: collision with root package name */
    public String f37176g;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: h  reason: collision with root package name */
    public EmailIdentity f37177h;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f37178i;
    @a
    @c(alternate = {"LastRunDateTime"}, value = "lastRunDateTime")

    /* renamed from: j  reason: collision with root package name */
    public OffsetDateTime f37179j;
    @a
    @c(alternate = {"NextRunDateTime"}, value = "nextRunDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f37180k;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: l  reason: collision with root package name */
    public SimulationAutomationStatus f37181l;
    @a
    @c(alternate = {"Runs"}, value = "runs")

    /* renamed from: m  reason: collision with root package name */
    public SimulationAutomationRunCollectionPage f37182m;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("runs")) {
            this.f37182m = (SimulationAutomationRunCollectionPage) g0Var.b(kVar.s("runs"), SimulationAutomationRunCollectionPage.class);
        }
    }
}

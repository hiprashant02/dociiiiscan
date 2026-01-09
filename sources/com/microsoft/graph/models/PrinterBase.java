package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.ge;
import com.microsoft.graph.requests.PrintJobCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PrinterBase extends Entity {
    @a
    @c(alternate = {"Capabilities"}, value = "capabilities")

    /* renamed from: d  reason: collision with root package name */
    public PrinterCapabilities f36001d;
    @a
    @c(alternate = {"Defaults"}, value = "defaults")

    /* renamed from: e  reason: collision with root package name */
    public PrinterDefaults f36002e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f36003f;
    @a
    @c(alternate = {"IsAcceptingJobs"}, value = "isAcceptingJobs")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f36004g;
    @a
    @c(alternate = {"Location"}, value = "location")

    /* renamed from: h  reason: collision with root package name */
    public PrinterLocation f36005h;
    @a
    @c(alternate = {"Manufacturer"}, value = "manufacturer")

    /* renamed from: i  reason: collision with root package name */
    public String f36006i;
    @a
    @c(alternate = {"Model"}, value = ge.B)

    /* renamed from: j  reason: collision with root package name */
    public String f36007j;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: k  reason: collision with root package name */
    public PrinterStatus f36008k;
    @a
    @c(alternate = {"Jobs"}, value = "jobs")

    /* renamed from: l  reason: collision with root package name */
    public PrintJobCollectionPage f36009l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("jobs")) {
            this.f36009l = (PrintJobCollectionPage) g0Var.b(kVar.s("jobs"), PrintJobCollectionPage.class);
        }
    }
}

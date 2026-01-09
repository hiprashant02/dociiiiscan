package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceManagementExportJob extends Entity {
    @a
    @c(alternate = {"ExpirationDateTime"}, value = "expirationDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f33185d;
    @a
    @c(alternate = {"Filter"}, value = "filter")

    /* renamed from: e  reason: collision with root package name */
    public String f33186e;
    @a
    @c(alternate = {"Format"}, value = "format")

    /* renamed from: f  reason: collision with root package name */
    public DeviceManagementReportFileFormat f33187f;
    @a
    @c(alternate = {"LocalizationType"}, value = "localizationType")

    /* renamed from: g  reason: collision with root package name */
    public DeviceManagementExportJobLocalizationType f33188g;
    @a
    @c(alternate = {"ReportName"}, value = "reportName")

    /* renamed from: h  reason: collision with root package name */
    public String f33189h;
    @a
    @c(alternate = {"RequestDateTime"}, value = "requestDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f33190i;
    @a
    @c(alternate = {"Select"}, value = "select")

    /* renamed from: j  reason: collision with root package name */
    public java.util.List<String> f33191j;
    @a
    @c(alternate = {"SnapshotId"}, value = "snapshotId")

    /* renamed from: k  reason: collision with root package name */
    public String f33192k;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: l  reason: collision with root package name */
    public DeviceManagementReportStatus f33193l;
    @a
    @c(alternate = {"Url"}, value = "url")

    /* renamed from: m  reason: collision with root package name */
    public String f33194m;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

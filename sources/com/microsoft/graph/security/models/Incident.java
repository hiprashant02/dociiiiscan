package com.microsoft.graph.security.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.security.requests.AlertCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Incident extends Entity {
    @a
    @c(alternate = {"AssignedTo"}, value = "assignedTo")

    /* renamed from: d  reason: collision with root package name */
    public String f39718d;
    @a
    @c(alternate = {"Classification"}, value = "classification")

    /* renamed from: e  reason: collision with root package name */
    public AlertClassification f39719e;
    @a
    @c(alternate = {"Comments"}, value = "comments")

    /* renamed from: f  reason: collision with root package name */
    public List<AlertComment> f39720f;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f39721g;
    @a
    @c(alternate = {"CustomTags"}, value = "customTags")

    /* renamed from: h  reason: collision with root package name */
    public List<String> f39722h;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: i  reason: collision with root package name */
    public String f39723i;
    @a
    @c(alternate = {"Determination"}, value = "determination")

    /* renamed from: j  reason: collision with root package name */
    public AlertDetermination f39724j;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: k  reason: collision with root package name */
    public String f39725k;
    @a
    @c(alternate = {"IncidentWebUrl"}, value = "incidentWebUrl")

    /* renamed from: l  reason: collision with root package name */
    public String f39726l;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: m  reason: collision with root package name */
    public String f39727m;
    @a
    @c(alternate = {"LastUpdateDateTime"}, value = "lastUpdateDateTime")

    /* renamed from: n  reason: collision with root package name */
    public OffsetDateTime f39728n;
    @a
    @c(alternate = {"RedirectIncidentId"}, value = "redirectIncidentId")

    /* renamed from: o  reason: collision with root package name */
    public String f39729o;
    @a
    @c(alternate = {"Severity"}, value = "severity")

    /* renamed from: p  reason: collision with root package name */
    public AlertSeverity f39730p;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: q  reason: collision with root package name */
    public IncidentStatus f39731q;
    @a
    @c(alternate = {"SystemTags"}, value = "systemTags")

    /* renamed from: r  reason: collision with root package name */
    public List<String> f39732r;
    @a
    @c(alternate = {"TenantId"}, value = "tenantId")

    /* renamed from: s  reason: collision with root package name */
    public String f39733s;

    /* renamed from: t  reason: collision with root package name */
    public AlertCollectionPage f39734t;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("alerts")) {
            this.f39734t = (AlertCollectionPage) g0Var.b(kVar.s("alerts"), AlertCollectionPage.class);
        }
    }
}

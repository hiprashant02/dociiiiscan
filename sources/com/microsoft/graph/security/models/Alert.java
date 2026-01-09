package com.microsoft.graph.security.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Alert extends Entity {
    @a
    @c(alternate = {"ResolvedDateTime"}, value = "resolvedDateTime")
    public OffsetDateTime A;
    @a
    @c(alternate = {"ServiceSource"}, value = "serviceSource")
    public ServiceSource B;
    @a
    @c(alternate = {"Severity"}, value = "severity")
    public AlertSeverity C;
    @a
    @c(alternate = {"Status"}, value = "status")
    public AlertStatus D;
    @a
    @c(alternate = {"TenantId"}, value = "tenantId")
    public String E;
    @a
    @c(alternate = {"ThreatDisplayName"}, value = "threatDisplayName")
    public String F;
    @a
    @c(alternate = {"ThreatFamilyName"}, value = "threatFamilyName")
    public String G;
    @a
    @c(alternate = {"Title"}, value = b9.h.D0)
    public String H;
    @a
    @c(alternate = {"ActorDisplayName"}, value = "actorDisplayName")

    /* renamed from: d  reason: collision with root package name */
    public String f39360d;
    @a
    @c(alternate = {"AdditionalData"}, value = "additionalData")

    /* renamed from: e  reason: collision with root package name */
    public Dictionary f39361e;
    @a
    @c(alternate = {"AlertPolicyId"}, value = "alertPolicyId")

    /* renamed from: f  reason: collision with root package name */
    public String f39362f;
    @a
    @c(alternate = {"AlertWebUrl"}, value = "alertWebUrl")

    /* renamed from: g  reason: collision with root package name */
    public String f39363g;
    @a
    @c(alternate = {"AssignedTo"}, value = "assignedTo")

    /* renamed from: h  reason: collision with root package name */
    public String f39364h;
    @a
    @c(alternate = {"Category"}, value = "category")

    /* renamed from: i  reason: collision with root package name */
    public String f39365i;
    @a
    @c(alternate = {"Classification"}, value = "classification")

    /* renamed from: j  reason: collision with root package name */
    public AlertClassification f39366j;
    @a
    @c(alternate = {"Comments"}, value = "comments")

    /* renamed from: k  reason: collision with root package name */
    public List<AlertComment> f39367k;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: l  reason: collision with root package name */
    public OffsetDateTime f39368l;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: m  reason: collision with root package name */
    public String f39369m;
    @a
    @c(alternate = {"DetectionSource"}, value = "detectionSource")

    /* renamed from: n  reason: collision with root package name */
    public DetectionSource f39370n;
    @a
    @c(alternate = {"DetectorId"}, value = "detectorId")

    /* renamed from: o  reason: collision with root package name */
    public String f39371o;
    @a
    @c(alternate = {"Determination"}, value = "determination")

    /* renamed from: p  reason: collision with root package name */
    public AlertDetermination f39372p;
    @a
    @c(alternate = {"Evidence"}, value = "evidence")

    /* renamed from: q  reason: collision with root package name */
    public List<AlertEvidence> f39373q;
    @a
    @c(alternate = {"FirstActivityDateTime"}, value = "firstActivityDateTime")

    /* renamed from: r  reason: collision with root package name */
    public OffsetDateTime f39374r;
    @a
    @c(alternate = {"IncidentId"}, value = "incidentId")

    /* renamed from: s  reason: collision with root package name */
    public String f39375s;
    @a
    @c(alternate = {"IncidentWebUrl"}, value = "incidentWebUrl")

    /* renamed from: t  reason: collision with root package name */
    public String f39376t;
    @a
    @c(alternate = {"LastActivityDateTime"}, value = "lastActivityDateTime")

    /* renamed from: u  reason: collision with root package name */
    public OffsetDateTime f39377u;
    @a
    @c(alternate = {"LastUpdateDateTime"}, value = "lastUpdateDateTime")

    /* renamed from: v  reason: collision with root package name */
    public OffsetDateTime f39378v;
    @a
    @c(alternate = {"MitreTechniques"}, value = "mitreTechniques")

    /* renamed from: w  reason: collision with root package name */
    public List<String> f39379w;
    @a
    @c(alternate = {"ProductName"}, value = "productName")

    /* renamed from: x  reason: collision with root package name */
    public String f39380x;
    @a
    @c(alternate = {"ProviderAlertId"}, value = "providerAlertId")

    /* renamed from: y  reason: collision with root package name */
    public String f39381y;
    @a
    @c(alternate = {"RecommendedActions"}, value = "recommendedActions")

    /* renamed from: z  reason: collision with root package name */
    public String f39382z;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

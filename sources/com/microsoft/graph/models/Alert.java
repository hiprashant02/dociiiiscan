package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Alert extends Entity {
    @a
    @c(alternate = {"MessageSecurityStates"}, value = "messageSecurityStates")
    public java.util.List<MessageSecurityState> A;
    @a
    @c(alternate = {"NetworkConnections"}, value = "networkConnections")
    public java.util.List<NetworkConnection> B;
    @a
    @c(alternate = {"Processes"}, value = "processes")
    public java.util.List<Process> C;
    @a
    @c(alternate = {"RecommendedActions"}, value = "recommendedActions")
    public java.util.List<String> D;
    @a
    @c(alternate = {"RegistryKeyStates"}, value = "registryKeyStates")
    public java.util.List<RegistryKeyState> E;
    @a
    @c(alternate = {"SecurityResources"}, value = "securityResources")
    public java.util.List<SecurityResource> F;
    @a
    @c(alternate = {"Severity"}, value = "severity")
    public AlertSeverity G;
    @a
    @c(alternate = {"SourceMaterials"}, value = "sourceMaterials")
    public java.util.List<String> H;
    @a
    @c(alternate = {"Status"}, value = "status")
    public AlertStatus I;
    @a
    @c(alternate = {"Tags"}, value = BoxItem.FIELD_TAGS)
    public java.util.List<String> J;
    @a
    @c(alternate = {"Title"}, value = b9.h.D0)
    public String K;
    @a
    @c(alternate = {"Triggers"}, value = "triggers")
    public java.util.List<AlertTrigger> L;
    @a
    @c(alternate = {"UriClickSecurityStates"}, value = "uriClickSecurityStates")
    public java.util.List<UriClickSecurityState> M;
    @a
    @c(alternate = {"UserStates"}, value = "userStates")
    public java.util.List<UserSecurityState> N;
    @a
    @c(alternate = {"VendorInformation"}, value = "vendorInformation")
    public SecurityVendorInformation O;
    @a
    @c(alternate = {"VulnerabilityStates"}, value = "vulnerabilityStates")
    public java.util.List<VulnerabilityState> P;
    @a
    @c(alternate = {"ActivityGroupName"}, value = "activityGroupName")

    /* renamed from: d  reason: collision with root package name */
    public String f31131d;
    @a
    @c(alternate = {"AlertDetections"}, value = "alertDetections")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<AlertDetection> f31132e;
    @a
    @c(alternate = {"AssignedTo"}, value = "assignedTo")

    /* renamed from: f  reason: collision with root package name */
    public String f31133f;
    @a
    @c(alternate = {"AzureSubscriptionId"}, value = "azureSubscriptionId")

    /* renamed from: g  reason: collision with root package name */
    public String f31134g;
    @a
    @c(alternate = {"AzureTenantId"}, value = "azureTenantId")

    /* renamed from: h  reason: collision with root package name */
    public String f31135h;
    @a
    @c(alternate = {"Category"}, value = "category")

    /* renamed from: i  reason: collision with root package name */
    public String f31136i;
    @a
    @c(alternate = {"ClosedDateTime"}, value = "closedDateTime")

    /* renamed from: j  reason: collision with root package name */
    public OffsetDateTime f31137j;
    @a
    @c(alternate = {"CloudAppStates"}, value = "cloudAppStates")

    /* renamed from: k  reason: collision with root package name */
    public java.util.List<CloudAppSecurityState> f31138k;
    @a
    @c(alternate = {"Comments"}, value = "comments")

    /* renamed from: l  reason: collision with root package name */
    public java.util.List<String> f31139l;
    @a
    @c(alternate = {"Confidence"}, value = "confidence")

    /* renamed from: m  reason: collision with root package name */
    public Integer f31140m;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: n  reason: collision with root package name */
    public OffsetDateTime f31141n;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: o  reason: collision with root package name */
    public String f31142o;
    @a
    @c(alternate = {"DetectionIds"}, value = "detectionIds")

    /* renamed from: p  reason: collision with root package name */
    public java.util.List<String> f31143p;
    @a
    @c(alternate = {"EventDateTime"}, value = "eventDateTime")

    /* renamed from: q  reason: collision with root package name */
    public OffsetDateTime f31144q;
    @a
    @c(alternate = {"Feedback"}, value = "feedback")

    /* renamed from: r  reason: collision with root package name */
    public AlertFeedback f31145r;
    @a
    @c(alternate = {"FileStates"}, value = "fileStates")

    /* renamed from: s  reason: collision with root package name */
    public java.util.List<FileSecurityState> f31146s;
    @a
    @c(alternate = {"HistoryStates"}, value = "historyStates")

    /* renamed from: t  reason: collision with root package name */
    public java.util.List<AlertHistoryState> f31147t;
    @a
    @c(alternate = {"HostStates"}, value = "hostStates")

    /* renamed from: u  reason: collision with root package name */
    public java.util.List<HostSecurityState> f31148u;
    @a
    @c(alternate = {"IncidentIds"}, value = "incidentIds")

    /* renamed from: v  reason: collision with root package name */
    public java.util.List<String> f31149v;
    @a
    @c(alternate = {"InvestigationSecurityStates"}, value = "investigationSecurityStates")

    /* renamed from: w  reason: collision with root package name */
    public java.util.List<InvestigationSecurityState> f31150w;
    @a
    @c(alternate = {"LastEventDateTime"}, value = "lastEventDateTime")

    /* renamed from: x  reason: collision with root package name */
    public OffsetDateTime f31151x;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: y  reason: collision with root package name */
    public OffsetDateTime f31152y;
    @a
    @c(alternate = {"MalwareStates"}, value = "malwareStates")

    /* renamed from: z  reason: collision with root package name */
    public java.util.List<MalwareState> f31153z;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxEvent;
import com.google.gson.k;
import com.inmobi.media.C1136x0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ServicePrincipalRiskDetection extends Entity {
    @a
    @c(alternate = {"Activity"}, value = "activity")

    /* renamed from: d  reason: collision with root package name */
    public ActivityType f36912d;
    @a
    @c(alternate = {"ActivityDateTime"}, value = "activityDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f36913e;
    @a
    @c(alternate = {"AdditionalInfo"}, value = "additionalInfo")

    /* renamed from: f  reason: collision with root package name */
    public String f36914f;
    @a
    @c(alternate = {"AppId"}, value = "appId")

    /* renamed from: g  reason: collision with root package name */
    public String f36915g;
    @a
    @c(alternate = {"CorrelationId"}, value = "correlationId")

    /* renamed from: h  reason: collision with root package name */
    public String f36916h;
    @a
    @c(alternate = {"DetectedDateTime"}, value = "detectedDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f36917i;
    @a
    @c(alternate = {"DetectionTimingType"}, value = "detectionTimingType")

    /* renamed from: j  reason: collision with root package name */
    public RiskDetectionTimingType f36918j;
    @a
    @c(alternate = {"IpAddress"}, value = "ipAddress")

    /* renamed from: k  reason: collision with root package name */
    public String f36919k;
    @a
    @c(alternate = {"KeyIds"}, value = "keyIds")

    /* renamed from: l  reason: collision with root package name */
    public java.util.List<String> f36920l;
    @a
    @c(alternate = {"LastUpdatedDateTime"}, value = "lastUpdatedDateTime")

    /* renamed from: m  reason: collision with root package name */
    public OffsetDateTime f36921m;
    @a
    @c(alternate = {"Location"}, value = "location")

    /* renamed from: n  reason: collision with root package name */
    public SignInLocation f36922n;
    @a
    @c(alternate = {"RequestId"}, value = C1136x0.KEY_REQUEST_ID)

    /* renamed from: o  reason: collision with root package name */
    public String f36923o;
    @a
    @c(alternate = {"RiskDetail"}, value = "riskDetail")

    /* renamed from: p  reason: collision with root package name */
    public RiskDetail f36924p;
    @a
    @c(alternate = {"RiskEventType"}, value = "riskEventType")

    /* renamed from: q  reason: collision with root package name */
    public String f36925q;
    @a
    @c(alternate = {"RiskLevel"}, value = "riskLevel")

    /* renamed from: r  reason: collision with root package name */
    public RiskLevel f36926r;
    @a
    @c(alternate = {"RiskState"}, value = "riskState")

    /* renamed from: s  reason: collision with root package name */
    public RiskState f36927s;
    @a
    @c(alternate = {"ServicePrincipalDisplayName"}, value = "servicePrincipalDisplayName")

    /* renamed from: t  reason: collision with root package name */
    public String f36928t;
    @a
    @c(alternate = {"ServicePrincipalId"}, value = "servicePrincipalId")

    /* renamed from: u  reason: collision with root package name */
    public String f36929u;
    @a
    @c(alternate = {"Source"}, value = BoxEvent.FIELD_SOURCE)

    /* renamed from: v  reason: collision with root package name */
    public String f36930v;
    @a
    @c(alternate = {"TokenIssuerType"}, value = "tokenIssuerType")

    /* renamed from: w  reason: collision with root package name */
    public TokenIssuerType f36931w;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

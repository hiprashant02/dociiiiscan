package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxEvent;
import com.google.gson.k;
import com.inmobi.media.C1136x0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RiskDetection extends Entity {
    @a
    @c(alternate = {"Activity"}, value = "activity")

    /* renamed from: d  reason: collision with root package name */
    public ActivityType f36510d;
    @a
    @c(alternate = {"ActivityDateTime"}, value = "activityDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f36511e;
    @a
    @c(alternate = {"AdditionalInfo"}, value = "additionalInfo")

    /* renamed from: f  reason: collision with root package name */
    public String f36512f;
    @a
    @c(alternate = {"CorrelationId"}, value = "correlationId")

    /* renamed from: g  reason: collision with root package name */
    public String f36513g;
    @a
    @c(alternate = {"DetectedDateTime"}, value = "detectedDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f36514h;
    @a
    @c(alternate = {"DetectionTimingType"}, value = "detectionTimingType")

    /* renamed from: i  reason: collision with root package name */
    public RiskDetectionTimingType f36515i;
    @a
    @c(alternate = {"IpAddress"}, value = "ipAddress")

    /* renamed from: j  reason: collision with root package name */
    public String f36516j;
    @a
    @c(alternate = {"LastUpdatedDateTime"}, value = "lastUpdatedDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f36517k;
    @a
    @c(alternate = {"Location"}, value = "location")

    /* renamed from: l  reason: collision with root package name */
    public SignInLocation f36518l;
    @a
    @c(alternate = {"RequestId"}, value = C1136x0.KEY_REQUEST_ID)

    /* renamed from: m  reason: collision with root package name */
    public String f36519m;
    @a
    @c(alternate = {"RiskDetail"}, value = "riskDetail")

    /* renamed from: n  reason: collision with root package name */
    public RiskDetail f36520n;
    @a
    @c(alternate = {"RiskEventType"}, value = "riskEventType")

    /* renamed from: o  reason: collision with root package name */
    public String f36521o;
    @a
    @c(alternate = {"RiskLevel"}, value = "riskLevel")

    /* renamed from: p  reason: collision with root package name */
    public RiskLevel f36522p;
    @a
    @c(alternate = {"RiskState"}, value = "riskState")

    /* renamed from: q  reason: collision with root package name */
    public RiskState f36523q;
    @a
    @c(alternate = {"Source"}, value = BoxEvent.FIELD_SOURCE)

    /* renamed from: r  reason: collision with root package name */
    public String f36524r;
    @a
    @c(alternate = {"TokenIssuerType"}, value = "tokenIssuerType")

    /* renamed from: s  reason: collision with root package name */
    public TokenIssuerType f36525s;
    @a
    @c(alternate = {"UserDisplayName"}, value = "userDisplayName")

    /* renamed from: t  reason: collision with root package name */
    public String f36526t;
    @a
    @c(alternate = {"UserId"}, value = "userId")

    /* renamed from: u  reason: collision with root package name */
    public String f36527u;
    @a
    @c(alternate = {"UserPrincipalName"}, value = "userPrincipalName")

    /* renamed from: v  reason: collision with root package name */
    public String f36528v;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

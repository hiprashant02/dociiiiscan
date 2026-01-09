package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SignIn extends Entity {
    @a
    @c(alternate = {"AppDisplayName"}, value = "appDisplayName")

    /* renamed from: d  reason: collision with root package name */
    public String f37102d;
    @a
    @c(alternate = {"AppId"}, value = "appId")

    /* renamed from: e  reason: collision with root package name */
    public String f37103e;
    @a
    @c(alternate = {"AppliedConditionalAccessPolicies"}, value = "appliedConditionalAccessPolicies")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<AppliedConditionalAccessPolicy> f37104f;
    @a
    @c(alternate = {"ClientAppUsed"}, value = "clientAppUsed")

    /* renamed from: g  reason: collision with root package name */
    public String f37105g;
    @a
    @c(alternate = {"ConditionalAccessStatus"}, value = "conditionalAccessStatus")

    /* renamed from: h  reason: collision with root package name */
    public ConditionalAccessStatus f37106h;
    @a
    @c(alternate = {"CorrelationId"}, value = "correlationId")

    /* renamed from: i  reason: collision with root package name */
    public String f37107i;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: j  reason: collision with root package name */
    public OffsetDateTime f37108j;
    @a
    @c(alternate = {"DeviceDetail"}, value = "deviceDetail")

    /* renamed from: k  reason: collision with root package name */
    public DeviceDetail f37109k;
    @a
    @c(alternate = {"IpAddress"}, value = "ipAddress")

    /* renamed from: l  reason: collision with root package name */
    public String f37110l;
    @a
    @c(alternate = {"IsInteractive"}, value = "isInteractive")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f37111m;
    @a
    @c(alternate = {"Location"}, value = "location")

    /* renamed from: n  reason: collision with root package name */
    public SignInLocation f37112n;
    @a
    @c(alternate = {"ResourceDisplayName"}, value = "resourceDisplayName")

    /* renamed from: o  reason: collision with root package name */
    public String f37113o;
    @a
    @c(alternate = {"ResourceId"}, value = "resourceId")

    /* renamed from: p  reason: collision with root package name */
    public String f37114p;
    @a
    @c(alternate = {"RiskDetail"}, value = "riskDetail")

    /* renamed from: q  reason: collision with root package name */
    public RiskDetail f37115q;
    @a
    @c(alternate = {"RiskEventTypes"}, value = "riskEventTypes")

    /* renamed from: r  reason: collision with root package name */
    public java.util.List<RiskEventType> f37116r;
    @a
    @c(alternate = {"RiskEventTypes_v2"}, value = "riskEventTypes_v2")

    /* renamed from: s  reason: collision with root package name */
    public java.util.List<String> f37117s;
    @a
    @c(alternate = {"RiskLevelAggregated"}, value = "riskLevelAggregated")

    /* renamed from: t  reason: collision with root package name */
    public RiskLevel f37118t;
    @a
    @c(alternate = {"RiskLevelDuringSignIn"}, value = "riskLevelDuringSignIn")

    /* renamed from: u  reason: collision with root package name */
    public RiskLevel f37119u;
    @a
    @c(alternate = {"RiskState"}, value = "riskState")

    /* renamed from: v  reason: collision with root package name */
    public RiskState f37120v;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: w  reason: collision with root package name */
    public SignInStatus f37121w;
    @a
    @c(alternate = {"UserDisplayName"}, value = "userDisplayName")

    /* renamed from: x  reason: collision with root package name */
    public String f37122x;
    @a
    @c(alternate = {"UserId"}, value = "userId")

    /* renamed from: y  reason: collision with root package name */
    public String f37123y;
    @a
    @c(alternate = {"UserPrincipalName"}, value = "userPrincipalName")

    /* renamed from: z  reason: collision with root package name */
    public String f37124z;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

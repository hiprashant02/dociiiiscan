package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SecureScoreControlProfile extends Entity {
    @a
    @c(alternate = {"ActionType"}, value = "actionType")

    /* renamed from: d  reason: collision with root package name */
    public String f36775d;
    @a
    @c(alternate = {"ActionUrl"}, value = "actionUrl")

    /* renamed from: e  reason: collision with root package name */
    public String f36776e;
    @a
    @c(alternate = {"AzureTenantId"}, value = "azureTenantId")

    /* renamed from: f  reason: collision with root package name */
    public String f36777f;
    @a
    @c(alternate = {"ComplianceInformation"}, value = "complianceInformation")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<ComplianceInformation> f36778g;
    @a
    @c(alternate = {"ControlCategory"}, value = "controlCategory")

    /* renamed from: h  reason: collision with root package name */
    public String f36779h;
    @a
    @c(alternate = {"ControlStateUpdates"}, value = "controlStateUpdates")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<SecureScoreControlStateUpdate> f36780i;
    @a
    @c(alternate = {"Deprecated"}, value = "deprecated")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f36781j;
    @a
    @c(alternate = {"ImplementationCost"}, value = "implementationCost")

    /* renamed from: k  reason: collision with root package name */
    public String f36782k;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: l  reason: collision with root package name */
    public OffsetDateTime f36783l;
    @a
    @c(alternate = {"MaxScore"}, value = "maxScore")

    /* renamed from: m  reason: collision with root package name */
    public Double f36784m;
    @a
    @c(alternate = {"Rank"}, value = "rank")

    /* renamed from: n  reason: collision with root package name */
    public Integer f36785n;
    @a
    @c(alternate = {"Remediation"}, value = "remediation")

    /* renamed from: o  reason: collision with root package name */
    public String f36786o;
    @a
    @c(alternate = {"RemediationImpact"}, value = "remediationImpact")

    /* renamed from: p  reason: collision with root package name */
    public String f36787p;
    @a
    @c(alternate = {"Service"}, value = "service")

    /* renamed from: q  reason: collision with root package name */
    public String f36788q;
    @a
    @c(alternate = {"Threats"}, value = "threats")

    /* renamed from: r  reason: collision with root package name */
    public java.util.List<String> f36789r;
    @a
    @c(alternate = {"Tier"}, value = "tier")

    /* renamed from: s  reason: collision with root package name */
    public String f36790s;
    @a
    @c(alternate = {"Title"}, value = b9.h.D0)

    /* renamed from: t  reason: collision with root package name */
    public String f36791t;
    @a
    @c(alternate = {"UserImpact"}, value = "userImpact")

    /* renamed from: u  reason: collision with root package name */
    public String f36792u;
    @a
    @c(alternate = {"VendorInformation"}, value = "vendorInformation")

    /* renamed from: v  reason: collision with root package name */
    public SecurityVendorInformation f36793v;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

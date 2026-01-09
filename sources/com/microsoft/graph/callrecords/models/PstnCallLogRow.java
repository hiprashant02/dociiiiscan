package com.microsoft.graph.callrecords.models;

import com.google.gson.k;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PstnCallLogRow implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30415a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30416b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CallDurationSource"}, value = "callDurationSource")

    /* renamed from: c  reason: collision with root package name */
    public PstnCallDurationSource f30417c;
    @a
    @c(alternate = {"CalleeNumber"}, value = "calleeNumber")

    /* renamed from: d  reason: collision with root package name */
    public String f30418d;
    @a
    @c(alternate = {"CallerNumber"}, value = "callerNumber")

    /* renamed from: e  reason: collision with root package name */
    public String f30419e;
    @a
    @c(alternate = {"CallId"}, value = "callId")

    /* renamed from: f  reason: collision with root package name */
    public String f30420f;
    @a
    @c(alternate = {"CallType"}, value = "callType")

    /* renamed from: g  reason: collision with root package name */
    public String f30421g;
    @a
    @c(alternate = {"Charge"}, value = "charge")

    /* renamed from: h  reason: collision with root package name */
    public BigDecimal f30422h;
    @a
    @c(alternate = {"ConferenceId"}, value = "conferenceId")

    /* renamed from: i  reason: collision with root package name */
    public String f30423i;
    @a
    @c(alternate = {"ConnectionCharge"}, value = "connectionCharge")

    /* renamed from: j  reason: collision with root package name */
    public BigDecimal f30424j;
    @a
    @c(alternate = {"Currency"}, value = "currency")

    /* renamed from: k  reason: collision with root package name */
    public String f30425k;
    @a
    @c(alternate = {"DestinationContext"}, value = "destinationContext")

    /* renamed from: l  reason: collision with root package name */
    public String f30426l;
    @a
    @c(alternate = {"DestinationName"}, value = "destinationName")

    /* renamed from: m  reason: collision with root package name */
    public String f30427m;
    @a
    @c(alternate = {"Duration"}, value = IronSourceConstants.EVENTS_DURATION)

    /* renamed from: n  reason: collision with root package name */
    public Integer f30428n;
    @a
    @c(alternate = {"EndDateTime"}, value = "endDateTime")

    /* renamed from: o  reason: collision with root package name */
    public OffsetDateTime f30429o;
    @a
    @c(alternate = {"Id"}, value = "id")

    /* renamed from: p  reason: collision with root package name */
    public String f30430p;
    @a
    @c(alternate = {"InventoryType"}, value = "inventoryType")

    /* renamed from: q  reason: collision with root package name */
    public String f30431q;
    @a
    @c(alternate = {"LicenseCapability"}, value = "licenseCapability")

    /* renamed from: r  reason: collision with root package name */
    public String f30432r;
    @a
    @c(alternate = {"Operator"}, value = "operator")

    /* renamed from: s  reason: collision with root package name */
    public String f30433s;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: t  reason: collision with root package name */
    public OffsetDateTime f30434t;
    @a
    @c(alternate = {"TenantCountryCode"}, value = "tenantCountryCode")

    /* renamed from: u  reason: collision with root package name */
    public String f30435u;
    @a
    @c(alternate = {"UsageCountryCode"}, value = "usageCountryCode")

    /* renamed from: v  reason: collision with root package name */
    public String f30436v;
    @a
    @c(alternate = {"UserDisplayName"}, value = "userDisplayName")

    /* renamed from: w  reason: collision with root package name */
    public String f30437w;
    @a
    @c(alternate = {"UserId"}, value = "userId")

    /* renamed from: x  reason: collision with root package name */
    public String f30438x;
    @a
    @c(alternate = {"UserPrincipalName"}, value = "userPrincipalName")

    /* renamed from: y  reason: collision with root package name */
    public String f30439y;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30416b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

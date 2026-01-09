package com.microsoft.graph.callrecords.models;

import com.google.gson.k;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DirectRoutingLogRow implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30317a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30318b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CalleeNumber"}, value = "calleeNumber")

    /* renamed from: c  reason: collision with root package name */
    public String f30319c;
    @a
    @c(alternate = {"CallEndSubReason"}, value = "callEndSubReason")

    /* renamed from: d  reason: collision with root package name */
    public Integer f30320d;
    @a
    @c(alternate = {"CallerNumber"}, value = "callerNumber")

    /* renamed from: e  reason: collision with root package name */
    public String f30321e;
    @a
    @c(alternate = {"CallType"}, value = "callType")

    /* renamed from: f  reason: collision with root package name */
    public String f30322f;
    @a
    @c(alternate = {"CorrelationId"}, value = "correlationId")

    /* renamed from: g  reason: collision with root package name */
    public String f30323g;
    @a
    @c(alternate = {"Duration"}, value = IronSourceConstants.EVENTS_DURATION)

    /* renamed from: h  reason: collision with root package name */
    public Integer f30324h;
    @a
    @c(alternate = {"EndDateTime"}, value = "endDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f30325i;
    @a
    @c(alternate = {"FailureDateTime"}, value = "failureDateTime")

    /* renamed from: j  reason: collision with root package name */
    public OffsetDateTime f30326j;
    @a
    @c(alternate = {"FinalSipCode"}, value = "finalSipCode")

    /* renamed from: k  reason: collision with root package name */
    public Integer f30327k;
    @a
    @c(alternate = {"FinalSipCodePhrase"}, value = "finalSipCodePhrase")

    /* renamed from: l  reason: collision with root package name */
    public String f30328l;
    @a
    @c(alternate = {"Id"}, value = "id")

    /* renamed from: m  reason: collision with root package name */
    public String f30329m;
    @a
    @c(alternate = {"InviteDateTime"}, value = "inviteDateTime")

    /* renamed from: n  reason: collision with root package name */
    public OffsetDateTime f30330n;
    @a
    @c(alternate = {"MediaBypassEnabled"}, value = "mediaBypassEnabled")

    /* renamed from: o  reason: collision with root package name */
    public Boolean f30331o;
    @a
    @c(alternate = {"MediaPathLocation"}, value = "mediaPathLocation")

    /* renamed from: p  reason: collision with root package name */
    public String f30332p;
    @a
    @c(alternate = {"SignalingLocation"}, value = "signalingLocation")

    /* renamed from: q  reason: collision with root package name */
    public String f30333q;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: r  reason: collision with root package name */
    public OffsetDateTime f30334r;
    @a
    @c(alternate = {"SuccessfulCall"}, value = "successfulCall")

    /* renamed from: s  reason: collision with root package name */
    public Boolean f30335s;
    @a
    @c(alternate = {"TrunkFullyQualifiedDomainName"}, value = "trunkFullyQualifiedDomainName")

    /* renamed from: t  reason: collision with root package name */
    public String f30336t;
    @a
    @c(alternate = {"UserDisplayName"}, value = "userDisplayName")

    /* renamed from: u  reason: collision with root package name */
    public String f30337u;
    @a
    @c(alternate = {"UserId"}, value = "userId")

    /* renamed from: v  reason: collision with root package name */
    public String f30338v;
    @a
    @c(alternate = {"UserPrincipalName"}, value = "userPrincipalName")

    /* renamed from: w  reason: collision with root package name */
    public String f30339w;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30318b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

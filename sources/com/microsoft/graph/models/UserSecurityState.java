package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserSecurityState implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38457a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38458b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AadUserId"}, value = "aadUserId")

    /* renamed from: c  reason: collision with root package name */
    public String f38459c;
    @a
    @c(alternate = {"AccountName"}, value = "accountName")

    /* renamed from: d  reason: collision with root package name */
    public String f38460d;
    @a
    @c(alternate = {"DomainName"}, value = "domainName")

    /* renamed from: e  reason: collision with root package name */
    public String f38461e;
    @a
    @c(alternate = {"EmailRole"}, value = "emailRole")

    /* renamed from: f  reason: collision with root package name */
    public EmailRole f38462f;
    @a
    @c(alternate = {"IsVpn"}, value = "isVpn")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f38463g;
    @a
    @c(alternate = {"LogonDateTime"}, value = "logonDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f38464h;
    @a
    @c(alternate = {"LogonId"}, value = "logonId")

    /* renamed from: i  reason: collision with root package name */
    public String f38465i;
    @a
    @c(alternate = {"LogonIp"}, value = "logonIp")

    /* renamed from: j  reason: collision with root package name */
    public String f38466j;
    @a
    @c(alternate = {"LogonLocation"}, value = "logonLocation")

    /* renamed from: k  reason: collision with root package name */
    public String f38467k;
    @a
    @c(alternate = {"LogonType"}, value = "logonType")

    /* renamed from: l  reason: collision with root package name */
    public LogonType f38468l;
    @a
    @c(alternate = {"OnPremisesSecurityIdentifier"}, value = "onPremisesSecurityIdentifier")

    /* renamed from: m  reason: collision with root package name */
    public String f38469m;
    @a
    @c(alternate = {"RiskScore"}, value = "riskScore")

    /* renamed from: n  reason: collision with root package name */
    public String f38470n;
    @a
    @c(alternate = {"UserAccountType"}, value = "userAccountType")

    /* renamed from: o  reason: collision with root package name */
    public UserAccountSecurityType f38471o;
    @a
    @c(alternate = {"UserPrincipalName"}, value = "userPrincipalName")

    /* renamed from: p  reason: collision with root package name */
    public String f38472p;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38458b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WhoisBaseRecord extends Entity {
    @a
    @c(alternate = {"Abuse"}, value = "abuse")

    /* renamed from: d  reason: collision with root package name */
    public WhoisContact f40038d;
    @a
    @c(alternate = {"Admin"}, value = "admin")

    /* renamed from: e  reason: collision with root package name */
    public WhoisContact f40039e;
    @a
    @c(alternate = {"Billing"}, value = "billing")

    /* renamed from: f  reason: collision with root package name */
    public WhoisContact f40040f;
    @a
    @c(alternate = {"DomainStatus"}, value = "domainStatus")

    /* renamed from: g  reason: collision with root package name */
    public String f40041g;
    @a
    @c(alternate = {"ExpirationDateTime"}, value = "expirationDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f40042h;
    @a
    @c(alternate = {"FirstSeenDateTime"}, value = "firstSeenDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f40043i;
    @a
    @c(alternate = {"LastSeenDateTime"}, value = "lastSeenDateTime")

    /* renamed from: j  reason: collision with root package name */
    public OffsetDateTime f40044j;
    @a
    @c(alternate = {"LastUpdateDateTime"}, value = "lastUpdateDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f40045k;
    @a
    @c(alternate = {"Nameservers"}, value = "nameservers")

    /* renamed from: l  reason: collision with root package name */
    public List<WhoisNameserver> f40046l;
    @a
    @c(alternate = {"Noc"}, value = "noc")

    /* renamed from: m  reason: collision with root package name */
    public WhoisContact f40047m;
    @a
    @c(alternate = {"RawWhoisText"}, value = "rawWhoisText")

    /* renamed from: n  reason: collision with root package name */
    public String f40048n;
    @a
    @c(alternate = {"Registrant"}, value = "registrant")

    /* renamed from: o  reason: collision with root package name */
    public WhoisContact f40049o;
    @a
    @c(alternate = {"Registrar"}, value = "registrar")

    /* renamed from: p  reason: collision with root package name */
    public WhoisContact f40050p;
    @a
    @c(alternate = {"RegistrationDateTime"}, value = "registrationDateTime")

    /* renamed from: q  reason: collision with root package name */
    public OffsetDateTime f40051q;
    @a
    @c(alternate = {"Technical"}, value = "technical")

    /* renamed from: r  reason: collision with root package name */
    public WhoisContact f40052r;
    @a
    @c(alternate = {"WhoisServer"}, value = "whoisServer")

    /* renamed from: s  reason: collision with root package name */
    public String f40053s;
    @a
    @c(alternate = {"Zone"}, value = "zone")

    /* renamed from: t  reason: collision with root package name */
    public WhoisContact f40054t;
    @a
    @c(alternate = {"Host"}, value = "host")

    /* renamed from: u  reason: collision with root package name */
    public Host f40055u;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

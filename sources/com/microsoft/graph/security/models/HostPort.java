package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class HostPort extends Entity {
    @a
    @c(alternate = {"Banners"}, value = "banners")

    /* renamed from: d  reason: collision with root package name */
    public List<HostPortBanner> f39658d;
    @a
    @c(alternate = {"FirstSeenDateTime"}, value = "firstSeenDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f39659e;
    @a
    @c(alternate = {"LastScanDateTime"}, value = "lastScanDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f39660f;
    @a
    @c(alternate = {"LastSeenDateTime"}, value = "lastSeenDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f39661g;
    @a
    @c(alternate = {"Port"}, value = "port")

    /* renamed from: h  reason: collision with root package name */
    public Integer f39662h;
    @a
    @c(alternate = {"Protocol"}, value = b9.i.C)

    /* renamed from: i  reason: collision with root package name */
    public HostPortProtocol f39663i;
    @a
    @c(alternate = {"Services"}, value = "services")

    /* renamed from: j  reason: collision with root package name */
    public List<HostPortComponent> f39664j;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: k  reason: collision with root package name */
    public HostPortStatus f39665k;
    @a
    @c(alternate = {"TimesObserved"}, value = "timesObserved")

    /* renamed from: l  reason: collision with root package name */
    public Integer f39666l;
    @a
    @c(alternate = {"Host"}, value = "host")

    /* renamed from: m  reason: collision with root package name */
    public Host f39667m;
    @a
    @c(alternate = {"MostRecentSslCertificate"}, value = "mostRecentSslCertificate")

    /* renamed from: n  reason: collision with root package name */
    public SslCertificate f39668n;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.security.requests.HostComponentCollectionPage;
import com.microsoft.graph.security.requests.HostCookieCollectionPage;
import com.microsoft.graph.security.requests.HostPairCollectionPage;
import com.microsoft.graph.security.requests.HostPortCollectionPage;
import com.microsoft.graph.security.requests.HostSslCertificateCollectionPage;
import com.microsoft.graph.security.requests.HostTrackerCollectionPage;
import com.microsoft.graph.security.requests.PassiveDnsRecordCollectionPage;
import com.microsoft.graph.security.requests.SubdomainCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Host extends Artifact {
    @a
    @c(alternate = {"FirstSeenDateTime"}, value = "firstSeenDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f39622d;
    @a
    @c(alternate = {"LastSeenDateTime"}, value = "lastSeenDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f39623e;

    /* renamed from: f  reason: collision with root package name */
    public HostPairCollectionPage f39624f;

    /* renamed from: g  reason: collision with root package name */
    public HostComponentCollectionPage f39625g;

    /* renamed from: h  reason: collision with root package name */
    public HostCookieCollectionPage f39626h;

    /* renamed from: i  reason: collision with root package name */
    public HostPairCollectionPage f39627i;

    /* renamed from: j  reason: collision with root package name */
    public HostPairCollectionPage f39628j;

    /* renamed from: k  reason: collision with root package name */
    public PassiveDnsRecordCollectionPage f39629k;

    /* renamed from: l  reason: collision with root package name */
    public PassiveDnsRecordCollectionPage f39630l;

    /* renamed from: m  reason: collision with root package name */
    public HostPortCollectionPage f39631m;
    @a
    @c(alternate = {"Reputation"}, value = "reputation")

    /* renamed from: n  reason: collision with root package name */
    public HostReputation f39632n;

    /* renamed from: o  reason: collision with root package name */
    public HostSslCertificateCollectionPage f39633o;

    /* renamed from: p  reason: collision with root package name */
    public SubdomainCollectionPage f39634p;

    /* renamed from: q  reason: collision with root package name */
    public HostTrackerCollectionPage f39635q;
    @a
    @c(alternate = {"Whois"}, value = "whois")

    /* renamed from: r  reason: collision with root package name */
    public WhoisRecord f39636r;

    @Override // com.microsoft.graph.security.models.Artifact, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("childHostPairs")) {
            this.f39624f = (HostPairCollectionPage) g0Var.b(kVar.s("childHostPairs"), HostPairCollectionPage.class);
        }
        if (kVar.v("components")) {
            this.f39625g = (HostComponentCollectionPage) g0Var.b(kVar.s("components"), HostComponentCollectionPage.class);
        }
        if (kVar.v("cookies")) {
            this.f39626h = (HostCookieCollectionPage) g0Var.b(kVar.s("cookies"), HostCookieCollectionPage.class);
        }
        if (kVar.v("hostPairs")) {
            this.f39627i = (HostPairCollectionPage) g0Var.b(kVar.s("hostPairs"), HostPairCollectionPage.class);
        }
        if (kVar.v("parentHostPairs")) {
            this.f39628j = (HostPairCollectionPage) g0Var.b(kVar.s("parentHostPairs"), HostPairCollectionPage.class);
        }
        if (kVar.v("passiveDns")) {
            this.f39629k = (PassiveDnsRecordCollectionPage) g0Var.b(kVar.s("passiveDns"), PassiveDnsRecordCollectionPage.class);
        }
        if (kVar.v("passiveDnsReverse")) {
            this.f39630l = (PassiveDnsRecordCollectionPage) g0Var.b(kVar.s("passiveDnsReverse"), PassiveDnsRecordCollectionPage.class);
        }
        if (kVar.v("ports")) {
            this.f39631m = (HostPortCollectionPage) g0Var.b(kVar.s("ports"), HostPortCollectionPage.class);
        }
        if (kVar.v("sslCertificates")) {
            this.f39633o = (HostSslCertificateCollectionPage) g0Var.b(kVar.s("sslCertificates"), HostSslCertificateCollectionPage.class);
        }
        if (kVar.v("subdomains")) {
            this.f39634p = (SubdomainCollectionPage) g0Var.b(kVar.s("subdomains"), SubdomainCollectionPage.class);
        }
        if (kVar.v("trackers")) {
            this.f39635q = (HostTrackerCollectionPage) g0Var.b(kVar.s("trackers"), HostTrackerCollectionPage.class);
        }
    }
}

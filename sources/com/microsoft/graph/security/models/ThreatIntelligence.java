package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.security.requests.ArticleCollectionPage;
import com.microsoft.graph.security.requests.ArticleIndicatorCollectionPage;
import com.microsoft.graph.security.requests.HostCollectionPage;
import com.microsoft.graph.security.requests.HostComponentCollectionPage;
import com.microsoft.graph.security.requests.HostCookieCollectionPage;
import com.microsoft.graph.security.requests.HostPairCollectionPage;
import com.microsoft.graph.security.requests.HostPortCollectionPage;
import com.microsoft.graph.security.requests.HostSslCertificateCollectionPage;
import com.microsoft.graph.security.requests.HostTrackerCollectionPage;
import com.microsoft.graph.security.requests.IntelligenceProfileCollectionPage;
import com.microsoft.graph.security.requests.IntelligenceProfileIndicatorCollectionPage;
import com.microsoft.graph.security.requests.PassiveDnsRecordCollectionPage;
import com.microsoft.graph.security.requests.SslCertificateCollectionPage;
import com.microsoft.graph.security.requests.SubdomainCollectionPage;
import com.microsoft.graph.security.requests.VulnerabilityCollectionPage;
import com.microsoft.graph.security.requests.WhoisHistoryRecordCollectionPage;
import com.microsoft.graph.security.requests.WhoisRecordCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ThreatIntelligence extends Entity {
    @a
    @c(alternate = {"ArticleIndicators"}, value = "articleIndicators")

    /* renamed from: d  reason: collision with root package name */
    public ArticleIndicatorCollectionPage f39972d;
    @a
    @c(alternate = {"Articles"}, value = "articles")

    /* renamed from: e  reason: collision with root package name */
    public ArticleCollectionPage f39973e;
    @a
    @c(alternate = {"HostComponents"}, value = "hostComponents")

    /* renamed from: f  reason: collision with root package name */
    public HostComponentCollectionPage f39974f;
    @a
    @c(alternate = {"HostCookies"}, value = "hostCookies")

    /* renamed from: g  reason: collision with root package name */
    public HostCookieCollectionPage f39975g;
    @a
    @c(alternate = {"HostPairs"}, value = "hostPairs")

    /* renamed from: h  reason: collision with root package name */
    public HostPairCollectionPage f39976h;
    @a
    @c(alternate = {"HostPorts"}, value = "hostPorts")

    /* renamed from: i  reason: collision with root package name */
    public HostPortCollectionPage f39977i;
    @a
    @c(alternate = {"Hosts"}, value = "hosts")

    /* renamed from: j  reason: collision with root package name */
    public HostCollectionPage f39978j;
    @a
    @c(alternate = {"HostSslCertificates"}, value = "hostSslCertificates")

    /* renamed from: k  reason: collision with root package name */
    public HostSslCertificateCollectionPage f39979k;
    @a
    @c(alternate = {"HostTrackers"}, value = "hostTrackers")

    /* renamed from: l  reason: collision with root package name */
    public HostTrackerCollectionPage f39980l;
    @a
    @c(alternate = {"IntelligenceProfileIndicators"}, value = "intelligenceProfileIndicators")

    /* renamed from: m  reason: collision with root package name */
    public IntelligenceProfileIndicatorCollectionPage f39981m;
    @a
    @c(alternate = {"IntelProfiles"}, value = "intelProfiles")

    /* renamed from: n  reason: collision with root package name */
    public IntelligenceProfileCollectionPage f39982n;
    @a
    @c(alternate = {"PassiveDnsRecords"}, value = "passiveDnsRecords")

    /* renamed from: o  reason: collision with root package name */
    public PassiveDnsRecordCollectionPage f39983o;
    @a
    @c(alternate = {"SslCertificates"}, value = "sslCertificates")

    /* renamed from: p  reason: collision with root package name */
    public SslCertificateCollectionPage f39984p;
    @a
    @c(alternate = {"Subdomains"}, value = "subdomains")

    /* renamed from: q  reason: collision with root package name */
    public SubdomainCollectionPage f39985q;
    @a
    @c(alternate = {"Vulnerabilities"}, value = "vulnerabilities")

    /* renamed from: r  reason: collision with root package name */
    public VulnerabilityCollectionPage f39986r;
    @a
    @c(alternate = {"WhoisHistoryRecords"}, value = "whoisHistoryRecords")

    /* renamed from: s  reason: collision with root package name */
    public WhoisHistoryRecordCollectionPage f39987s;
    @a
    @c(alternate = {"WhoisRecords"}, value = "whoisRecords")

    /* renamed from: t  reason: collision with root package name */
    public WhoisRecordCollectionPage f39988t;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("articleIndicators")) {
            this.f39972d = (ArticleIndicatorCollectionPage) g0Var.b(kVar.s("articleIndicators"), ArticleIndicatorCollectionPage.class);
        }
        if (kVar.v("articles")) {
            this.f39973e = (ArticleCollectionPage) g0Var.b(kVar.s("articles"), ArticleCollectionPage.class);
        }
        if (kVar.v("hostComponents")) {
            this.f39974f = (HostComponentCollectionPage) g0Var.b(kVar.s("hostComponents"), HostComponentCollectionPage.class);
        }
        if (kVar.v("hostCookies")) {
            this.f39975g = (HostCookieCollectionPage) g0Var.b(kVar.s("hostCookies"), HostCookieCollectionPage.class);
        }
        if (kVar.v("hostPairs")) {
            this.f39976h = (HostPairCollectionPage) g0Var.b(kVar.s("hostPairs"), HostPairCollectionPage.class);
        }
        if (kVar.v("hostPorts")) {
            this.f39977i = (HostPortCollectionPage) g0Var.b(kVar.s("hostPorts"), HostPortCollectionPage.class);
        }
        if (kVar.v("hosts")) {
            this.f39978j = (HostCollectionPage) g0Var.b(kVar.s("hosts"), HostCollectionPage.class);
        }
        if (kVar.v("hostSslCertificates")) {
            this.f39979k = (HostSslCertificateCollectionPage) g0Var.b(kVar.s("hostSslCertificates"), HostSslCertificateCollectionPage.class);
        }
        if (kVar.v("hostTrackers")) {
            this.f39980l = (HostTrackerCollectionPage) g0Var.b(kVar.s("hostTrackers"), HostTrackerCollectionPage.class);
        }
        if (kVar.v("intelligenceProfileIndicators")) {
            this.f39981m = (IntelligenceProfileIndicatorCollectionPage) g0Var.b(kVar.s("intelligenceProfileIndicators"), IntelligenceProfileIndicatorCollectionPage.class);
        }
        if (kVar.v("intelProfiles")) {
            this.f39982n = (IntelligenceProfileCollectionPage) g0Var.b(kVar.s("intelProfiles"), IntelligenceProfileCollectionPage.class);
        }
        if (kVar.v("passiveDnsRecords")) {
            this.f39983o = (PassiveDnsRecordCollectionPage) g0Var.b(kVar.s("passiveDnsRecords"), PassiveDnsRecordCollectionPage.class);
        }
        if (kVar.v("sslCertificates")) {
            this.f39984p = (SslCertificateCollectionPage) g0Var.b(kVar.s("sslCertificates"), SslCertificateCollectionPage.class);
        }
        if (kVar.v("subdomains")) {
            this.f39985q = (SubdomainCollectionPage) g0Var.b(kVar.s("subdomains"), SubdomainCollectionPage.class);
        }
        if (kVar.v("vulnerabilities")) {
            this.f39986r = (VulnerabilityCollectionPage) g0Var.b(kVar.s("vulnerabilities"), VulnerabilityCollectionPage.class);
        }
        if (kVar.v("whoisHistoryRecords")) {
            this.f39987s = (WhoisHistoryRecordCollectionPage) g0Var.b(kVar.s("whoisHistoryRecords"), WhoisHistoryRecordCollectionPage.class);
        }
        if (kVar.v("whoisRecords")) {
            this.f39988t = (WhoisRecordCollectionPage) g0Var.b(kVar.s("whoisRecords"), WhoisRecordCollectionPage.class);
        }
    }
}

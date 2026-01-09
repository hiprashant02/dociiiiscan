package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxOrder;
import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class NetworkConnection implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35147a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35148b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ApplicationName"}, value = "applicationName")

    /* renamed from: c  reason: collision with root package name */
    public String f35149c;
    @a
    @c(alternate = {"DestinationAddress"}, value = "destinationAddress")

    /* renamed from: d  reason: collision with root package name */
    public String f35150d;
    @a
    @c(alternate = {"DestinationDomain"}, value = "destinationDomain")

    /* renamed from: e  reason: collision with root package name */
    public String f35151e;
    @a
    @c(alternate = {"DestinationLocation"}, value = "destinationLocation")

    /* renamed from: f  reason: collision with root package name */
    public String f35152f;
    @a
    @c(alternate = {"DestinationPort"}, value = "destinationPort")

    /* renamed from: g  reason: collision with root package name */
    public String f35153g;
    @a
    @c(alternate = {"DestinationUrl"}, value = "destinationUrl")

    /* renamed from: h  reason: collision with root package name */
    public String f35154h;
    @a
    @c(alternate = {"Direction"}, value = BoxOrder.FIELD_DIRECTION)

    /* renamed from: i  reason: collision with root package name */
    public ConnectionDirection f35155i;
    @a
    @c(alternate = {"DomainRegisteredDateTime"}, value = "domainRegisteredDateTime")

    /* renamed from: j  reason: collision with root package name */
    public OffsetDateTime f35156j;
    @a
    @c(alternate = {"LocalDnsName"}, value = "localDnsName")

    /* renamed from: k  reason: collision with root package name */
    public String f35157k;
    @a
    @c(alternate = {"NatDestinationAddress"}, value = "natDestinationAddress")

    /* renamed from: l  reason: collision with root package name */
    public String f35158l;
    @a
    @c(alternate = {"NatDestinationPort"}, value = "natDestinationPort")

    /* renamed from: m  reason: collision with root package name */
    public String f35159m;
    @a
    @c(alternate = {"NatSourceAddress"}, value = "natSourceAddress")

    /* renamed from: n  reason: collision with root package name */
    public String f35160n;
    @a
    @c(alternate = {"NatSourcePort"}, value = "natSourcePort")

    /* renamed from: o  reason: collision with root package name */
    public String f35161o;
    @a
    @c(alternate = {"Protocol"}, value = b9.i.C)

    /* renamed from: p  reason: collision with root package name */
    public SecurityNetworkProtocol f35162p;
    @a
    @c(alternate = {"RiskScore"}, value = "riskScore")

    /* renamed from: q  reason: collision with root package name */
    public String f35163q;
    @a
    @c(alternate = {"SourceAddress"}, value = "sourceAddress")

    /* renamed from: r  reason: collision with root package name */
    public String f35164r;
    @a
    @c(alternate = {"SourceLocation"}, value = "sourceLocation")

    /* renamed from: s  reason: collision with root package name */
    public String f35165s;
    @a
    @c(alternate = {"SourcePort"}, value = "sourcePort")

    /* renamed from: t  reason: collision with root package name */
    public String f35166t;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: u  reason: collision with root package name */
    public ConnectionStatus f35167u;
    @a
    @c(alternate = {"UrlParameters"}, value = "urlParameters")

    /* renamed from: v  reason: collision with root package name */
    public String f35168v;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35148b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

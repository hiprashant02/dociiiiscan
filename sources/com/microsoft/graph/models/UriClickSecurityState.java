package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UriClickSecurityState implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38068a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38069b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ClickAction"}, value = "clickAction")

    /* renamed from: c  reason: collision with root package name */
    public String f38070c;
    @a
    @c(alternate = {"ClickDateTime"}, value = "clickDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f38071d;
    @a
    @c(alternate = {"Id"}, value = "id")

    /* renamed from: e  reason: collision with root package name */
    public String f38072e;
    @a
    @c(alternate = {"SourceId"}, value = "sourceId")

    /* renamed from: f  reason: collision with root package name */
    public String f38073f;
    @a
    @c(alternate = {"UriDomain"}, value = "uriDomain")

    /* renamed from: g  reason: collision with root package name */
    public String f38074g;
    @a
    @c(alternate = {"Verdict"}, value = "verdict")

    /* renamed from: h  reason: collision with root package name */
    public String f38075h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38069b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SharingLink implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37073a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37074b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Application"}, value = "application")

    /* renamed from: c  reason: collision with root package name */
    public Identity f37075c;
    @a
    @c(alternate = {"PreventsDownload"}, value = "preventsDownload")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f37076d;
    @a
    @c(alternate = {"Scope"}, value = "scope")

    /* renamed from: e  reason: collision with root package name */
    public String f37077e;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: f  reason: collision with root package name */
    public String f37078f;
    @a
    @c(alternate = {"WebHtml"}, value = "webHtml")

    /* renamed from: g  reason: collision with root package name */
    public String f37079g;
    @a
    @c(alternate = {"WebUrl"}, value = "webUrl")

    /* renamed from: h  reason: collision with root package name */
    public String f37080h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37074b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.PrinterShareCollectionPage;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserPrint implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38418a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38419b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"RecentPrinterShares"}, value = "recentPrinterShares")

    /* renamed from: c  reason: collision with root package name */
    public PrinterShareCollectionPage f38420c;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38419b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

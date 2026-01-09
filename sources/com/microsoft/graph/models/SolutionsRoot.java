package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.BookingBusinessCollectionPage;
import com.microsoft.graph.requests.BookingCurrencyCollectionPage;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SolutionsRoot implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37259a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37260b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"BookingBusinesses"}, value = "bookingBusinesses")

    /* renamed from: c  reason: collision with root package name */
    public BookingBusinessCollectionPage f37261c;
    @a
    @c(alternate = {"BookingCurrencies"}, value = "bookingCurrencies")

    /* renamed from: d  reason: collision with root package name */
    public BookingCurrencyCollectionPage f37262d;
    @a
    @c(alternate = {"VirtualEvents"}, value = "virtualEvents")

    /* renamed from: e  reason: collision with root package name */
    public VirtualEventsRoot f37263e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37260b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("bookingBusinesses")) {
            this.f37261c = (BookingBusinessCollectionPage) g0Var.b(kVar.s("bookingBusinesses"), BookingBusinessCollectionPage.class);
        }
        if (kVar.v("bookingCurrencies")) {
            this.f37262d = (BookingCurrencyCollectionPage) g0Var.b(kVar.s("bookingCurrencies"), BookingCurrencyCollectionPage.class);
        }
    }
}

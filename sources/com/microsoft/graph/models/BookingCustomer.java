package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BookingCustomer extends BookingCustomerBase {
    @a
    @c(alternate = {"Addresses"}, value = "addresses")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<PhysicalAddress> f31814d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f31815e;
    @a
    @c(alternate = {"EmailAddress"}, value = "emailAddress")

    /* renamed from: f  reason: collision with root package name */
    public String f31816f;
    @a
    @c(alternate = {"Phones"}, value = "phones")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<Phone> f31817g;

    @Override // com.microsoft.graph.models.BookingCustomerBase, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

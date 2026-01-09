package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DomainDnsMxRecord extends DomainDnsRecord {
    @a
    @c(alternate = {"MailExchange"}, value = "mailExchange")

    /* renamed from: i  reason: collision with root package name */
    public String f33328i;
    @a
    @c(alternate = {"Preference"}, value = "preference")

    /* renamed from: j  reason: collision with root package name */
    public Integer f33329j;

    @Override // com.microsoft.graph.models.DomainDnsRecord, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

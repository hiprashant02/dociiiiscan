package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EmailPayloadDetail extends PayloadDetail {
    @a
    @c(alternate = {"FromEmail"}, value = "fromEmail")

    /* renamed from: f  reason: collision with root package name */
    public String f33621f;
    @a
    @c(alternate = {"FromName"}, value = "fromName")

    /* renamed from: g  reason: collision with root package name */
    public String f33622g;
    @a
    @c(alternate = {"IsExternalSender"}, value = "isExternalSender")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f33623h;
    @a
    @c(alternate = {"Subject"}, value = "subject")

    /* renamed from: i  reason: collision with root package name */
    public String f33624i;

    @Override // com.microsoft.graph.models.PayloadDetail, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

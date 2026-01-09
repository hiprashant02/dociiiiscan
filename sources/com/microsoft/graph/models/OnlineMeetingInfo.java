package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OnlineMeetingInfo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35384a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35385b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ConferenceId"}, value = "conferenceId")

    /* renamed from: c  reason: collision with root package name */
    public String f35386c;
    @a
    @c(alternate = {"JoinUrl"}, value = "joinUrl")

    /* renamed from: d  reason: collision with root package name */
    public String f35387d;
    @a
    @c(alternate = {"Phones"}, value = "phones")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<Phone> f35388e;
    @a
    @c(alternate = {"QuickDial"}, value = "quickDial")

    /* renamed from: f  reason: collision with root package name */
    public String f35389f;
    @a
    @c(alternate = {"TollFreeNumbers"}, value = "tollFreeNumbers")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<String> f35390g;
    @a
    @c(alternate = {"TollNumber"}, value = "tollNumber")

    /* renamed from: h  reason: collision with root package name */
    public String f35391h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35385b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

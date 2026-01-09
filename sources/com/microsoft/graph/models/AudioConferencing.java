package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AudioConferencing implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31581a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31582b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ConferenceId"}, value = "conferenceId")

    /* renamed from: c  reason: collision with root package name */
    public String f31583c;
    @a
    @c(alternate = {"DialinUrl"}, value = "dialinUrl")

    /* renamed from: d  reason: collision with root package name */
    public String f31584d;
    @a
    @c(alternate = {"TollFreeNumber"}, value = "tollFreeNumber")

    /* renamed from: e  reason: collision with root package name */
    public String f31585e;
    @a
    @c(alternate = {"TollFreeNumbers"}, value = "tollFreeNumbers")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<String> f31586f;
    @a
    @c(alternate = {"TollNumber"}, value = "tollNumber")

    /* renamed from: g  reason: collision with root package name */
    public String f31587g;
    @a
    @c(alternate = {"TollNumbers"}, value = "tollNumbers")

    /* renamed from: h  reason: collision with root package name */
    public java.util.List<String> f31588h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31582b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

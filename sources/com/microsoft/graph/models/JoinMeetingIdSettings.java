package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class JoinMeetingIdSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34372a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34373b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"IsPasscodeRequired"}, value = "isPasscodeRequired")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f34374c;
    @a
    @c(alternate = {"JoinMeetingId"}, value = "joinMeetingId")

    /* renamed from: d  reason: collision with root package name */
    public String f34375d;
    @a
    @c(alternate = {"Passcode"}, value = "passcode")

    /* renamed from: e  reason: collision with root package name */
    public String f34376e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34373b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

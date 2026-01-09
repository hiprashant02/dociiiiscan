package com.microsoft.graph.callrecords.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Media implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30349a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30350b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CalleeDevice"}, value = "calleeDevice")

    /* renamed from: c  reason: collision with root package name */
    public DeviceInfo f30351c;
    @a
    @c(alternate = {"CalleeNetwork"}, value = "calleeNetwork")

    /* renamed from: d  reason: collision with root package name */
    public NetworkInfo f30352d;
    @a
    @c(alternate = {"CallerDevice"}, value = "callerDevice")

    /* renamed from: e  reason: collision with root package name */
    public DeviceInfo f30353e;
    @a
    @c(alternate = {"CallerNetwork"}, value = "callerNetwork")

    /* renamed from: f  reason: collision with root package name */
    public NetworkInfo f30354f;
    @a
    @c(alternate = {"Label"}, value = "label")

    /* renamed from: g  reason: collision with root package name */
    public String f30355g;
    @a
    @c(alternate = {"Streams"}, value = "streams")

    /* renamed from: h  reason: collision with root package name */
    public List<MediaStream> f30356h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30350b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

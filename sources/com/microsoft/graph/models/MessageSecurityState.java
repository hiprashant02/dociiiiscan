package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MessageSecurityState implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35030a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35031b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ConnectingIP"}, value = "connectingIP")

    /* renamed from: c  reason: collision with root package name */
    public String f35032c;
    @a
    @c(alternate = {"DeliveryAction"}, value = "deliveryAction")

    /* renamed from: d  reason: collision with root package name */
    public String f35033d;
    @a
    @c(alternate = {"DeliveryLocation"}, value = "deliveryLocation")

    /* renamed from: e  reason: collision with root package name */
    public String f35034e;
    @a
    @c(alternate = {"Directionality"}, value = "directionality")

    /* renamed from: f  reason: collision with root package name */
    public String f35035f;
    @a
    @c(alternate = {"InternetMessageId"}, value = "internetMessageId")

    /* renamed from: g  reason: collision with root package name */
    public String f35036g;
    @a
    @c(alternate = {"MessageFingerprint"}, value = "messageFingerprint")

    /* renamed from: h  reason: collision with root package name */
    public String f35037h;
    @a
    @c(alternate = {"MessageReceivedDateTime"}, value = "messageReceivedDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f35038i;
    @a
    @c(alternate = {"MessageSubject"}, value = "messageSubject")

    /* renamed from: j  reason: collision with root package name */
    public String f35039j;
    @a
    @c(alternate = {"NetworkMessageId"}, value = "networkMessageId")

    /* renamed from: k  reason: collision with root package name */
    public String f35040k;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35031b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}

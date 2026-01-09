package com.google.firebase.messaging;

import com.box.androidsdk.content.models.BoxEvent;
import com.box.androidsdk.content.models.BoxRealTimeServer;
import com.google.firebase.messaging.reporting.MessagingClientEvent;
/* compiled from: AutoProtoEncoderDoNotUseEncoder.java */
/* loaded from: classes2.dex */
public final class a implements mc.a {

    /* renamed from: a  reason: collision with root package name */
    public static final mc.a f19444a = new a();

    /* compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    /* renamed from: com.google.firebase.messaging.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    private static final class C0368a implements lc.c<MessagingClientEvent> {

        /* renamed from: a  reason: collision with root package name */
        static final C0368a f19445a = new C0368a();

        /* renamed from: b  reason: collision with root package name */
        private static final lc.b f19446b = lc.b.a("projectNumber").b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();

        /* renamed from: c  reason: collision with root package name */
        private static final lc.b f19447c = lc.b.a("messageId").b(com.google.firebase.encoders.proto.a.b().c(2).a()).a();

        /* renamed from: d  reason: collision with root package name */
        private static final lc.b f19448d = lc.b.a("instanceId").b(com.google.firebase.encoders.proto.a.b().c(3).a()).a();

        /* renamed from: e  reason: collision with root package name */
        private static final lc.b f19449e = lc.b.a("messageType").b(com.google.firebase.encoders.proto.a.b().c(4).a()).a();

        /* renamed from: f  reason: collision with root package name */
        private static final lc.b f19450f = lc.b.a("sdkPlatform").b(com.google.firebase.encoders.proto.a.b().c(5).a()).a();

        /* renamed from: g  reason: collision with root package name */
        private static final lc.b f19451g = lc.b.a("packageName").b(com.google.firebase.encoders.proto.a.b().c(6).a()).a();

        /* renamed from: h  reason: collision with root package name */
        private static final lc.b f19452h = lc.b.a("collapseKey").b(com.google.firebase.encoders.proto.a.b().c(7).a()).a();

        /* renamed from: i  reason: collision with root package name */
        private static final lc.b f19453i = lc.b.a("priority").b(com.google.firebase.encoders.proto.a.b().c(8).a()).a();

        /* renamed from: j  reason: collision with root package name */
        private static final lc.b f19454j = lc.b.a(BoxRealTimeServer.FIELD_TTL).b(com.google.firebase.encoders.proto.a.b().c(9).a()).a();

        /* renamed from: k  reason: collision with root package name */
        private static final lc.b f19455k = lc.b.a("topic").b(com.google.firebase.encoders.proto.a.b().c(10).a()).a();

        /* renamed from: l  reason: collision with root package name */
        private static final lc.b f19456l = lc.b.a("bulkId").b(com.google.firebase.encoders.proto.a.b().c(11).a()).a();

        /* renamed from: m  reason: collision with root package name */
        private static final lc.b f19457m = lc.b.a(BoxEvent.TYPE).b(com.google.firebase.encoders.proto.a.b().c(12).a()).a();

        /* renamed from: n  reason: collision with root package name */
        private static final lc.b f19458n = lc.b.a("analyticsLabel").b(com.google.firebase.encoders.proto.a.b().c(13).a()).a();

        /* renamed from: o  reason: collision with root package name */
        private static final lc.b f19459o = lc.b.a("campaignId").b(com.google.firebase.encoders.proto.a.b().c(14).a()).a();

        /* renamed from: p  reason: collision with root package name */
        private static final lc.b f19460p = lc.b.a("composerLabel").b(com.google.firebase.encoders.proto.a.b().c(15).a()).a();

        private C0368a() {
        }

        @Override // lc.c
        /* renamed from: a */
        public void encode(MessagingClientEvent messagingClientEvent, lc.d dVar) {
            dVar.add(f19446b, messagingClientEvent.l());
            dVar.add(f19447c, messagingClientEvent.h());
            dVar.add(f19448d, messagingClientEvent.g());
            dVar.add(f19449e, messagingClientEvent.i());
            dVar.add(f19450f, messagingClientEvent.m());
            dVar.add(f19451g, messagingClientEvent.j());
            dVar.add(f19452h, messagingClientEvent.d());
            dVar.add(f19453i, messagingClientEvent.k());
            dVar.add(f19454j, messagingClientEvent.o());
            dVar.add(f19455k, messagingClientEvent.n());
            dVar.add(f19456l, messagingClientEvent.b());
            dVar.add(f19457m, messagingClientEvent.f());
            dVar.add(f19458n, messagingClientEvent.a());
            dVar.add(f19459o, messagingClientEvent.c());
            dVar.add(f19460p, messagingClientEvent.e());
        }
    }

    /* compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    /* loaded from: classes2.dex */
    private static final class b implements lc.c<gd.a> {

        /* renamed from: a  reason: collision with root package name */
        static final b f19461a = new b();

        /* renamed from: b  reason: collision with root package name */
        private static final lc.b f19462b = lc.b.a("messagingClientEvent").b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();

        private b() {
        }

        @Override // lc.c
        /* renamed from: a */
        public void encode(gd.a aVar, lc.d dVar) {
            dVar.add(f19462b, aVar.a());
        }
    }

    /* compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    /* loaded from: classes2.dex */
    private static final class c implements lc.c<i0> {

        /* renamed from: a  reason: collision with root package name */
        static final c f19463a = new c();

        /* renamed from: b  reason: collision with root package name */
        private static final lc.b f19464b = lc.b.d("messagingClientEventExtension");

        private c() {
        }

        @Override // lc.c
        /* renamed from: a */
        public void encode(i0 i0Var, lc.d dVar) {
            dVar.add(f19464b, i0Var.b());
        }
    }

    private a() {
    }

    @Override // mc.a
    public void configure(mc.b<?> bVar) {
        bVar.registerEncoder(i0.class, c.f19463a);
        bVar.registerEncoder(gd.a.class, b.f19461a);
        bVar.registerEncoder(MessagingClientEvent.class, C0368a.f19445a);
    }
}

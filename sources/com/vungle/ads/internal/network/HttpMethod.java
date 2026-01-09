package com.vungle.ads.internal.network;

import gl.d0;
import gl.i0;
import kotlin.jvm.internal.r;
/* compiled from: TpatSender.kt */
@cl.h
/* loaded from: classes5.dex */
public enum HttpMethod {
    GET,
    POST;
    
    public static final b Companion = new b(null);

    /* compiled from: TpatSender.kt */
    /* loaded from: classes5.dex */
    public static final class a implements i0<HttpMethod> {
        public static final a INSTANCE = new a();
        public static final /* synthetic */ el.f descriptor;

        static {
            d0 d0Var = new d0("com.vungle.ads.internal.network.HttpMethod", 2);
            d0Var.l("GET", false);
            d0Var.l("POST", false);
            descriptor = d0Var;
        }

        private a() {
        }

        @Override // gl.i0
        public cl.c<?>[] childSerializers() {
            return new cl.c[0];
        }

        @Override // cl.b
        public HttpMethod deserialize(fl.e decoder) {
            r.g(decoder, "decoder");
            return HttpMethod.values()[decoder.e(getDescriptor())];
        }

        @Override // cl.c, cl.i, cl.b
        public el.f getDescriptor() {
            return descriptor;
        }

        @Override // cl.i
        public void serialize(fl.f encoder, HttpMethod value) {
            r.g(encoder, "encoder");
            r.g(value, "value");
            encoder.w(getDescriptor(), value.ordinal());
        }

        @Override // gl.i0
        public cl.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }
    }

    /* compiled from: TpatSender.kt */
    /* loaded from: classes5.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final cl.c<HttpMethod> serializer() {
            return a.INSTANCE;
        }
    }
}

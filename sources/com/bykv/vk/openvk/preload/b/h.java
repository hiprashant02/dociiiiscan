package com.bykv.vk.openvk.preload.b;
/* compiled from: Pipe.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    Class<? extends d> f10353a;

    /* renamed from: b  reason: collision with root package name */
    private com.bykv.vk.openvk.preload.b.b.a f10354b;

    /* renamed from: c  reason: collision with root package name */
    private Object[] f10355c;

    /* compiled from: Pipe.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private Class<? extends d> f10356a;

        /* renamed from: b  reason: collision with root package name */
        private com.bykv.vk.openvk.preload.b.b.a f10357b;

        /* renamed from: c  reason: collision with root package name */
        private Object[] f10358c;

        private a() {
        }

        public static a a() {
            return new a();
        }

        public final h b() {
            return new h(this, (byte) 0);
        }

        public final a a(Class<? extends d> cls) {
            if (cls != null) {
                this.f10356a = cls;
                return this;
            }
            throw new IllegalArgumentException("interceptor class == null");
        }

        public final a a(com.bykv.vk.openvk.preload.b.b.a aVar) {
            this.f10357b = aVar;
            return this;
        }

        public final a a(Object... objArr) {
            this.f10358c = objArr;
            return this;
        }
    }

    /* synthetic */ h(a aVar, byte b10) {
        this(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final com.bykv.vk.openvk.preload.b.b.a a() {
        return this.f10354b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object[] b() {
        return this.f10355c;
    }

    private h(a aVar) {
        this.f10353a = aVar.f10356a;
        this.f10354b = aVar.f10357b;
        this.f10355c = aVar.f10358c;
        if (this.f10353a == null) {
            throw new IllegalArgumentException("Interceptor class == null");
        }
    }
}

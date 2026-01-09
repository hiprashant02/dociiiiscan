package ka;

import com.google.firebase.encoders.proto.Protobuf;
/* compiled from: GlobalMetrics.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: b  reason: collision with root package name */
    private static final b f47576b = new a().a();

    /* renamed from: a  reason: collision with root package name */
    private final d f47577a;

    /* compiled from: GlobalMetrics.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private d f47578a = null;

        a() {
        }

        public b a() {
            return new b(this.f47578a);
        }

        public a b(d dVar) {
            this.f47578a = dVar;
            return this;
        }
    }

    b(d dVar) {
        this.f47577a = dVar;
    }

    public static a b() {
        return new a();
    }

    @Protobuf(tag = 1)
    public d a() {
        return this.f47577a;
    }
}

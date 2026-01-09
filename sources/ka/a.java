package ka;

import com.google.firebase.encoders.proto.Protobuf;
import ia.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* compiled from: ClientMetrics.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: e  reason: collision with root package name */
    private static final a f47567e = new C0610a().b();

    /* renamed from: a  reason: collision with root package name */
    private final e f47568a;

    /* renamed from: b  reason: collision with root package name */
    private final List<c> f47569b;

    /* renamed from: c  reason: collision with root package name */
    private final b f47570c;

    /* renamed from: d  reason: collision with root package name */
    private final String f47571d;

    /* compiled from: ClientMetrics.java */
    /* renamed from: ka.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0610a {

        /* renamed from: a  reason: collision with root package name */
        private e f47572a = null;

        /* renamed from: b  reason: collision with root package name */
        private List<c> f47573b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        private b f47574c = null;

        /* renamed from: d  reason: collision with root package name */
        private String f47575d = "";

        C0610a() {
        }

        public C0610a a(c cVar) {
            this.f47573b.add(cVar);
            return this;
        }

        public a b() {
            return new a(this.f47572a, Collections.unmodifiableList(this.f47573b), this.f47574c, this.f47575d);
        }

        public C0610a c(String str) {
            this.f47575d = str;
            return this;
        }

        public C0610a d(b bVar) {
            this.f47574c = bVar;
            return this;
        }

        public C0610a e(e eVar) {
            this.f47572a = eVar;
            return this;
        }
    }

    a(e eVar, List<c> list, b bVar, String str) {
        this.f47568a = eVar;
        this.f47569b = list;
        this.f47570c = bVar;
        this.f47571d = str;
    }

    public static C0610a e() {
        return new C0610a();
    }

    @Protobuf(tag = 4)
    public String a() {
        return this.f47571d;
    }

    @Protobuf(tag = 3)
    public b b() {
        return this.f47570c;
    }

    @Protobuf(tag = 2)
    public List<c> c() {
        return this.f47569b;
    }

    @Protobuf(tag = 1)
    public e d() {
        return this.f47568a;
    }

    public byte[] f() {
        return l.a(this);
    }
}

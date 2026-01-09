package il;

import java.util.List;
import jk.l;
import kotlin.jvm.internal.r;
/* compiled from: SerializersModule.kt */
/* loaded from: classes5.dex */
public abstract class a {

    /* compiled from: SerializersModule.kt */
    /* renamed from: il.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static final class C0579a extends a {

        /* renamed from: a  reason: collision with root package name */
        private final cl.c<?> f45177a;

        @Override // il.a
        public cl.c<?> a(List<? extends cl.c<?>> typeArgumentsSerializers) {
            r.g(typeArgumentsSerializers, "typeArgumentsSerializers");
            return this.f45177a;
        }

        public final cl.c<?> b() {
            return this.f45177a;
        }

        public boolean equals(Object obj) {
            if ((obj instanceof C0579a) && r.b(((C0579a) obj).f45177a, this.f45177a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f45177a.hashCode();
        }
    }

    /* compiled from: SerializersModule.kt */
    /* loaded from: classes5.dex */
    public static final class b extends a {

        /* renamed from: a  reason: collision with root package name */
        private final l<List<? extends cl.c<?>>, cl.c<?>> f45178a;

        @Override // il.a
        public cl.c<?> a(List<? extends cl.c<?>> typeArgumentsSerializers) {
            r.g(typeArgumentsSerializers, "typeArgumentsSerializers");
            return this.f45178a.invoke(typeArgumentsSerializers);
        }

        public final l<List<? extends cl.c<?>>, cl.c<?>> b() {
            return this.f45178a;
        }
    }

    private a() {
    }

    public abstract cl.c<?> a(List<? extends cl.c<?>> list);
}

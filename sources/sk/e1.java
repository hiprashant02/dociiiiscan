package sk;

import bk.i;
import java.io.Closeable;
/* compiled from: Executors.kt */
/* loaded from: classes5.dex */
public abstract class e1 extends d0 implements Closeable {

    /* renamed from: c  reason: collision with root package name */
    public static final a f52534c = new a(null);

    /* compiled from: Executors.kt */
    /* loaded from: classes5.dex */
    public static final class a extends bk.b<d0, e1> {

        /* compiled from: Executors.kt */
        /* renamed from: sk.e1$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        static final class C0704a extends kotlin.jvm.internal.s implements jk.l<i.b, e1> {

            /* renamed from: e  reason: collision with root package name */
            public static final C0704a f52535e = new C0704a();

            C0704a() {
                super(1);
            }

            @Override // jk.l
            /* renamed from: a */
            public final e1 invoke(i.b bVar) {
                if (bVar instanceof e1) {
                    return (e1) bVar;
                }
                return null;
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        private a() {
            super(d0.f52529b, C0704a.f52535e);
        }
    }
}

package j2;

import androidx.lifecycle.LiveData;
/* compiled from: LiveDataUtils.java */
/* loaded from: classes.dex */
public class n {

    /* JADX INFO: Add missing generic type declarations: [In] */
    /* compiled from: LiveDataUtils.java */
    /* loaded from: classes.dex */
    class a<In> implements androidx.lifecycle.u<In> {

        /* renamed from: a  reason: collision with root package name */
        Out f46899a = null;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ k2.b f46900b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Object f46901c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ m.a f46902d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ androidx.lifecycle.r f46903e;

        /* compiled from: LiveDataUtils.java */
        /* renamed from: j2.n$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0594a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Object f46904a;

            RunnableC0594a(Object obj) {
                this.f46904a = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, Out] */
            @Override // java.lang.Runnable
            public void run() {
                synchronized (a.this.f46901c) {
                    ?? apply = a.this.f46902d.apply(this.f46904a);
                    a aVar = a.this;
                    Out out = aVar.f46899a;
                    if (out == 0 && apply != 0) {
                        aVar.f46899a = apply;
                        aVar.f46903e.m(apply);
                    } else if (out != 0 && !out.equals(apply)) {
                        a aVar2 = a.this;
                        aVar2.f46899a = apply;
                        aVar2.f46903e.m(apply);
                    }
                }
            }
        }

        a(k2.b bVar, Object obj, m.a aVar, androidx.lifecycle.r rVar) {
            this.f46900b = bVar;
            this.f46901c = obj;
            this.f46902d = aVar;
            this.f46903e = rVar;
        }

        @Override // androidx.lifecycle.u
        public void a(In in2) {
            this.f46900b.d(new RunnableC0594a(in2));
        }
    }

    public static <In, Out> LiveData<Out> a(LiveData<In> liveData, m.a<In, Out> aVar, k2.b bVar) {
        Object obj = new Object();
        androidx.lifecycle.r rVar = new androidx.lifecycle.r();
        rVar.p(liveData, new a(bVar, obj, aVar, rVar));
        return rVar;
    }
}

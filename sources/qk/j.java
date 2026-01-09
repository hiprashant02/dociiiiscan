package qk;

import java.util.Iterator;
import kotlin.jvm.internal.r;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Sequences.kt */
/* loaded from: classes5.dex */
public class j extends i {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: Sequences.kt */
    /* loaded from: classes5.dex */
    public static final class a<T> implements d<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Iterator f51140a;

        public a(Iterator it2) {
            this.f51140a = it2;
        }

        @Override // qk.d
        public Iterator<T> iterator() {
            return this.f51140a;
        }
    }

    public static <T> d<T> c(Iterator<? extends T> it2) {
        d<T> d10;
        r.g(it2, "<this>");
        d10 = d(new a(it2));
        return d10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> d<T> d(d<? extends T> dVar) {
        r.g(dVar, "<this>");
        if (!(dVar instanceof qk.a)) {
            return new qk.a(dVar);
        }
        return dVar;
    }
}

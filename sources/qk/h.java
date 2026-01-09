package qk;

import java.util.Iterator;
import jk.p;
import kotlin.jvm.internal.r;
import xj.e0;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SequenceBuilder.kt */
/* loaded from: classes5.dex */
public class h {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: Sequences.kt */
    /* loaded from: classes5.dex */
    public static final class a<T> implements d<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ p f51139a;

        public a(p pVar) {
            this.f51139a = pVar;
        }

        @Override // qk.d
        public Iterator<T> iterator() {
            return h.a(this.f51139a);
        }
    }

    public static final <T> Iterator<T> a(p<? super f<? super T>, ? super bk.e<? super e0>, ? extends Object> block) {
        bk.e<? super e0> a10;
        r.g(block, "block");
        e eVar = new e();
        a10 = ck.b.a(block, eVar, eVar);
        eVar.g(a10);
        return eVar;
    }

    public static <T> d<T> b(p<? super f<? super T>, ? super bk.e<? super e0>, ? extends Object> block) {
        r.g(block, "block");
        return new a(block);
    }
}

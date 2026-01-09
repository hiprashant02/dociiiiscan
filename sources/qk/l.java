package qk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.r;
import yj.q;
/* compiled from: _Sequences.kt */
/* loaded from: classes5.dex */
public class l extends k {

    /* compiled from: Iterables.kt */
    /* loaded from: classes5.dex */
    public static final class a<T> implements Iterable<T>, kk.a {

        /* renamed from: a */
        final /* synthetic */ d f51141a;

        public a(d dVar) {
            this.f51141a = dVar;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this.f51141a.iterator();
        }
    }

    public static <T> Iterable<T> e(d<? extends T> dVar) {
        r.g(dVar, "<this>");
        return new a(dVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> d<T> f(d<? extends T> dVar, int i10) {
        boolean z10;
        r.g(dVar, "<this>");
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i10 != 0) {
                if (dVar instanceof c) {
                    return ((c) dVar).a(i10);
                }
                return new b(dVar, i10);
            }
            return dVar;
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    public static final <T, A extends Appendable> A g(d<? extends T> dVar, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, jk.l<? super T, ? extends CharSequence> lVar) {
        r.g(dVar, "<this>");
        r.g(buffer, "buffer");
        r.g(separator, "separator");
        r.g(prefix, "prefix");
        r.g(postfix, "postfix");
        r.g(truncated, "truncated");
        buffer.append(prefix);
        int i11 = 0;
        for (T t10 : dVar) {
            i11++;
            if (i11 > 1) {
                buffer.append(separator);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            kotlin.text.k.a(buffer, t10, lVar);
        }
        if (i10 >= 0 && i11 > i10) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static final <T> String h(d<? extends T> dVar, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, jk.l<? super T, ? extends CharSequence> lVar) {
        r.g(dVar, "<this>");
        r.g(separator, "separator");
        r.g(prefix, "prefix");
        r.g(postfix, "postfix");
        r.g(truncated, "truncated");
        return ((StringBuilder) g(dVar, new StringBuilder(), separator, prefix, postfix, i10, truncated, lVar)).toString();
    }

    public static /* synthetic */ String i(d dVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, jk.l lVar, int i11, Object obj) {
        CharSequence charSequence5;
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence6 = "";
        if ((i11 & 2) != 0) {
            charSequence5 = "";
        } else {
            charSequence5 = charSequence2;
        }
        if ((i11 & 4) == 0) {
            charSequence6 = charSequence3;
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        int i12 = i10;
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i11 & 32) != 0) {
            lVar = null;
        }
        return h(dVar, charSequence, charSequence5, charSequence6, i12, charSequence7, lVar);
    }

    public static <T, R> d<R> j(d<? extends T> dVar, jk.l<? super T, ? extends R> transform) {
        r.g(dVar, "<this>");
        r.g(transform, "transform");
        return new m(dVar, transform);
    }

    public static <T> List<T> k(d<? extends T> dVar) {
        List<T> d10;
        List<T> j10;
        r.g(dVar, "<this>");
        Iterator<? extends T> it2 = dVar.iterator();
        if (!it2.hasNext()) {
            j10 = yj.r.j();
            return j10;
        }
        T next = it2.next();
        if (!it2.hasNext()) {
            d10 = q.d(next);
            return d10;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it2.hasNext()) {
            arrayList.add(it2.next());
        }
        return arrayList;
    }
}

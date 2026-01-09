package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Strings.kt */
/* loaded from: classes5.dex */
public final class f implements qk.d<ok.d> {

    /* renamed from: a  reason: collision with root package name */
    private final CharSequence f48084a;

    /* renamed from: b  reason: collision with root package name */
    private final int f48085b;

    /* renamed from: c  reason: collision with root package name */
    private final int f48086c;

    /* renamed from: d  reason: collision with root package name */
    private final jk.p<CharSequence, Integer, xj.o<Integer, Integer>> f48087d;

    /* compiled from: Strings.kt */
    /* loaded from: classes5.dex */
    public static final class a implements Iterator<ok.d>, kk.a {

        /* renamed from: a  reason: collision with root package name */
        private int f48088a = -1;

        /* renamed from: b  reason: collision with root package name */
        private int f48089b;

        /* renamed from: c  reason: collision with root package name */
        private int f48090c;

        /* renamed from: d  reason: collision with root package name */
        private ok.d f48091d;

        /* renamed from: e  reason: collision with root package name */
        private int f48092e;

        a() {
            int f10;
            f10 = ok.g.f(f.this.f48085b, 0, f.this.f48084a.length());
            this.f48089b = f10;
            this.f48090c = f10;
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
            if (r0 < r6.f48093f.f48086c) goto L13;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final void a() {
            /*
                r6 = this;
                int r0 = r6.f48090c
                r1 = 0
                if (r0 >= 0) goto Lc
                r6.f48088a = r1
                r0 = 0
                r6.f48091d = r0
                goto L9e
            Lc:
                kotlin.text.f r0 = kotlin.text.f.this
                int r0 = kotlin.text.f.d(r0)
                r2 = -1
                r3 = 1
                if (r0 <= 0) goto L23
                int r0 = r6.f48092e
                int r0 = r0 + r3
                r6.f48092e = r0
                kotlin.text.f r4 = kotlin.text.f.this
                int r4 = kotlin.text.f.d(r4)
                if (r0 >= r4) goto L31
            L23:
                int r0 = r6.f48090c
                kotlin.text.f r4 = kotlin.text.f.this
                java.lang.CharSequence r4 = kotlin.text.f.c(r4)
                int r4 = r4.length()
                if (r0 <= r4) goto L47
            L31:
                ok.d r0 = new ok.d
                int r1 = r6.f48089b
                kotlin.text.f r4 = kotlin.text.f.this
                java.lang.CharSequence r4 = kotlin.text.f.c(r4)
                int r4 = kotlin.text.j.U(r4)
                r0.<init>(r1, r4)
                r6.f48091d = r0
                r6.f48090c = r2
                goto L9c
            L47:
                kotlin.text.f r0 = kotlin.text.f.this
                jk.p r0 = kotlin.text.f.b(r0)
                kotlin.text.f r4 = kotlin.text.f.this
                java.lang.CharSequence r4 = kotlin.text.f.c(r4)
                int r5 = r6.f48090c
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r0 = r0.invoke(r4, r5)
                xj.o r0 = (xj.o) r0
                if (r0 != 0) goto L77
                ok.d r0 = new ok.d
                int r1 = r6.f48089b
                kotlin.text.f r4 = kotlin.text.f.this
                java.lang.CharSequence r4 = kotlin.text.f.c(r4)
                int r4 = kotlin.text.j.U(r4)
                r0.<init>(r1, r4)
                r6.f48091d = r0
                r6.f48090c = r2
                goto L9c
            L77:
                java.lang.Object r2 = r0.a()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.b()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r4 = r6.f48089b
                ok.d r4 = ok.e.l(r4, r2)
                r6.f48091d = r4
                int r2 = r2 + r0
                r6.f48089b = r2
                if (r0 != 0) goto L99
                r1 = r3
            L99:
                int r2 = r2 + r1
                r6.f48090c = r2
            L9c:
                r6.f48088a = r3
            L9e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.text.f.a.a():void");
        }

        @Override // java.util.Iterator
        /* renamed from: b */
        public ok.d next() {
            if (this.f48088a == -1) {
                a();
            }
            if (this.f48088a != 0) {
                ok.d dVar = this.f48091d;
                kotlin.jvm.internal.r.e(dVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
                this.f48091d = null;
                this.f48088a = -1;
                return dVar;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f48088a == -1) {
                a();
            }
            if (this.f48088a == 1) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(CharSequence input, int i10, int i11, jk.p<? super CharSequence, ? super Integer, xj.o<Integer, Integer>> getNextMatch) {
        kotlin.jvm.internal.r.g(input, "input");
        kotlin.jvm.internal.r.g(getNextMatch, "getNextMatch");
        this.f48084a = input;
        this.f48085b = i10;
        this.f48086c = i11;
        this.f48087d = getNextMatch;
    }

    @Override // qk.d
    public Iterator<ok.d> iterator() {
        return new a();
    }
}

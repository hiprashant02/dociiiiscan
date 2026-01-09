package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
/* compiled from: ViewGroup.kt */
/* loaded from: classes.dex */
public final class v2 {

    /* compiled from: ViewGroup.kt */
    /* loaded from: classes.dex */
    public static final class a implements qk.d<View> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f4962a;

        a(ViewGroup viewGroup) {
            this.f4962a = viewGroup;
        }

        @Override // qk.d
        public Iterator<View> iterator() {
            return v2.c(this.f4962a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewGroup.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.core.view.ViewGroupKt$descendants$1", f = "ViewGroup.kt", l = {119, 121}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    public static final class b extends kotlin.coroutines.jvm.internal.k implements jk.p<qk.f<? super View>, bk.e<? super xj.e0>, Object> {

        /* renamed from: g  reason: collision with root package name */
        Object f4963g;

        /* renamed from: h  reason: collision with root package name */
        Object f4964h;

        /* renamed from: i  reason: collision with root package name */
        int f4965i;

        /* renamed from: j  reason: collision with root package name */
        int f4966j;

        /* renamed from: k  reason: collision with root package name */
        int f4967k;

        /* renamed from: l  reason: collision with root package name */
        private /* synthetic */ Object f4968l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ ViewGroup f4969m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ViewGroup viewGroup, bk.e<? super b> eVar) {
            super(2, eVar);
            this.f4969m = viewGroup;
        }

        @Override // jk.p
        /* renamed from: a */
        public final Object invoke(qk.f<? super View> fVar, bk.e<? super xj.e0> eVar) {
            return ((b) create(fVar, eVar)).invokeSuspend(xj.e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<xj.e0> create(Object obj, bk.e<?> eVar) {
            b bVar = new b(this.f4969m, eVar);
            bVar.f4968l = obj;
            return bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0075  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0098  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00a1  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x008f -> B:22:0x0091). Please submit an issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0098 -> B:24:0x009c). Please submit an issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = ck.a.f()
                int r1 = r11.f4967k
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L3d
                if (r1 == r3) goto L28
                if (r1 != r2) goto L20
                int r1 = r11.f4966j
                int r4 = r11.f4965i
                java.lang.Object r5 = r11.f4963g
                android.view.ViewGroup r5 = (android.view.ViewGroup) r5
                java.lang.Object r6 = r11.f4968l
                qk.f r6 = (qk.f) r6
                xj.q.b(r12)
                r12 = r11
                goto L91
            L20:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L28:
                int r1 = r11.f4966j
                int r4 = r11.f4965i
                java.lang.Object r5 = r11.f4964h
                android.view.View r5 = (android.view.View) r5
                java.lang.Object r6 = r11.f4963g
                android.view.ViewGroup r6 = (android.view.ViewGroup) r6
                java.lang.Object r7 = r11.f4968l
                qk.f r7 = (qk.f) r7
                xj.q.b(r12)
                r12 = r11
                goto L71
            L3d:
                xj.q.b(r12)
                java.lang.Object r12 = r11.f4968l
                qk.f r12 = (qk.f) r12
                android.view.ViewGroup r1 = r11.f4969m
                int r4 = r1.getChildCount()
                r5 = 0
                r6 = r11
            L4c:
                if (r5 >= r4) goto La1
                android.view.View r7 = r1.getChildAt(r5)
                java.lang.String r8 = "getChildAt(index)"
                kotlin.jvm.internal.r.f(r7, r8)
                r6.f4968l = r12
                r6.f4963g = r1
                r6.f4964h = r7
                r6.f4965i = r5
                r6.f4966j = r4
                r6.f4967k = r3
                java.lang.Object r8 = r12.a(r7, r6)
                if (r8 != r0) goto L6a
                return r0
            L6a:
                r9 = r7
                r7 = r12
                r12 = r6
                r6 = r1
                r1 = r4
                r4 = r5
                r5 = r9
            L71:
                boolean r8 = r5 instanceof android.view.ViewGroup
                if (r8 == 0) goto L98
                android.view.ViewGroup r5 = (android.view.ViewGroup) r5
                qk.d r5 = androidx.core.view.v2.b(r5)
                r12.f4968l = r7
                r12.f4963g = r6
                r8 = 0
                r12.f4964h = r8
                r12.f4965i = r4
                r12.f4966j = r1
                r12.f4967k = r2
                java.lang.Object r5 = r7.c(r5, r12)
                if (r5 != r0) goto L8f
                return r0
            L8f:
                r5 = r6
                r6 = r7
            L91:
                r9 = r6
                r6 = r12
                r12 = r9
                r10 = r5
                r5 = r1
                r1 = r10
                goto L9c
            L98:
                r5 = r1
                r1 = r6
                r6 = r12
                r12 = r7
            L9c:
                int r4 = r4 + r3
                r9 = r5
                r5 = r4
                r4 = r9
                goto L4c
            La1:
                xj.e0 r12 = xj.e0.f54843a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.v2.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: ViewGroup.kt */
    /* loaded from: classes.dex */
    public static final class c implements Iterator<View>, kk.a {

        /* renamed from: a  reason: collision with root package name */
        private int f4970a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewGroup f4971b;

        c(ViewGroup viewGroup) {
            this.f4971b = viewGroup;
        }

        @Override // java.util.Iterator
        /* renamed from: a */
        public View next() {
            ViewGroup viewGroup = this.f4971b;
            int i10 = this.f4970a;
            this.f4970a = i10 + 1;
            View childAt = viewGroup.getChildAt(i10);
            if (childAt != null) {
                return childAt;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f4970a < this.f4971b.getChildCount()) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            ViewGroup viewGroup = this.f4971b;
            int i10 = this.f4970a - 1;
            this.f4970a = i10;
            viewGroup.removeViewAt(i10);
        }
    }

    public static final qk.d<View> a(ViewGroup viewGroup) {
        kotlin.jvm.internal.r.g(viewGroup, "<this>");
        return new a(viewGroup);
    }

    public static final qk.d<View> b(ViewGroup viewGroup) {
        qk.d<View> b10;
        kotlin.jvm.internal.r.g(viewGroup, "<this>");
        b10 = qk.h.b(new b(viewGroup, null));
        return b10;
    }

    public static final Iterator<View> c(ViewGroup viewGroup) {
        kotlin.jvm.internal.r.g(viewGroup, "<this>");
        return new c(viewGroup);
    }
}

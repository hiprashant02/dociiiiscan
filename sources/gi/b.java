package gi;

import com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import xj.e0;
/* compiled from: DotsIndicatorAttacher.kt */
/* loaded from: classes3.dex */
public abstract class b<Attachable, Adapter> {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DotsIndicatorAttacher.kt */
    /* loaded from: classes3.dex */
    public static final class a extends s implements jk.a<e0> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ BaseDotsIndicator f43798e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(BaseDotsIndicator baseDotsIndicator) {
            super(0);
            this.f43798e = baseDotsIndicator;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(BaseDotsIndicator baseDotsIndicator) {
            r.g(baseDotsIndicator, "$baseDotsIndicator");
            baseDotsIndicator.m();
        }

        @Override // jk.a
        public /* bridge */ /* synthetic */ e0 invoke() {
            invoke2();
            return e0.f54843a;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BaseDotsIndicator baseDotsIndicator = this.f43798e;
            baseDotsIndicator.post(new gi.a(baseDotsIndicator));
        }
    }

    public abstract BaseDotsIndicator.b a(Attachable attachable, Adapter adapter);

    public abstract Adapter b(Attachable attachable);

    public abstract void c(Attachable attachable, Adapter adapter, jk.a<e0> aVar);

    public final void d(BaseDotsIndicator baseDotsIndicator, Attachable attachable) {
        r.g(baseDotsIndicator, "baseDotsIndicator");
        Adapter b10 = b(attachable);
        if (b10 != null) {
            c(attachable, b10, new a(baseDotsIndicator));
            baseDotsIndicator.setPager(a(attachable, b10));
            baseDotsIndicator.m();
            return;
        }
        throw new IllegalStateException("Please set an adapter to the view pager (1 or 2) or the recycler before initializing the dots indicator");
    }
}

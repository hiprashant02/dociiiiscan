package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.TTAdConstant;
/* compiled from: View.kt */
/* loaded from: classes.dex */
public final class w2 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: View.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.core.view.ViewKt$allViews$1", f = "View.kt", l = {TTAdConstant.VIDEO_URL_CODE, TTAdConstant.PACKAGE_NAME_CODE}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    public static final class a extends kotlin.coroutines.jvm.internal.k implements jk.p<qk.f<? super View>, bk.e<? super xj.e0>, Object> {

        /* renamed from: g  reason: collision with root package name */
        int f4980g;

        /* renamed from: h  reason: collision with root package name */
        private /* synthetic */ Object f4981h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ View f4982i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(View view, bk.e<? super a> eVar) {
            super(2, eVar);
            this.f4982i = view;
        }

        @Override // jk.p
        /* renamed from: a */
        public final Object invoke(qk.f<? super View> fVar, bk.e<? super xj.e0> eVar) {
            return ((a) create(fVar, eVar)).invokeSuspend(xj.e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<xj.e0> create(Object obj, bk.e<?> eVar) {
            a aVar = new a(this.f4982i, eVar);
            aVar.f4981h = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object f10;
            qk.f fVar;
            f10 = ck.c.f();
            int i10 = this.f4980g;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        xj.q.b(obj);
                        return xj.e0.f54843a;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fVar = (qk.f) this.f4981h;
                xj.q.b(obj);
            } else {
                xj.q.b(obj);
                fVar = (qk.f) this.f4981h;
                View view = this.f4982i;
                this.f4981h = fVar;
                this.f4980g = 1;
                if (fVar.a(view, this) == f10) {
                    return f10;
                }
            }
            View view2 = this.f4982i;
            if (view2 instanceof ViewGroup) {
                qk.d<View> b10 = v2.b((ViewGroup) view2);
                this.f4981h = null;
                this.f4980g = 2;
                if (fVar.c(b10, this) == f10) {
                    return f10;
                }
            }
            return xj.e0.f54843a;
        }
    }

    public static final qk.d<View> a(View view) {
        qk.d<View> b10;
        kotlin.jvm.internal.r.g(view, "<this>");
        b10 = qk.h.b(new a(view, null));
        return b10;
    }
}

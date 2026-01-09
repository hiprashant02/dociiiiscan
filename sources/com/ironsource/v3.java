package com.ironsource;

import androidx.lifecycle.Lifecycle;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.logger.IronLog;
/* loaded from: classes4.dex */
public final class v3 implements n4 {

    /* loaded from: classes4.dex */
    public static final class a implements androidx.lifecycle.i {

        /* renamed from: a */
        private final ok f28030a;

        /* renamed from: com.ironsource.v3$a$a */
        /* loaded from: classes4.dex */
        public /* synthetic */ class C0422a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f28031a;

            static {
                int[] iArr = new int[Lifecycle.Event.values().length];
                try {
                    iArr[Lifecycle.Event.ON_START.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Lifecycle.Event.ON_STOP.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f28031a = iArr;
            }
        }

        public a(ok listener) {
            kotlin.jvm.internal.r.g(listener, "listener");
            this.f28030a = listener;
        }

        public static final void a(Lifecycle.Event event, a this$0) {
            kotlin.jvm.internal.r.g(event, "$event");
            kotlin.jvm.internal.r.g(this$0, "this$0");
            int i10 = C0422a.f28031a[event.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 4) {
                            this$0.f28030a.b();
                            return;
                        }
                        return;
                    }
                    this$0.f28030a.d();
                    return;
                }
                this$0.f28030a.a();
                return;
            }
            this$0.f28030a.c();
        }

        public boolean equals(Object obj) {
            a aVar;
            ok okVar = this.f28030a;
            ok okVar2 = null;
            if (obj instanceof a) {
                aVar = (a) obj;
            } else {
                aVar = null;
            }
            if (aVar != null) {
                okVar2 = aVar.f28030a;
            }
            return kotlin.jvm.internal.r.b(okVar, okVar2);
        }

        public int hashCode() {
            return this.f28030a.hashCode();
        }

        @Override // androidx.lifecycle.i
        public void onStateChanged(androidx.lifecycle.l source, Lifecycle.Event event) {
            kotlin.jvm.internal.r.g(source, "source");
            kotlin.jvm.internal.r.g(event, "event");
            IronSourceThreadManager.postMediationBackgroundTask$default(IronSourceThreadManager.INSTANCE, new a10(event, this), 0L, 2, null);
        }
    }

    public static final void c(ok observer) {
        kotlin.jvm.internal.r.g(observer, "$observer");
        androidx.lifecycle.y.f5780i.a().getLifecycle().a(new a(observer));
    }

    public static final void d(ok observer) {
        kotlin.jvm.internal.r.g(observer, "$observer");
        androidx.lifecycle.y.f5780i.a().getLifecycle().d(new a(observer));
    }

    @Override // com.ironsource.n4
    public void a(ok observer) {
        kotlin.jvm.internal.r.g(observer, "observer");
        IronLog.INTERNAL.verbose("Adding lifecycle event observer");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new z00(observer), 0L, 2, null);
    }

    @Override // com.ironsource.n4
    public void b(ok observer) {
        kotlin.jvm.internal.r.g(observer, "observer");
        IronLog.INTERNAL.verbose("Removing lifecycle event observer");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new y00(observer), 0L, 2, null);
    }
}

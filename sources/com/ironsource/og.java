package com.ironsource;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.logger.IronLog;
/* loaded from: classes4.dex */
public interface og<T> {

    /* loaded from: classes4.dex */
    public static class a<ListenerType> implements og<ListenerType> {

        /* renamed from: a  reason: collision with root package name */
        private ListenerType f26514a;

        /* renamed from: com.ironsource.og$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C0410a extends ir {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Runnable f26515a;

            C0410a(Runnable runnable) {
                this.f26515a = runnable;
            }

            @Override // com.ironsource.ir
            public void a() {
                this.f26515a.run();
            }
        }

        public final ListenerType a() {
            return this.f26514a;
        }

        public final void b(ListenerType listenertype) {
            this.f26514a = listenertype;
        }

        public static /* synthetic */ void a(a aVar, Runnable runnable, boolean z10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: executeOnUIThreadIfConditionMet");
            }
            if ((i10 & 2) != 0) {
                z10 = true;
            }
            aVar.a(runnable, z10);
        }

        @Override // com.ironsource.og
        public void a(ListenerType listenertype) {
            this.f26514a = listenertype;
        }

        public final void a(Runnable runnable, boolean z10) {
            kotlin.jvm.internal.r.g(runnable, "runnable");
            if (z10) {
                IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new C0410a(runnable), 0L, 2, null);
            }
        }

        public final void a(String instanceId, String message) {
            kotlin.jvm.internal.r.g(instanceId, "instanceId");
            kotlin.jvm.internal.r.g(message, "message");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info(message + " instanceId=" + instanceId);
        }
    }

    void a(T t10);
}

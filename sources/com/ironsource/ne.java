package com.ironsource;

import android.os.Handler;
import com.ironsource.me;
/* loaded from: classes4.dex */
public final class ne {

    /* loaded from: classes4.dex */
    public static final class a implements me.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Handler f26330a;

        a(Handler handler) {
            this.f26330a = handler;
        }

        @Override // com.ironsource.me.a
        public void a(Runnable runnable, long j10) {
            kotlin.jvm.internal.r.g(runnable, "runnable");
            this.f26330a.postDelayed(runnable, j10);
        }
    }

    public static final me.a a(Handler handler) {
        kotlin.jvm.internal.r.g(handler, "<this>");
        return new a(handler);
    }
}

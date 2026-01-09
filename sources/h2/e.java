package h2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import kotlin.jvm.internal.r;
/* compiled from: BroadcastReceiverConstraintTracker.kt */
/* loaded from: classes.dex */
public abstract class e<T> extends h<T> {

    /* renamed from: f  reason: collision with root package name */
    private final BroadcastReceiver f44111f;

    /* compiled from: BroadcastReceiverConstraintTracker.kt */
    /* loaded from: classes.dex */
    public static final class a extends BroadcastReceiver {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e<T> f44112a;

        a(e<T> eVar) {
            this.f44112a = eVar;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            r.g(context, "context");
            r.g(intent, "intent");
            this.f44112a.k(intent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, k2.b taskExecutor) {
        super(context, taskExecutor);
        r.g(context, "context");
        r.g(taskExecutor, "taskExecutor");
        this.f44111f = new a(this);
    }

    @Override // h2.h
    public void h() {
        String str;
        androidx.work.n e10 = androidx.work.n.e();
        str = f.f44113a;
        e10.a(str, getClass().getSimpleName() + ": registering receiver");
        d().registerReceiver(this.f44111f, j());
    }

    @Override // h2.h
    public void i() {
        String str;
        androidx.work.n e10 = androidx.work.n.e();
        str = f.f44113a;
        e10.a(str, getClass().getSimpleName() + ": unregistering receiver");
        d().unregisterReceiver(this.f44111f);
    }

    public abstract IntentFilter j();

    public abstract void k(Intent intent);
}

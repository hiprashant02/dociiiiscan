package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;
/* compiled from: FragmentHostCallback.java */
/* loaded from: classes.dex */
public abstract class o<E> extends l {

    /* renamed from: a  reason: collision with root package name */
    private final Activity f5553a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f5554b;

    /* renamed from: c  reason: collision with root package name */
    private final Handler f5555c;

    /* renamed from: d  reason: collision with root package name */
    private final int f5556d;

    /* renamed from: e  reason: collision with root package name */
    final w f5557e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(j jVar) {
        this(jVar, jVar, new Handler(), 0);
    }

    @Override // androidx.fragment.app.l
    public View c(int i10) {
        return null;
    }

    @Override // androidx.fragment.app.l
    public boolean d() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Activity e() {
        return this.f5553a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Context f() {
        return this.f5554b;
    }

    public Handler g() {
        return this.f5555c;
    }

    public abstract E i();

    public LayoutInflater j() {
        return LayoutInflater.from(this.f5554b);
    }

    public boolean l(String str) {
        return false;
    }

    public void m(Fragment fragment, Intent intent, int i10, Bundle bundle) {
        if (i10 == -1) {
            androidx.core.content.b.startActivity(this.f5554b, intent, bundle);
            return;
        }
        throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
    }

    @Deprecated
    public void n(Fragment fragment, IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) {
        if (i10 == -1) {
            androidx.core.app.b.l(this.f5553a, intentSender, i10, intent, i11, i12, i13, bundle);
            return;
        }
        throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
    }

    o(Activity activity, Context context, Handler handler, int i10) {
        this.f5557e = new x();
        this.f5553a = activity;
        this.f5554b = (Context) androidx.core.util.i.h(context, "context == null");
        this.f5555c = (Handler) androidx.core.util.i.h(handler, "handler == null");
        this.f5556d = i10;
    }

    public void o() {
    }

    @Deprecated
    public void k(Fragment fragment, String[] strArr, int i10) {
    }

    public void h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}

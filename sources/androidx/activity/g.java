package androidx.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.n0;
import kotlin.jvm.internal.r;
/* compiled from: ComponentDialog.kt */
/* loaded from: classes.dex */
public class g extends Dialog implements androidx.lifecycle.l, p {
    private androidx.lifecycle.n _lifecycleRegistry;
    private final OnBackPressedDispatcher onBackPressedDispatcher;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g(Context context) {
        this(context, 0, 2, null);
        r.g(context, "context");
    }

    private final androidx.lifecycle.n getLifecycleRegistry() {
        androidx.lifecycle.n nVar = this._lifecycleRegistry;
        if (nVar == null) {
            androidx.lifecycle.n nVar2 = new androidx.lifecycle.n(this);
            this._lifecycleRegistry = nVar2;
            return nVar2;
        }
        return nVar;
    }

    private final void initViewTreeOwners() {
        Window window = getWindow();
        r.d(window);
        n0.a(window.getDecorView(), this);
        Window window2 = getWindow();
        r.d(window2);
        View decorView = window2.getDecorView();
        r.f(decorView, "window!!.decorView");
        q.a(decorView, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onBackPressedDispatcher$lambda-1  reason: not valid java name */
    public static final void m0onBackPressedDispatcher$lambda1(g this$0) {
        r.g(this$0, "this$0");
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        r.g(view, "view");
        initViewTreeOwners();
        super.addContentView(view, layoutParams);
    }

    @Override // androidx.lifecycle.l
    public final Lifecycle getLifecycle() {
        return getLifecycleRegistry();
    }

    @Override // androidx.activity.p
    public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
        return this.onBackPressedDispatcher;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.onBackPressedDispatcher.f();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            this.onBackPressedDispatcher.g(getOnBackInvokedDispatcher());
        }
        getLifecycleRegistry().i(Lifecycle.Event.ON_CREATE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        getLifecycleRegistry().i(Lifecycle.Event.ON_RESUME);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Dialog
    public void onStop() {
        getLifecycleRegistry().i(Lifecycle.Event.ON_DESTROY);
        this._lifecycleRegistry = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i10) {
        initViewTreeOwners();
        super.setContentView(i10);
    }

    public /* synthetic */ g(Context context, int i10, int i11, kotlin.jvm.internal.j jVar) {
        this(context, (i11 & 2) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, int i10) {
        super(context, i10);
        r.g(context, "context");
        this.onBackPressedDispatcher = new OnBackPressedDispatcher(new Runnable() { // from class: androidx.activity.f
            @Override // java.lang.Runnable
            public final void run() {
                g.m0onBackPressedDispatcher$lambda1(g.this);
            }
        });
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        r.g(view, "view");
        initViewTreeOwners();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        r.g(view, "view");
        initViewTreeOwners();
        super.setContentView(view, layoutParams);
    }

    private static /* synthetic */ void getOnBackPressedDispatcher$annotations() {
    }
}

package com.ironsource.mediationsdk.testSuite;

import android.app.Activity;
import android.os.Bundle;
import android.widget.RelativeLayout;
import com.ironsource.hi;
import com.ironsource.nu;
import com.ironsource.su;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class TestSuiteActivity extends Activity implements hi {

    /* renamed from: a */
    private RelativeLayout f26006a;

    /* renamed from: b */
    private su f26007b;

    /* renamed from: c */
    private nu f26008c;

    private final String a() {
        Bundle extras;
        if (getIntent() == null || getIntent().getExtras() == null || (extras = getIntent().getExtras()) == null) {
            return null;
        }
        return extras.getString("controllerUrl");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0017 A[Catch: Exception -> 0x0024, TryCatch #0 {Exception -> 0x0024, blocks: (B:22:0x000b, B:28:0x0017, B:29:0x001d), top: B:33:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x001d A[Catch: Exception -> 0x0024, TRY_LEAVE, TryCatch #0 {Exception -> 0x0024, blocks: (B:22:0x000b, B:28:0x0017, B:29:0x001d), top: B:33:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final org.json.JSONObject b() {
        /*
            r2 = this;
            com.ironsource.bu r0 = new com.ironsource.bu
            r0.<init>()
            java.lang.String r0 = r0.b(r2)
            if (r0 == 0) goto L14
            int r1 = r0.length()     // Catch: java.lang.Exception -> L24
            if (r1 != 0) goto L12
            goto L14
        L12:
            r1 = 0
            goto L15
        L14:
            r1 = 1
        L15:
            if (r1 == 0) goto L1d
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L24
            r0.<init>()     // Catch: java.lang.Exception -> L24
            goto L29
        L1d:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L24
            r1.<init>(r0)     // Catch: java.lang.Exception -> L24
            r0 = r1
            goto L29
        L24:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
        L29:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.testSuite.TestSuiteActivity.b():org.json.JSONObject");
    }

    public final RelativeLayout getContainer() {
        RelativeLayout relativeLayout = this.f26006a;
        if (relativeLayout == null) {
            r.x("mContainer");
            return null;
        }
        return relativeLayout;
    }

    @Override // com.ironsource.hi
    public void onClosed() {
        runOnUiThread(new b(this));
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.f26006a = relativeLayout;
        setContentView(relativeLayout, c());
        su suVar = new su(this, this, b(), a());
        this.f26007b = suVar;
        nu nuVar = new nu(suVar);
        this.f26008c = nuVar;
        nuVar.d();
        RelativeLayout relativeLayout2 = this.f26006a;
        su suVar2 = null;
        if (relativeLayout2 == null) {
            r.x("mContainer");
            relativeLayout2 = null;
        }
        su suVar3 = this.f26007b;
        if (suVar3 == null) {
            r.x("mWebViewWrapper");
        } else {
            suVar2 = suVar3;
        }
        relativeLayout2.addView(suVar2.d(), c());
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        nu nuVar = this.f26008c;
        su suVar = null;
        if (nuVar == null) {
            r.x("mNativeBridge");
            nuVar = null;
        }
        nuVar.a();
        RelativeLayout relativeLayout = this.f26006a;
        if (relativeLayout == null) {
            r.x("mContainer");
            relativeLayout = null;
        }
        relativeLayout.removeAllViews();
        su suVar2 = this.f26007b;
        if (suVar2 == null) {
            r.x("mWebViewWrapper");
        } else {
            suVar = suVar2;
        }
        suVar.a();
        super.onDestroy();
    }

    @Override // com.ironsource.hi
    public void onUIReady() {
        runOnUiThread(new a(this));
    }

    public static final void a(TestSuiteActivity this$0) {
        r.g(this$0, "this$0");
        this$0.finish();
    }

    public static final void b(TestSuiteActivity this$0) {
        r.g(this$0, "this$0");
        su suVar = this$0.f26007b;
        su suVar2 = null;
        if (suVar == null) {
            r.x("mWebViewWrapper");
            suVar = null;
        }
        if (suVar.c().getParent() == null) {
            RelativeLayout relativeLayout = this$0.f26006a;
            if (relativeLayout == null) {
                r.x("mContainer");
                relativeLayout = null;
            }
            su suVar3 = this$0.f26007b;
            if (suVar3 == null) {
                r.x("mWebViewWrapper");
                suVar3 = null;
            }
            relativeLayout.removeView(suVar3.d());
            RelativeLayout relativeLayout2 = this$0.f26006a;
            if (relativeLayout2 == null) {
                r.x("mContainer");
                relativeLayout2 = null;
            }
            su suVar4 = this$0.f26007b;
            if (suVar4 == null) {
                r.x("mWebViewWrapper");
                suVar4 = null;
            }
            relativeLayout2.addView(suVar4.c(), this$0.c());
            su suVar5 = this$0.f26007b;
            if (suVar5 == null) {
                r.x("mWebViewWrapper");
            } else {
                suVar2 = suVar5;
            }
            suVar2.b();
        }
    }

    private final RelativeLayout.LayoutParams c() {
        return new RelativeLayout.LayoutParams(-1, -1);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
    }
}

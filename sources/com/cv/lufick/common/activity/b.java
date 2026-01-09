package com.cv.lufick.common.activity;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import bp.b;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.p2;
import com.cv.lufick.common.helper.u4;
import com.cv.lufick.common.helper.w4;
import com.inmobi.commons.core.configs.TelemetryConfig;
import g5.h3;
import r6.b;
/* compiled from: BaseActivity.java */
/* loaded from: classes2.dex */
public class b extends com.lufick.globalappsmodule.theme.a implements b.InterfaceC0120b {
    public r6.b gBannerHomeBackPress;
    r6.b globalGBannerLoader;
    private Context originalContext;
    h3 permissionHelper;

    public static void hideAdLayout(View view, Activity activity) {
        if (view != null) {
            try {
                view.setVisibility(8);
            } catch (Exception e10) {
                o6.a.h(e10);
                return;
            }
        }
        View findViewById = activity.findViewById(R.id.ad_bar_divider);
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        View findViewById2 = activity.findViewById(R.id.status_bar_divider);
        if (findViewById2 != null) {
            findViewById2.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initGBannerHomeBackpress$0() {
        try {
            if (e0.N(this)) {
                return;
            }
            boolean a10 = r6.a.a("HOME_BACKPRESS_AD_ENABLED_V3", false);
            int b10 = r6.a.b("HOME_BACKPRESS_AD_MIN_DOC_COUNT", 3);
            int i10 = r4.n.i();
            if (a10 && i10 >= b10) {
                r6.b bVar = new r6.b(this, null);
                this.gBannerHomeBackPress = bVar;
                bVar.z(null, r6.b.f51799r);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.d, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        u4 u4Var;
        this.originalContext = context;
        if (com.cv.lufick.common.helper.c.d() != null) {
            u4Var = com.cv.lufick.common.helper.c.d().f();
        } else {
            u4Var = new u4(this);
        }
        super.attachBaseContext(p2.g(context, u4Var));
    }

    public Context getOriginalContext() {
        Context context = this.originalContext;
        if (context == null) {
            return this;
        }
        return context;
    }

    public h3 getPermissionHelper() {
        return this.permissionHelper;
    }

    public void initGBannerHomeBackpress() {
        new Handler().postDelayed(new Runnable() { // from class: com.cv.lufick.common.activity.a
            @Override // java.lang.Runnable
            public final void run() {
                b.this.lambda$initGBannerHomeBackpress$0();
            }
        }, TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL);
    }

    public View initGlobal(String str) {
        return initGlobal(str, null);
    }

    @Override // com.lufick.globalappsmodule.theme.a, androidx.appcompat.app.d, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i10 = configuration.orientation;
        if (i10 == 2) {
            Log.e("Current Orientation :", "Landscape");
        } else if (i10 == 1) {
            Log.e("Current Orientation :", "PORTRAIT");
        }
        r6.b bVar = this.globalGBannerLoader;
        if (bVar != null && !TextUtils.isEmpty(bVar.f51809f)) {
            r6.b bVar2 = this.globalGBannerLoader;
            String str = bVar2.f51809f;
            bVar2.g();
            initGlobal(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.permissionHelper = new h3(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        r6.b bVar = this.globalGBannerLoader;
        if (bVar != null) {
            bVar.g();
        }
        r6.b bVar2 = this.gBannerHomeBackPress;
        if (bVar2 != null) {
            bVar2.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.j, android.app.Activity
    public void onPause() {
        super.onPause();
        r6.b bVar = this.globalGBannerLoader;
        if (bVar != null) {
            bVar.t();
        }
        r6.b bVar2 = this.gBannerHomeBackPress;
        if (bVar2 != null) {
            bVar2.t();
        }
    }

    @Override // bp.b.InterfaceC0120b
    public void onRationaleDenied(int i10) {
        try {
            this.permissionHelper.h(i10);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    @Override // androidx.fragment.app.j, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        bp.b.d(i10, strArr, iArr, this.permissionHelper);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, android.app.Activity
    public void onResume() {
        super.onResume();
        r6.b bVar = this.globalGBannerLoader;
        if (bVar != null) {
            bVar.u();
        }
        r6.b bVar2 = this.gBannerHomeBackPress;
        if (bVar2 != null) {
            bVar2.u();
        }
    }

    public void setDefaultAdaptiveSizeToBanner(String str) {
        try {
            View findViewById = findViewById(R.id.banner_view_wrapper);
            if (findViewById == null) {
                return;
            }
            new r6.b(this, findViewById).w(str);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public View initGlobal(String str, b.InterfaceC0690b interfaceC0690b) {
        View findViewById = findViewById(R.id.banner_view_wrapper);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.adView);
        if (findViewById != null && linearLayout != null) {
            if (w4.V0()) {
                hideAdLayout(findViewById, this);
                if (interfaceC0690b != null) {
                    interfaceC0690b.a(false);
                }
            } else {
                r6.b bVar = new r6.b(this, findViewById);
                this.globalGBannerLoader = bVar;
                bVar.f51810g = interfaceC0690b;
                bVar.z(linearLayout, str);
            }
        }
        return findViewById;
    }

    @Override // bp.b.InterfaceC0120b
    public void onRationaleAccepted(int i10) {
    }
}

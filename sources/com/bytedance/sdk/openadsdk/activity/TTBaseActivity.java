package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Build;
import com.bytedance.sdk.component.utils.AC;
import java.lang.reflect.Field;
/* loaded from: classes.dex */
public class TTBaseActivity extends Activity {
    protected boolean ISU = false;

    @Override // android.app.Activity
    public void finish() {
        try {
            super.finish();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onPause() {
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                super.onPause();
                return;
            } catch (IllegalArgumentException e10) {
                AC.Ry("TTBaseActivity", "super.onPause(); run fail", e10);
                try {
                    Field declaredField = Activity.class.getDeclaredField("mCalled");
                    declaredField.setAccessible(true);
                    declaredField.set(this, Boolean.TRUE);
                    return;
                } catch (Exception e11) {
                    AC.Ry("TTBaseActivity", "onPause() set mCalled fail", e11);
                    return;
                }
            }
        }
        super.onPause();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onResume() {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                super.onResume();
                return;
            } catch (IllegalArgumentException e10) {
                AC.Ry("TTBaseActivity", "super.onResume() run fail", e10);
                try {
                    Field declaredField = Activity.class.getDeclaredField("mCalled");
                    declaredField.setAccessible(true);
                    declaredField.set(this, Boolean.TRUE);
                    return;
                } catch (Exception e11) {
                    AC.Ry("TTBaseActivity", "onResume set mCalled fail", e11);
                    return;
                }
            }
        }
        super.onResume();
    }

    public void tU(boolean z10) {
        this.ISU = z10;
    }
}

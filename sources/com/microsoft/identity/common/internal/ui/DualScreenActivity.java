package com.microsoft.identity.common.internal.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.j;
import com.microsoft.device.display.DisplayMask;
import com.microsoft.identity.common.R;
import java.util.List;
/* loaded from: classes4.dex */
public class DualScreenActivity extends j {
    private void adjustLayoutForDualScreenActivity() {
        boolean z10;
        int rotation = getRotation(this);
        boolean isAppSpanned = isAppSpanned(this);
        if (rotation != 0 && rotation != 2) {
            z10 = false;
        } else {
            z10 = true;
        }
        c cVar = new c();
        int i10 = R.id.dual_screen_content;
        int i11 = R.id.dual_screen_layout;
        cVar.i(i10, 1, i11, 1, 0);
        cVar.i(i10, 2, i11, 2, 0);
        cVar.i(i10, 3, i11, 3, 0);
        cVar.i(i10, 4, i11, 4, 0);
        int i12 = R.id.dual_screen_empty_view;
        cVar.i(i12, 1, i11, 1, 0);
        cVar.i(i12, 2, i11, 2, 0);
        cVar.i(i12, 3, i11, 3, 0);
        cVar.i(i12, 4, i11, 4, 0);
        getWindow().setSoftInputMode(16);
        if (isAppSpanned) {
            if (z10) {
                int width = getHinge(this, rotation).width() / 2;
                int i13 = R.id.vertical_guideline;
                cVar.i(i10, 1, i13, 2, width);
                cVar.i(i12, 2, i13, 1, 0);
            } else {
                int height = getHinge(this, rotation).height() / 2;
                int i14 = R.id.horizontal_guideline;
                cVar.i(i10, 4, i14, 3, height);
                cVar.i(i12, 3, i14, 4, 0);
                getWindow().setSoftInputMode(48);
            }
        } else {
            cVar.e(i12);
        }
        ((ConstraintLayout) findViewById(i11)).setConstraintSet(cVar);
    }

    private Rect getHinge(Context context, int i10) {
        List boundingRectsForRotation = DisplayMask.fromResourcesRect(context).getBoundingRectsForRotation(i10);
        if (boundingRectsForRotation.size() == 0) {
            return new Rect(0, 0, 0, 0);
        }
        return (Rect) boundingRectsForRotation.get(0);
    }

    private Rect getWindowRect(Activity activity) {
        Rect rect = new Rect();
        activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        return rect;
    }

    private void initializeContentView() {
        super.setContentView(R.layout.dual_screen_layout);
        adjustLayoutForDualScreenActivity();
    }

    private boolean isDualScreenDevice(Context context) {
        if (context.getPackageManager().hasSystemFeature("com.microsoft.device.display.displaymask")) {
            return true;
        }
        return false;
    }

    public int getRotation(Activity activity) {
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        if (windowManager != null) {
            return windowManager.getDefaultDisplay().getRotation();
        }
        return 0;
    }

    public boolean isAppSpanned(Activity activity) {
        if (!isDualScreenDevice(activity)) {
            return false;
        }
        Rect hinge = getHinge(activity, getRotation(activity));
        Rect windowRect = getWindowRect(activity);
        if (windowRect.width() <= 0 || windowRect.height() <= 0) {
            return false;
        }
        return hinge.intersect(windowRect);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        adjustLayoutForDualScreenActivity();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i10) {
        initializeContentView();
        LayoutInflater.from(this).inflate(i10, (RelativeLayout) findViewById(R.id.dual_screen_content));
    }

    public void setFragment(Fragment fragment) {
        initializeContentView();
        getSupportFragmentManager().q().x(4099).s(R.id.dual_screen_content, fragment).i();
    }
}

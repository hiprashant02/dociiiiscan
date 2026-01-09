package com.cv.docscanner.activity;

import android.content.Intent;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.proApp.InAppActivity;
import com.cv.lufick.common.helper.w4;
import dg.f;
/* loaded from: classes.dex */
public class CustomThemeActivity extends f {

    /* renamed from: h  reason: collision with root package name */
    MaterialDialog f11124h = null;

    @Override // dg.f
    public boolean S() {
        return l5.c.b();
    }

    @Override // dg.f
    public boolean T() {
        return l5.c.d();
    }

    @Override // dg.f
    public void f0(fg.b bVar) {
        Intent intent = new Intent(this, ThemePreviewActivity.class);
        intent.putExtra("themeKey", bVar.f42604b);
        intent.putExtra("for_date_time_preview", false);
        startActivity(intent);
    }

    @Override // dg.f
    public void g0() {
        startActivity(new Intent(this, InAppActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // dg.f, androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        fg.b bVar = this.f41452c;
        if (bVar != null) {
            w4.k1("Theme", bVar.f42603a, bVar.f42605c);
        }
    }
}

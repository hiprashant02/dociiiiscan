package com.cv.docscanner.qrcode;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.core.view.s0;
import androidx.fragment.app.e;
import com.cv.docscanner.R;
import com.cv.docscanner.qrcode.a;
import com.cv.docscanner.qrcode.b;
import com.google.zxing.i;
import java.util.ArrayList;
import java.util.Iterator;
import p5.c;
/* loaded from: classes2.dex */
public class FullScannerActivity extends com.cv.lufick.common.activity.b implements b.InterfaceC0276b, a.d {

    /* renamed from: a  reason: collision with root package name */
    private b f12280a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f12281b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f12282c;

    /* renamed from: d  reason: collision with root package name */
    private ArrayList<Integer> f12283d;

    /* renamed from: e  reason: collision with root package name */
    private int f12284e = -1;

    public void M(String str) {
        e eVar = (e) getSupportFragmentManager().k0(str);
        if (eVar != null) {
            eVar.dismiss();
        }
    }

    public void N() {
        M("format_selector");
    }

    public void O() {
        M("scan_results");
    }

    public void P() {
        ArrayList arrayList = new ArrayList();
        ArrayList<Integer> arrayList2 = this.f12283d;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            this.f12283d = new ArrayList<>();
            for (int i10 = 0; i10 < b.f12290l.size(); i10++) {
                this.f12283d.add(Integer.valueOf(i10));
            }
        }
        Iterator<Integer> it2 = this.f12283d.iterator();
        while (it2.hasNext()) {
            arrayList.add(b.f12290l.get(it2.next().intValue()));
        }
        b bVar = this.f12280a;
        if (bVar != null) {
            bVar.setFormats(arrayList);
        }
    }

    @Override // com.cv.docscanner.qrcode.b.InterfaceC0276b
    public void n(i iVar) {
        c.u(this, iVar.f());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f12280a = new b(this);
        if (bundle != null) {
            this.f12281b = bundle.getBoolean("FLASH_STATE", false);
            this.f12282c = bundle.getBoolean("AUTO_FOCUS_STATE", true);
            this.f12283d = bundle.getIntegerArrayList("SELECTED_FORMATS");
            this.f12284e = bundle.getInt("CAMERA_ID", -1);
        } else {
            this.f12281b = false;
            this.f12282c = true;
            this.f12283d = null;
            this.f12284e = -1;
        }
        P();
        setContentView(this.f12280a);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuItem add;
        super.onCreateOptionsMenu(menu);
        if (this.f12281b) {
            add = menu.add(0, R.id.menu_flash, 0, R.string.flash_on);
        } else {
            add = menu.add(0, R.id.menu_flash, 0, R.string.flash_off);
        }
        s0.g(add, 0);
        s0.g(menu.add(0, R.id.menu_formats, 0, R.string.formats), 0);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        switch (menuItem.getItemId()) {
            case R.id.menu_flash /* 2131363331 */:
                boolean z10 = !this.f12281b;
                this.f12281b = z10;
                if (z10) {
                    menuItem.setTitle(R.string.flash_on);
                } else {
                    menuItem.setTitle(R.string.flash_off);
                }
                this.f12280a.setFlash(this.f12281b);
                return true;
            case R.id.menu_formats /* 2131363332 */:
                a.s(this, this.f12283d).show(getSupportFragmentManager(), "format_selector");
                return true;
            default:
                return super.onOptionsItemSelected(menuItem);
        }
    }

    @Override // com.cv.lufick.common.activity.b, androidx.fragment.app.j, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f12280a.d();
        O();
        N();
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, android.app.Activity
    public void onResume() {
        super.onResume();
        try {
            this.f12280a.setResultHandler(this);
            this.f12280a.c(this.f12284e);
            this.f12280a.setFlash(this.f12281b);
            this.f12280a.setAutoFocus(this.f12282c);
        } catch (Exception unused) {
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        try {
            super.onSaveInstanceState(bundle);
            bundle.putBoolean("FLASH_STATE", this.f12281b);
            bundle.putBoolean("AUTO_FOCUS_STATE", this.f12282c);
            bundle.putIntegerArrayList("SELECTED_FORMATS", this.f12283d);
            bundle.putInt("CAMERA_ID", this.f12284e);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    @Override // com.cv.docscanner.qrcode.a.d
    public void x(ArrayList<Integer> arrayList) {
        this.f12283d = arrayList;
        P();
    }
}

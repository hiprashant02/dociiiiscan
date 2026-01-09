package com.cv.docscanner.activity;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.YoutubeVideoKeyEnum;
import com.cv.docscanner.scanner.NativeScanner;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.t0;
import com.cv.lufick.editor.signature.enums.ModelEnum;
import com.cv.lufick.imagepicker.NewGalleryActivity;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import g5.bb;
import g5.s9;
import g5.y9;
import h6.p;
import java.io.File;
import java.util.ArrayList;
import m2.e;
import r4.h6;
import r4.i6;
import r4.j6;
import r4.k6;
import r4.l6;
/* loaded from: classes.dex */
public class SignatureImportActivity extends com.cv.lufick.common.activity.b implements p.b {

    /* renamed from: a */
    Activity f11376a;

    /* renamed from: b */
    RelativeLayout f11377b;

    /* renamed from: c */
    RelativeLayout f11378c;

    /* renamed from: d */
    IconicsImageView f11379d;

    /* renamed from: e */
    IconicsImageView f11380e;

    /* renamed from: f */
    ShimmerFrameLayout f11381f;

    /* renamed from: g */
    RelativeLayout f11382g;

    /* renamed from: h */
    File f11383h;

    /* renamed from: i */
    public s9 f11384i;

    /* renamed from: j */
    private Mode f11385j = Mode.OPEN;

    /* loaded from: classes.dex */
    public enum Mode {
        OPEN,
        PDF_EDIT
    }

    private void R() {
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(this.f11384i.f43431h.getWindowToken(), 0);
    }

    private void S() {
        this.f11376a = this;
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.signature_import_root_layout);
        this.f11382g = relativeLayout;
        this.f11384i = new s9(this.f11376a, relativeLayout.getRootView(), !this.f11385j.equals(Mode.OPEN), new j6(this));
        this.f11377b = (RelativeLayout) findViewById(R.id.next_layout);
        this.f11378c = (RelativeLayout) findViewById(R.id.close_layout);
        IconicsImageView iconicsImageView = (IconicsImageView) findViewById(R.id.save_icon);
        this.f11380e = iconicsImageView;
        iconicsImageView.setIcon(new dh.c(this.f11376a, CommunityMaterial.Icon.cmd_check).k(com.lufick.globalappsmodule.theme.b.f30222f));
        IconicsImageView iconicsImageView2 = (IconicsImageView) findViewById(R.id.close_icon);
        this.f11379d = iconicsImageView2;
        iconicsImageView2.setIcon(new dh.c(this.f11376a, CommunityMaterial.Icon.cmd_close).k(com.lufick.globalappsmodule.theme.b.f30222f));
        this.f11381f = (ShimmerFrameLayout) findViewById(R.id.help_icon_container);
    }

    public /* synthetic */ void T(File file) {
        if (this.f11385j.equals(Mode.OPEN)) {
            Toast.makeText(this, (int) R.string.signature_saved_successfully, 0).show();
            to.c.d().p(new t0());
            y9.l(this, 0, false);
            finish();
        } else if (this.f11385j.equals(Mode.PDF_EDIT)) {
            Intent intent = new Intent();
            intent.putExtra("SIGNATURE_PATH", file.getPath());
            setResult(-1, intent);
            finish();
        }
    }

    public /* synthetic */ File U(Bitmap bitmap) {
        try {
            if (bitmap != null) {
                File K = s9.K(this.f11376a, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.c.g(bitmap), true);
                NativeScanner.applySignEffect(K.getPath(), K.getPath());
                return Z(this.f11376a, K.getPath());
            }
            throw new DSException(q3.e(R.string.unable_to_process_request), false);
        } catch (Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public /* synthetic */ Object V(MaterialDialog materialDialog, e eVar) {
        materialDialog.dismiss();
        if (!eVar.m() && eVar.j() != null && ((File) eVar.j()).exists()) {
            if (this.f11385j.equals(Mode.OPEN)) {
                Toast.makeText(this.f11376a, (int) R.string.signature_saved_successfully, 0).show();
                to.c.d().p(new t0());
                y9.l(this.f11376a, 0, false);
                finish();
                return null;
            } else if (this.f11385j.equals(Mode.PDF_EDIT)) {
                Intent intent = new Intent();
                intent.putExtra("SIGNATURE_PATH", ((File) eVar.j()).getPath());
                setResult(-1, intent);
                finish();
                return null;
            } else {
                return null;
            }
        } else if (eVar.i() != null) {
            Toast.makeText(this.f11376a, o6.a.h(eVar.i()), 0).show();
            return null;
        } else {
            return null;
        }
    }

    public /* synthetic */ void W(View view) {
        finish();
    }

    public /* synthetic */ void X(View view) {
        this.f11384i.O();
    }

    private void Y(File file, boolean z10) {
        p pVar = new p();
        Bundle bundle = new Bundle();
        bundle.putString("PATH", file.getPath());
        bundle.putBoolean("IS_IMPORT_FROM_GALLERY", z10);
        pVar.setArguments(bundle);
        pVar.show(getSupportFragmentManager().q(), "ExternalIntentPdfToImage");
    }

    public static File Z(Activity activity, String str) {
        Bitmap i02 = SignaturePreviewActivity.i0(str);
        Paint paint = new Paint();
        paint.setColorFilter(new PorterDuffColorFilter(q3.b(R.color.penRoyalBlue), PorterDuff.Mode.SRC_IN));
        new Canvas(i02).drawBitmap(i02, 0.0f, 0.0f, paint);
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
        return s9.K(activity, i02, true);
    }

    private void a0() {
        this.f11378c.setOnClickListener(new h6(this));
        this.f11377b.setOnClickListener(new i6(this));
        this.f11384i.M(this.f11382g);
        bb.g(this.f11376a, YoutubeVideoKeyEnum.SIGNATURE_SCREEN.getKey(), null, this.f11381f, null);
    }

    @Override // androidx.fragment.app.j, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        File file;
        boolean z10;
        super.onActivityResult(i10, i11, intent);
        if (i10 == 4 && i11 == -1) {
            if (intent == null) {
                Toast.makeText(this.f11376a, q3.e(R.string.unable_to_process_request), 0).show();
                return;
            }
            ArrayList<Uri> a10 = NewGalleryActivity.f14978y.a(intent);
            if (a10 != null && a10.size() > 0) {
                z10 = true;
                file = e0.q(a10.get(a10.size() - 1));
                if (file != null) {
                    this.f11383h = file;
                }
            } else {
                if (intent.getExtras() != null && intent.getExtras().getString("SIGNATURE_SELECTION") != null) {
                    file = new File(intent.getExtras().getString("SIGNATURE_SELECTION"));
                } else {
                    file = null;
                }
                z10 = false;
            }
            if (file != null && file.exists()) {
                Y(file, z10);
            } else {
                Toast.makeText(this.f11376a, q3.e(R.string.file_not_found), 0).show();
            }
        } else if (intent != null && i10 == 101 && i11 == -1 && intent.getBooleanExtra("SIGNATURE_PROCESS_COMPLETE", false)) {
            if (this.f11385j.equals(Mode.OPEN)) {
                y9.l(this.f11376a, 0, false);
                finish();
            } else if (this.f11385j.equals(Mode.PDF_EDIT)) {
                String stringExtra = intent.getStringExtra("SIGNATURE_SELECTION");
                Intent intent2 = new Intent();
                intent2.putExtra("SIGNATURE_PATH", stringExtra);
                setResult(-1, intent2);
                finish();
            }
        }
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.appcompat.app.d, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        try {
            R();
            this.f11384i.T(configuration);
            super.onConfigurationChanged(configuration);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_signature_import);
        try {
            this.f11385j = Mode.valueOf(getIntent().getStringExtra("OPEN_MODE"));
        } catch (Exception unused) {
        }
        S();
        this.f11384i.T(getResources().getConfiguration());
        if (bundle != null) {
            this.f11384i.f43442s = (d8.a) bundle.getParcelable("currentMode");
            this.f11384i.f43442s.f41395b = (ModelEnum) bundle.getSerializable("EnumValue");
            this.f11384i.f43444u = bundle.getInt("selectedModePosition");
            s9 s9Var = this.f11384i;
            d8.a aVar = s9Var.f43442s;
            if (aVar.f41395b != ModelEnum.CAPTURE) {
                s9Var.S(aVar);
            }
            if (bundle.getString("fileToCrop") != null) {
                this.f11383h = new File(bundle.getString("fileToCrop"));
            }
        }
        a0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        d8.a aVar = this.f11384i.f43442s;
        if (aVar != null) {
            bundle.putParcelable("currentMode", aVar);
            bundle.putSerializable("EnumValue", this.f11384i.f43442s.f41395b);
            bundle.putInt("selectedModePosition", this.f11384i.f43444u);
        }
        File file = this.f11383h;
        if (file != null) {
            bundle.putString("fileToCrop", file.getPath());
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // h6.p.b
    public void p(Bitmap bitmap, String str) {
        r2.j("Signature image size:" + e0.a(bitmap), 3);
        e.d(new k6(this, bitmap)).g(new l6(this, w4.B1(this.f11376a)), e.f48664k);
    }
}

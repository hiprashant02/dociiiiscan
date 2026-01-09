package com.cv.docscanner.newocr;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.DecodeFormat;
import com.cv.docscanner.R;
import com.cv.docscanner.model.OcrTextFullDocumentView;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.db.LocalDatabase;
import com.cv.lufick.common.enums.OCREngine;
import com.cv.lufick.common.helper.d4;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.u4;
import com.cv.lufick.common.helper.w2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.z3;
import com.cv.lufick.common.misc.g0;
import com.cv.lufick.common.model.p;
import com.cv.lufick.common.model.w;
import com.hardsoftstudio.widget.AnchorSheetBehavior;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import com.theartofdev.edmodo.cropper.CropImageView;
import j5.s;
import java.util.ArrayList;
import java.util.Iterator;
import org.greenrobot.eventbus.ThreadMode;
import sg.l;
/* loaded from: classes2.dex */
public class OcrActivity extends com.cv.lufick.common.activity.b {

    /* renamed from: a */
    public OCRImageView f12238a;

    /* renamed from: b */
    FrameLayout f12239b;

    /* renamed from: c */
    private u4 f12240c;

    /* renamed from: d */
    TextView f12241d;

    /* renamed from: e */
    Toolbar f12242e;

    /* renamed from: f */
    private View f12243f;

    /* renamed from: g */
    CropImageView f12244g;

    /* renamed from: h */
    LinearLayout f12245h;

    /* renamed from: i */
    AnchorSheetBehavior f12246i;

    /* renamed from: j */
    w7.e f12247j;

    /* renamed from: k */
    ArrayList<p> f12248k = new ArrayList<>();

    /* renamed from: l */
    RecyclerView f12249l;

    /* renamed from: m */
    ug.a f12250m;

    /* renamed from: n */
    IconicsImageView f12251n;

    /* renamed from: o */
    s f12252o;

    /* renamed from: p */
    p f12253p;

    /* loaded from: classes2.dex */
    public class c extends q3.c<Bitmap> {
        c() {
            OcrActivity.this = r1;
        }

        @Override // q3.h
        /* renamed from: b */
        public void a(Bitmap bitmap, r3.f<? super Bitmap> fVar) {
            OcrActivity.this.f12238a.setImageBitmap(bitmap);
        }

        @Override // q3.h
        public void f(Drawable drawable) {
            OcrActivity.this.f12238a.setImageDrawable(drawable);
        }
    }

    /* loaded from: classes2.dex */
    public class d implements View.OnClickListener {
        d() {
            OcrActivity.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            OcrActivity.this.finish();
        }
    }

    /* loaded from: classes2.dex */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ p f12259a;

        e(p pVar) {
            OcrActivity.this = r1;
            this.f12259a = pVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Bitmap croppedImage = OcrActivity.this.f12244g.getCroppedImage();
            if (croppedImage != null) {
                OcrActivity.this.f12238a.setImageBitmap(croppedImage);
                OcrActivity.this.f12243f.setVisibility(8);
                OcrActivity.this.T(croppedImage, this.f12259a);
                return;
            }
            Toast.makeText(OcrActivity.this, q3.e(R.string.unable_to_process_request), 1).show();
            o6.a.h(new Exception("Unable to cropFlag image for OCR"));
        }
    }

    /* loaded from: classes2.dex */
    public class f extends q3.c<Bitmap> {

        /* renamed from: d */
        final /* synthetic */ k3 f12261d;

        /* renamed from: e */
        final /* synthetic */ String f12262e;

        f(k3 k3Var, String str) {
            OcrActivity.this = r1;
            this.f12261d = k3Var;
            this.f12262e = str;
        }

        @Override // q3.h
        /* renamed from: b */
        public void a(Bitmap bitmap, r3.f<? super Bitmap> fVar) {
            this.f12261d.e();
            OcrActivity.this.f12238a.setImageBitmap(bitmap);
            if (this.f12262e.equals("FULL_SCAN")) {
                OcrActivity ocrActivity = OcrActivity.this;
                ocrActivity.T(bitmap, ocrActivity.f12253p);
            } else if (this.f12262e.equals("SELECTED_SCAN")) {
                OcrActivity ocrActivity2 = OcrActivity.this;
                ocrActivity2.c0(bitmap, ocrActivity2.f12253p);
            }
        }

        @Override // q3.h
        public void f(Drawable drawable) {
            OcrActivity.this.f12238a.setImageDrawable(drawable);
        }
    }

    private String U() {
        return this.f12253p.L(null);
    }

    public static /* synthetic */ w V(Bitmap bitmap) {
        try {
            return z3.e(bitmap, s.f46962c, OCREngine.ALL);
        } catch (Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public /* synthetic */ Object W(k3 k3Var, Bitmap bitmap, p pVar, m2.e eVar) {
        k3Var.e();
        if (!eVar.m()) {
            w wVar = (w) eVar.j();
            if (TextUtils.isEmpty(wVar.f14015f)) {
                Toast.makeText(this, q3.e(R.string.Sorry_no_text_recognize), 1).show();
                return null;
            }
            f0(bitmap, wVar.f14010a, wVar.f14015f);
            w2.k(pVar, wVar, true);
            return null;
        } else if (w4.s(eVar.i().getMessage(), "Data path must contain subfolder tessdata")) {
            f0(bitmap, new ArrayList<>(), "");
            Toast.makeText(this, "No downloaded language found, Please select language first.", 1).show();
            return null;
        } else {
            Toast.makeText(this, o6.a.h(eVar.i()), 1).show();
            return null;
        }
    }

    public /* synthetic */ boolean X(Menu menu, MenuItem menuItem) {
        if (this.f12248k.size() > 1) {
            menu.findItem(R.id.copy_multiple).setVisible(true);
            menu.findItem(R.id.export_multiple).setVisible(true);
        } else {
            menu.findItem(R.id.copy_multiple).setVisible(false);
            menu.findItem(R.id.export_multiple).setVisible(false);
        }
        this.f12252o.D(menuItem.getItemId(), U(), String.valueOf(this.f12241d.getText()), this.f12248k, this.f12253p);
        return false;
    }

    public /* synthetic */ void Y(p pVar) {
        try {
            if (this.f12240c.j("OCR_LAST_CHOICE", "").equals("FULL_SCAN")) {
                a0(pVar, "FULL_SCAN");
            } else if (this.f12240c.j("OCR_LAST_CHOICE", "").equals("SELECTED_SCAN")) {
                a0(pVar, "SELECTED_SCAN");
            }
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }

    public /* synthetic */ boolean Z(View view, sg.c cVar, l lVar, int i10) {
        ArrayList<Rect> arrayList = this.f12238a.f12233a;
        if (arrayList != null) {
            arrayList.clear();
        }
        if (!(lVar instanceof OcrTextFullDocumentView)) {
            return false;
        }
        this.f12253p = ((OcrTextFullDocumentView) lVar).fileDataModels;
        this.f12242e.setSubtitle(U());
        com.bumptech.glide.b.u(com.cv.lufick.common.helper.c.d()).c().N0(this.f12253p.Q()).m0(w4.B0(this.f12253p.Q())).k(Bitmap.CompressFormat.JPEG).l(85).h().q(DecodeFormat.PREFER_ARGB_8888).c0(this.f12239b.getWidth(), this.f12239b.getHeight()).F0(new c());
        this.f12241d.setText("");
        String T0 = LocalDatabase.I0().T0(this.f12253p.B(), "image_ocr_text");
        if (!TextUtils.isEmpty(T0)) {
            this.f12241d.setText(T0);
            this.f12245h.setVisibility(0);
            this.f12246i.v(6);
        } else {
            a0(this.f12253p, "FULL_SCAN");
        }
        return false;
    }

    private void b0(p pVar) {
        String T0 = LocalDatabase.I0().T0(pVar.B(), "image_ocr_text");
        if (!TextUtils.isEmpty(T0)) {
            this.f12241d.setText(T0);
            this.f12245h.setVisibility(0);
            this.f12246i.v(6);
            Toast.makeText(com.cv.lufick.common.helper.c.d(), q3.e(R.string.old_ocr_found), 0).show();
            return;
        }
        ArrayList<Rect> arrayList = this.f12238a.f12233a;
        if (arrayList != null) {
            arrayList.clear();
        }
        d0(pVar);
    }

    private void d0(p pVar) {
        if (this.f12240c.d("OCR_CHOICE", true)) {
            this.f12252o.M(pVar);
        } else {
            this.f12239b.post(new j5.f(this, pVar));
        }
    }

    private void e0() {
        LinearLayoutManager linearLayoutManager;
        if (e0.P()) {
            linearLayoutManager = new LinearLayoutManager(com.cv.lufick.common.helper.c.d(), 1, false);
        } else {
            linearLayoutManager = new LinearLayoutManager(com.cv.lufick.common.helper.c.d(), 0, false);
        }
        this.f12249l.setLayoutManager(linearLayoutManager);
        this.f12250m = new ug.a();
        Iterator<p> it2 = this.f12248k.iterator();
        while (it2.hasNext()) {
            p next = it2.next();
            OcrTextFullDocumentView ocrTextFullDocumentView = new OcrTextFullDocumentView(next);
            if (next.B() == this.f12253p.B()) {
                ocrTextFullDocumentView.withSetSelected(true);
            }
            this.f12250m.D0(ocrTextFullDocumentView);
        }
        this.f12249l.setAdapter(this.f12250m);
        this.f12250m.m0(false);
        this.f12250m.z0(true);
        this.f12250m.y0(true);
        this.f12250m.p0(false);
        this.f12250m.q0(new j5.e(this));
    }

    private void f0(Bitmap bitmap, ArrayList<Rect> arrayList, String str) {
        this.f12245h.setVisibility(0);
        this.f12246i.v(6);
        this.f12238a.setFinalBitmapWidth(bitmap.getWidth());
        this.f12238a.setFinalBitmapHeight(bitmap.getHeight());
        this.f12238a.setDrawRect(arrayList);
        this.f12238a.invalidate();
        this.f12241d.setText(str);
    }

    public static void g0(Activity activity, ArrayList<p> arrayList) {
        if (arrayList.size() > 0) {
            h0(activity, arrayList, arrayList.get(0));
        }
    }

    public static void h0(Activity activity, ArrayList<p> arrayList, p pVar) {
        if (activity != null && pVar != null) {
            Intent intent = new Intent(com.cv.lufick.common.helper.c.d(), OcrActivity.class);
            intent.putExtra("OCR_CURRENT_FILE", pVar.B());
            intent.putParcelableArrayListExtra("OCR_FULL_IMAGE_DOCUMENT_PATH", new ArrayList<>(arrayList));
            activity.startActivity(intent);
        }
    }

    private void i0() {
        Toolbar toolbar = this.f12242e;
        if (toolbar != null) {
            toolbar.setTitle(this.f12240c.j("CURRENT_OCR_LANGUAGE", "English"));
        }
    }

    public /* synthetic */ void lambda$onCreate$1(View view) {
        finish();
    }

    public void T(Bitmap bitmap, p pVar) {
        this.f12241d.setText("");
        ArrayList<Rect> arrayList = this.f12238a.f12233a;
        if (arrayList != null) {
            arrayList.clear();
        }
        m2.e.d(new j5.c(bitmap)).g(new j5.d(this, new k3(this).j(), bitmap, pVar), m2.e.f48664k);
    }

    public void a0(p pVar, String str) {
        com.bumptech.glide.b.v(this).c().N0(pVar.Q()).m0(w4.B0(pVar.Q())).k(Bitmap.CompressFormat.JPEG).l(85).h().q(DecodeFormat.PREFER_ARGB_8888).c0(this.f12239b.getWidth(), this.f12239b.getHeight()).F0(new f(new k3(this).j(), str));
    }

    void c0(Bitmap bitmap, p pVar) {
        this.f12243f.setVisibility(0);
        this.f12245h.setVisibility(8);
        this.f12244g.setImageBitmap(bitmap);
        ((LinearLayout) this.f12243f.findViewById(R.id.retake_button)).setVisibility(8);
        ((LinearLayout) this.f12243f.findViewById(R.id.rotate_button)).setVisibility(8);
        ((ImageView) this.f12243f.findViewById(R.id.back_icon)).setImageDrawable(k2.i(CommunityMaterial.Icon.cmd_arrow_left));
        ((LinearLayout) this.f12243f.findViewById(R.id.cancel_button)).setOnClickListener(new d());
        ((ImageView) this.f12243f.findViewById(R.id.recognize_icon)).setImageDrawable(k2.i(CommunityMaterial.Icon3.cmd_magnify));
        ((LinearLayout) this.f12243f.findViewById(R.id.recognize_button)).setOnClickListener(new e(pVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        d4.b(this);
        setContentView(R.layout.activity_ocr);
        this.f12252o = new s(this);
        this.f12240c = com.cv.lufick.common.helper.c.d().f();
        this.f12238a = (OCRImageView) findViewById(R.id.image);
        this.f12243f = findViewById(R.id.crop_ocr);
        this.f12239b = (FrameLayout) findViewById(R.id.sourceFrame);
        this.f12244g = (CropImageView) this.f12243f.findViewById(R.id.crop_ImageView);
        this.f12249l = (RecyclerView) findViewById(R.id.recycleview);
        IconicsImageView iconicsImageView = (IconicsImageView) findViewById(R.id.back_icon);
        this.f12251n = iconicsImageView;
        iconicsImageView.setIcon(new dh.c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon.cmd_arrow_left).L(24).D(4).k(com.lufick.globalappsmodule.theme.b.f30222f));
        if (getIntent().getExtras() == null) {
            finish();
            return;
        }
        if (getIntent() != null) {
            this.f12248k = getIntent().getParcelableArrayListExtra("OCR_FULL_IMAGE_DOCUMENT_PATH");
        }
        p O1 = CVDatabaseHandler.c2().O1(getIntent().getLongExtra("OCR_CURRENT_FILE", 0L), false);
        this.f12253p = O1;
        if (O1 == null) {
            finish();
            return;
        }
        com.bumptech.glide.b.u(com.cv.lufick.common.helper.c.d()).s(this.f12253p.Q()).m0(w4.B0(this.f12253p.Q())).p().I0(this.f12238a);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.bottom_sheet);
        this.f12245h = linearLayout;
        TextView textView = (TextView) linearLayout.findViewById(R.id.ocr_scan_text);
        this.f12241d = textView;
        textView.setTextSize(16.0f);
        this.f12242e = (Toolbar) this.f12245h.findViewById(R.id.header_toolbar);
        AnchorSheetBehavior o10 = AnchorSheetBehavior.o(this.f12245h);
        this.f12246i = o10;
        o10.v(4);
        this.f12246i.s(false);
        this.f12246i.r(new a());
        this.f12242e.setTitle("");
        i0();
        this.f12242e.setSubtitle(U());
        Menu menu = this.f12242e.getMenu();
        ih.b.a(getMenuInflater(), this, R.menu.ocr_header_menu, menu);
        this.f12242e.setOnMenuItemClickListener(new j5.a(this, menu));
        this.f12247j = new w7.e(this);
        w4.j1("OCR Activity");
        this.f12251n.setOnClickListener(new j5.b(this));
        this.f12249l.setVisibility(0);
        e0();
        this.f12241d.addTextChangedListener(new b(menu));
        b0(this.f12253p);
    }

    @to.l(threadMode = ThreadMode.MAIN)
    public void onLanguageChange(g0 g0Var) {
        i0();
        this.f12252o.F(this.f12253p);
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStart() {
        super.onStart();
        to.c.d().r(this);
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStop() {
        super.onStop();
        to.c.d().w(this);
    }

    /* loaded from: classes2.dex */
    class b implements TextWatcher {

        /* renamed from: a */
        final /* synthetic */ Menu f12255a;

        b(Menu menu) {
            OcrActivity.this = r1;
            this.f12255a = menu;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            String T0 = LocalDatabase.I0().T0(OcrActivity.this.f12253p.B(), "image_ocr_text");
            if (T0 != null) {
                if (OcrActivity.this.f12241d.getText().length() > T0.length()) {
                    this.f12255a.findItem(R.id.save).setVisible(true);
                } else {
                    this.f12255a.findItem(R.id.save).setVisible(false);
                }
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* loaded from: classes2.dex */
    class a extends AnchorSheetBehavior.c {
        a() {
            OcrActivity.this = r1;
        }

        @Override // com.hardsoftstudio.widget.AnchorSheetBehavior.c
        public void a(View view, float f10) {
        }

        @Override // com.hardsoftstudio.widget.AnchorSheetBehavior.c
        public void b(View view, int i10) {
        }
    }
}

package com.cv.docscanner.activity;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.SignatureEditOptionEnum;
import com.cv.docscanner.model.ColorSelectorModel;
import com.cv.docscanner.model.SignatureDialogModel;
import com.cv.docscanner.model.SignatureEditImageModal;
import com.cv.docscanner.model.SignaturePreviewIconModel;
import com.cv.docscanner.model.SuccessInfoModel;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.k;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.o4;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.v2;
import com.cv.lufick.common.helper.w3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x0;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.common.misc.i;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.ColorSubMenuOptionEnum;
import com.google.android.material.card.MaterialCardView;
import com.ironsource.b9;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import com.xw.repo.BubbleSeekBar;
import g5.ca;
import g5.h3;
import g5.j8;
import g5.y9;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import m2.e;
import o2.b;
import r4.a7;
import r4.b7;
import r4.c7;
import r4.d7;
import r4.m6;
import r4.n6;
import r4.o6;
import r4.p6;
import r4.q6;
import r4.r6;
import r4.s6;
import r4.t6;
import r4.u6;
import r4.v6;
import r4.w6;
import r4.x6;
import r4.y6;
import r4.z6;
import s4.q;
import xg.h;
import z7.f;
/* loaded from: classes.dex */
public class SignaturePreviewActivity extends com.cv.lufick.common.activity.b implements b.h {
    File A;

    /* renamed from: a */
    Activity f11386a;

    /* renamed from: b */
    RecyclerView f11387b;

    /* renamed from: c */
    Toolbar f11388c;

    /* renamed from: d */
    RelativeLayout f11389d;

    /* renamed from: e */
    public MaterialCardView f11390e;

    /* renamed from: f */
    public MaterialCardView f11391f;

    /* renamed from: g */
    public TextView f11392g;

    /* renamed from: h */
    ViewPager f11393h;

    /* renamed from: i */
    MaterialDialog f11394i;

    /* renamed from: j */
    public ArrayList<SignatureEditImageModal> f11395j;

    /* renamed from: k */
    MaterialDialog f11396k;

    /* renamed from: l */
    MaterialCardView f11397l;

    /* renamed from: m */
    MaterialCardView f11398m;

    /* renamed from: n */
    q f11399n;

    /* renamed from: o */
    ug.a<SignaturePreviewIconModel> f11400o;

    /* renamed from: p */
    SignaturePreviewIconModel f11401p;

    /* renamed from: q */
    boolean f11402q;

    /* renamed from: r */
    int f11403r;

    /* renamed from: t */
    ca f11405t;

    /* renamed from: u */
    IconicsImageView f11406u;

    /* renamed from: v */
    IconicsImageView f11407v;

    /* renamed from: x */
    ArrayList<String> f11409x;

    /* renamed from: y */
    LinearLayout f11410y;

    /* renamed from: z */
    BubbleSeekBar f11411z;

    /* renamed from: s */
    boolean f11404s = false;

    /* renamed from: w */
    private String f11408w = "#ff0a1982";

    /* loaded from: classes.dex */
    public class c implements h<SignaturePreviewIconModel> {
        c() {
            SignaturePreviewActivity.this = r1;
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x0019, code lost:
            if (r2 != 4) goto L13;
         */
        @Override // xg.h
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean k(android.view.View r2, sg.c<com.cv.docscanner.model.SignaturePreviewIconModel> r3, com.cv.docscanner.model.SignaturePreviewIconModel r4, int r5) {
            /*
                r1 = this;
                com.cv.docscanner.activity.SignaturePreviewActivity r2 = com.cv.docscanner.activity.SignaturePreviewActivity.this
                r2.f11401p = r4
                int[] r2 = com.cv.docscanner.activity.SignaturePreviewActivity.d.f11415a
                com.cv.docscanner.SignatureEditOptionEnum r3 = r4.signatureEditOptionEnum
                int r3 = r3.ordinal()
                r2 = r2[r3]
                r3 = 1
                r5 = 0
                if (r2 == r3) goto L54
                r0 = 2
                if (r2 == r0) goto L4e
                r0 = 3
                if (r2 == r0) goto L1c
                r0 = 4
                if (r2 == r0) goto L36
                goto L7a
            L1c:
                r4.withSetSelected(r5)
                com.cv.docscanner.activity.SignaturePreviewActivity r2 = com.cv.docscanner.activity.SignaturePreviewActivity.this
                g5.ca r0 = new g5.ca
                r0.<init>(r2)
                r2.f11405t = r0
                com.cv.docscanner.activity.SignaturePreviewActivity r2 = com.cv.docscanner.activity.SignaturePreviewActivity.this
                g5.ca r2 = r2.f11405t
                r2.u()
                com.cv.docscanner.activity.SignaturePreviewActivity r2 = com.cv.docscanner.activity.SignaturePreviewActivity.this
                ug.a<com.cv.docscanner.model.SignaturePreviewIconModel> r2 = r2.f11400o
                r2.notifyDataSetChanged()
            L36:
                boolean r2 = r4.isSelected()
                if (r2 == 0) goto L44
                com.cv.docscanner.activity.SignaturePreviewActivity r2 = com.cv.docscanner.activity.SignaturePreviewActivity.this
                android.widget.LinearLayout r2 = r2.f11410y
                r2.setVisibility(r5)
                goto L7a
            L44:
                com.cv.docscanner.activity.SignaturePreviewActivity r2 = com.cv.docscanner.activity.SignaturePreviewActivity.this
                android.widget.LinearLayout r2 = r2.f11410y
                r4 = 8
                r2.setVisibility(r4)
                goto L7a
            L4e:
                com.cv.docscanner.activity.SignaturePreviewActivity r2 = com.cv.docscanner.activity.SignaturePreviewActivity.this
                r2.Y0(r4)
                goto L7a
            L54:
                com.cv.docscanner.activity.SignaturePreviewActivity r2 = com.cv.docscanner.activity.SignaturePreviewActivity.this
                com.cv.docscanner.model.SignatureEditImageModal r2 = r2.k0()
                int r2 = r2.getRotationDegree()
                int r2 = r2 + 90
                int r2 = vf.c.a(r2)
                r0 = 360(0x168, float:5.04E-43)
                if (r2 != r0) goto L69
                r2 = r5
            L69:
                com.cv.docscanner.activity.SignaturePreviewActivity r0 = com.cv.docscanner.activity.SignaturePreviewActivity.this
                com.cv.docscanner.model.SignatureEditImageModal r0 = r0.k0()
                r0.setRotationDegree(r2)
                com.cv.docscanner.activity.SignaturePreviewActivity r2 = com.cv.docscanner.activity.SignaturePreviewActivity.this
                r2.f0()
                r4.withSetSelected(r5)
            L7a:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cv.docscanner.activity.SignaturePreviewActivity.c.k(android.view.View, sg.c, com.cv.docscanner.model.SignaturePreviewIconModel, int):boolean");
        }
    }

    /* loaded from: classes.dex */
    public static /* synthetic */ class d {

        /* renamed from: a */
        static final /* synthetic */ int[] f11415a;

        /* renamed from: b */
        static final /* synthetic */ int[] f11416b;

        static {
            int[] iArr = new int[ColorSubMenuOptionEnum.values().length];
            f11416b = iArr;
            try {
                iArr[ColorSubMenuOptionEnum.DARK_BLACK_SIGNATURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11416b[ColorSubMenuOptionEnum.DARK_BLUE_SIGNATURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11416b[ColorSubMenuOptionEnum.ROYAL_BLUE_SIGNATURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11416b[ColorSubMenuOptionEnum.LIGHT_BLUE_SIGNATURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11416b[ColorSubMenuOptionEnum.LIGHT_SKY_BLUE_SIGNATURE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11416b[ColorSubMenuOptionEnum.LIGHT_BLACK_SIGNATURE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11416b[ColorSubMenuOptionEnum.LIGHT_GRAY_SIGNATURE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11416b[ColorSubMenuOptionEnum.ADD_NEW_COLOR_SIGNATURE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr2 = new int[SignatureEditOptionEnum.values().length];
            f11415a = iArr2;
            try {
                iArr2[SignatureEditOptionEnum.ROTATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f11415a[SignatureEditOptionEnum.COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f11415a[SignatureEditOptionEnum.RESIZE.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f11415a[SignatureEditOptionEnum.DARKEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f11415a[SignatureEditOptionEnum.SAVE_PNG.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f11415a[SignatureEditOptionEnum.SAVE_JPEG.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f11415a[SignatureEditOptionEnum.SHARE_JPG.ordinal()] = 7;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f11415a[SignatureEditOptionEnum.SHARE_PNG.ordinal()] = 8;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    public /* synthetic */ void A0(View view) {
        ViewPager viewPager = this.f11393h;
        viewPager.M(viewPager.getCurrentItem() - 1, true);
    }

    public /* synthetic */ void B0(View view) {
        ViewPager viewPager = this.f11393h;
        viewPager.M(viewPager.getCurrentItem() + 1, true);
    }

    public /* synthetic */ void C0(View view) {
        this.f11402q = true;
        K0(true);
    }

    public /* synthetic */ void D0(View view) {
        this.f11402q = false;
        K0(false);
    }

    public /* synthetic */ void E0(View view) {
        finish();
    }

    public /* synthetic */ boolean F0(View view, sg.c cVar, ColorSelectorModel colorSelectorModel, int i10) {
        I0(colorSelectorModel.colorSubMenuOptionEnum);
        k0().colorSubMenuOptionEnum = colorSelectorModel.colorSubMenuOptionEnum;
        return true;
    }

    public /* synthetic */ void G0(SignaturePreviewIconModel signaturePreviewIconModel, MaterialDialog materialDialog, DialogAction dialogAction) {
        materialDialog.dismiss();
        signaturePreviewIconModel.withSetSelected(false);
        k0().setColor(this.f11408w);
        f0();
        this.f11400o.notifyDataSetChanged();
    }

    public /* synthetic */ void H0(SignaturePreviewIconModel signaturePreviewIconModel, MaterialDialog materialDialog, DialogAction dialogAction) {
        materialDialog.dismiss();
        signaturePreviewIconModel.withSetSelected(false);
        this.f11400o.notifyDataSetChanged();
    }

    private void I0(ColorSubMenuOptionEnum colorSubMenuOptionEnum) {
        switch (d.f11416b[colorSubMenuOptionEnum.ordinal()]) {
            case 1:
                this.f11408w = "#000000";
                return;
            case 2:
                this.f11408w = "#101956";
                return;
            case 3:
                this.f11408w = "#ff0a1982";
                return;
            case 4:
                this.f11408w = "#4169e1";
                return;
            case 5:
                this.f11408w = "#03a9f5";
                return;
            case 6:
                this.f11408w = "#4A4A4C";
                return;
            case 7:
                this.f11408w = "#7a7a7a";
                return;
            case 8:
                J0();
                return;
            default:
                return;
        }
    }

    private void J0() {
        try {
            String color = k0().getColor();
            if (color == null) {
                color = "#ff0a1982";
            }
            v2.b(Color.parseColor(color), getSupportFragmentManager(), new o6(this));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void L0(File file) {
        try {
            SuccessInfoModel successInfoModel = new SuccessInfoModel(q3.e(R.string.saved_successfully));
            successInfoModel.setFileName(q3.e(R.string.signature));
            successInfoModel.setFilesCount(1);
            successInfoModel.snapCurrentTime();
            successInfoModel.setFilesLocationUrl(x3.C().getPath());
            successInfoModel.setTotalSize(file.length());
            successInfoModel.setThumbFile(file.getPath());
            o4.l(this.f11386a, successInfoModel);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0038, code lost:
        if (r2 != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x004b, code lost:
        if (r2 == null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x004d, code lost:
        r2.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0050, code lost:
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.io.File M0(android.content.Context r1, android.graphics.Bitmap r2, java.lang.String r3, boolean r4) {
        /*
            java.io.File r1 = com.cv.lufick.common.helper.x3.E(r1)
            if (r4 == 0) goto L17
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r3)
            java.lang.String r3 = ".jpg"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
        L17:
            java.io.File r0 = new java.io.File
            r0.<init>(r1, r3)
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47
            if (r4 == 0) goto L2b
            android.graphics.Bitmap$CompressFormat r3 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Throwable -> L3b
            r4 = 85
            r2.compress(r3, r4, r1)     // Catch: java.lang.Throwable -> L3b
            goto L32
        L2b:
            android.graphics.Bitmap$CompressFormat r3 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: java.lang.Throwable -> L3b
            r4 = 100
            r2.compress(r3, r4, r1)     // Catch: java.lang.Throwable -> L3b
        L32:
            com.cv.lufick.common.helper.w4.q(r1)     // Catch: java.lang.Throwable -> L3b
            r1.close()     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47
            if (r2 == 0) goto L50
            goto L4d
        L3b:
            r3 = move-exception
            r1.close()     // Catch: java.lang.Throwable -> L40
            goto L44
        L40:
            r1 = move-exception
            r3.addSuppressed(r1)     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47
        L44:
            throw r3     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47
        L45:
            r1 = move-exception
            goto L51
        L47:
            r1 = move-exception
            o6.a.h(r1)     // Catch: java.lang.Throwable -> L45
            if (r2 == 0) goto L50
        L4d:
            r2.recycle()
        L50:
            return r0
        L51:
            if (r2 == 0) goto L56
            r2.recycle()
        L56:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.docscanner.activity.SignaturePreviewActivity.M0(android.content.Context, android.graphics.Bitmap, java.lang.String, boolean):java.io.File");
    }

    public void N0() {
        e.d(new r6(this)).g(new s6(this, new k3(this.f11386a).j()), e.f48664k);
    }

    public void O0() {
        e.d(new t6(this)).g(new u6(this, new k3(this.f11386a).j()), e.f48664k);
    }

    private void P0(Bitmap bitmap) {
        File M0 = M0(this.f11386a, bitmap, n0(), false);
        for (int i10 = 0; i10 < this.f11409x.size(); i10++) {
            try {
                if (M0.getPath().equals(this.f11409x.get(i10))) {
                    this.f11409x.remove(i10);
                    this.f11409x.add(M0.getPath());
                    return;
                }
            } catch (Exception e10) {
                o6.a.h(e10);
                return;
            }
        }
        this.f11409x.add(M0.getPath());
    }

    private Bitmap Q0() {
        Bitmap bitmap;
        Exception e10;
        Bitmap p02;
        try {
            p02 = p0();
            bitmap = Bitmap.createScaledBitmap(p02, p02.getWidth(), p02.getHeight(), true);
        } catch (Exception e11) {
            bitmap = null;
            e10 = e11;
        }
        try {
            Canvas canvas = new Canvas(bitmap);
            canvas.drawColor(-1);
            canvas.drawBitmap(p02, (bitmap.getWidth() - p02.getWidth()) / 2, (bitmap.getHeight() - p02.getHeight()) / 2, (Paint) null);
            e0.T(p02);
        } catch (Exception e12) {
            e10 = e12;
            o6.a.h(e10);
            return bitmap;
        }
        return bitmap;
    }

    private void R0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SignaturePreviewIconModel(SignatureEditOptionEnum.ROTATE));
        arrayList.add(new SignaturePreviewIconModel(SignatureEditOptionEnum.COLOR));
        arrayList.add(new SignaturePreviewIconModel(SignatureEditOptionEnum.RESIZE));
        arrayList.add(new SignaturePreviewIconModel(SignatureEditOptionEnum.DARKEN));
        ug.a<SignaturePreviewIconModel> aVar = new ug.a<>();
        this.f11400o = aVar;
        this.f11387b.setAdapter(aVar);
        this.f11387b.setLayoutManager(new GridLayoutManager(this, arrayList.size()));
        this.f11400o.C0(arrayList);
        this.f11400o.y0(true);
        this.f11400o.z0(true);
        this.f11400o.q0(new c());
    }

    private void S0(Bundle bundle) {
        this.f11399n.a(this.f11395j);
        this.f11393h.setAdapter(this.f11399n);
        this.f11393h.setCurrentItem(this.f11403r);
        this.f11407v.setIcon(new dh.c(this.f11386a, CommunityMaterial.Icon.cmd_chevron_right).k(com.lufick.globalappsmodule.theme.b.f30222f));
        this.f11406u.setIcon(new dh.c(this.f11386a, CommunityMaterial.Icon.cmd_chevron_left).k(com.lufick.globalappsmodule.theme.b.f30222f));
        if (bundle != null) {
            k0().setColor(bundle.getString(b9.h.S));
            k0().setRotationDegree(bundle.getInt("rotation"));
            k0().setHeight(bundle.getInt("height"));
            k0().setWidth(bundle.getInt("width"));
        }
    }

    private void T0() {
        this.f11390e.setOnClickListener(new m6(this));
        this.f11391f.setOnClickListener(new v6(this));
        this.f11393h.c(new a());
        this.f11397l.setOnClickListener(new w6(this));
        this.f11398m.setOnClickListener(new x6(this));
        this.f11411z.setOnProgressChangedListener(new b());
    }

    public void U0(int i10) {
        TextView textView = this.f11392g;
        textView.setText(q3.e(R.string.page) + TokenAuthenticationScheme.SCHEME_DELIMITER + i10 + TokenAuthenticationScheme.SCHEME_DELIMITER + q3.e(R.string.of) + TokenAuthenticationScheme.SCHEME_DELIMITER + this.f11395j.size());
        if (i10 == this.f11395j.size()) {
            this.f11391f.setVisibility(4);
        } else {
            this.f11391f.setVisibility(0);
        }
        if (i10 <= 1) {
            this.f11390e.setVisibility(4);
        } else {
            this.f11390e.setVisibility(0);
        }
    }

    private void V0() {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(m0());
            SuccessInfoModel successInfoModel = new SuccessInfoModel(q3.e(R.string.shared_successfully));
            successInfoModel.setFileName(q3.e(R.string.signature));
            o4.o(this, arrayList, "sign", successInfoModel);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void W0() {
        try {
            Bitmap Q0 = Q0();
            ArrayList arrayList = new ArrayList();
            arrayList.add(M0(this, Q0, System.currentTimeMillis() + "_", true));
            SuccessInfoModel successInfoModel = new SuccessInfoModel(q3.e(R.string.shared_successfully));
            successInfoModel.setFileName(q3.e(R.string.signature));
            o4.o(this, arrayList, null, successInfoModel);
            e0.T(Q0);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void X0() {
        if (this.f11395j.size() == 1) {
            this.f11389d.setVisibility(8);
        } else {
            this.f11389d.setVisibility(0);
        }
    }

    private void g0() {
        try {
            if (!h0(x3.E(this))) {
                Toast.makeText(this.f11386a, (int) R.string.failed_to_delete, 0).show();
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private boolean h0(File file) {
        if (file != null && file.isDirectory()) {
            for (String str : file.list()) {
                if (!h0(new File(file, str))) {
                    return false;
                }
            }
            return file.delete();
        } else if (file == null || !file.isFile()) {
            return false;
        } else {
            return file.delete();
        }
    }

    public static Bitmap i0(String str) {
        return k.d(str, i.b());
    }

    private ArrayList<ColorSelectorModel> j0() {
        ArrayList<ColorSelectorModel> arrayList = new ArrayList<>();
        arrayList.add(new ColorSelectorModel(ColorSubMenuOptionEnum.DARK_BLACK_SIGNATURE));
        arrayList.add(new ColorSelectorModel(ColorSubMenuOptionEnum.DARK_BLUE_SIGNATURE));
        arrayList.add(new ColorSelectorModel(ColorSubMenuOptionEnum.ROYAL_BLUE_SIGNATURE));
        arrayList.add(new ColorSelectorModel(ColorSubMenuOptionEnum.LIGHT_BLUE_SIGNATURE));
        arrayList.add(new ColorSelectorModel(ColorSubMenuOptionEnum.LIGHT_SKY_BLUE_SIGNATURE));
        arrayList.add(new ColorSelectorModel(ColorSubMenuOptionEnum.LIGHT_BLACK_SIGNATURE));
        arrayList.add(new ColorSelectorModel(ColorSubMenuOptionEnum.LIGHT_GRAY_SIGNATURE));
        arrayList.add(new ColorSelectorModel(ColorSubMenuOptionEnum.ADD_NEW_COLOR_SIGNATURE));
        return arrayList;
    }

    private int l0() {
        return this.f11393h.getCurrentItem();
    }

    private File m0() {
        String o02 = o0();
        File file = new File(x3.E(this), n0());
        if (file.exists()) {
            return file;
        }
        return new File(o02);
    }

    private String n0() {
        return new File(k0().getPath()).getName();
    }

    private String o0() {
        return new File(k0().getPath()).getPath();
    }

    private ArrayList<SignatureEditImageModal> q0() {
        ArrayList<SignatureEditImageModal> arrayList = new ArrayList<>();
        try {
            if (this.f11404s) {
                arrayList.add(new SignatureEditImageModal(y9.e(this.f11386a).get(this.f11403r).getPath()));
            } else {
                Iterator<File> it2 = y9.e(this.f11386a).iterator();
                while (it2.hasNext()) {
                    arrayList.add(new SignatureEditImageModal(it2.next().getPath()));
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        return arrayList;
    }

    private void r0(Bundle bundle) {
        float f10;
        this.f11386a = this;
        this.f11388c = (Toolbar) findViewById(R.id.signature_preview_toolbar);
        this.f11387b = (RecyclerView) findViewById(R.id.signature_edit_icon_list);
        this.f11389d = (RelativeLayout) findViewById(R.id.page_no_layout);
        this.f11392g = (TextView) findViewById(R.id.page_num_text);
        this.f11390e = (MaterialCardView) findViewById(R.id.previous_image_btn);
        this.f11391f = (MaterialCardView) findViewById(R.id.next_image_btn);
        this.f11393h = (ViewPager) findViewById(R.id.signature_viewpager);
        this.f11397l = (MaterialCardView) findViewById(R.id.sign_save_btn);
        this.f11398m = (MaterialCardView) findViewById(R.id.sign_share_btn);
        this.f11399n = new q(this.f11386a);
        this.f11395j = q0();
        this.f11406u = (IconicsImageView) findViewById(R.id.previous_btn_icon);
        this.f11407v = (IconicsImageView) findViewById(R.id.next_btn_icon);
        this.f11410y = (LinearLayout) findViewById(R.id.darken_seekBar_layout);
        this.f11411z = (BubbleSeekBar) findViewById(R.id.darken_seekBar);
        if (k0() != null) {
            f10 = k0().getDarkenValue();
        } else {
            f10 = 0.0f;
        }
        this.f11411z.getConfigBuilder().e(5.0f).f(-2.0f).g(f10).c();
        if (bundle != null) {
            if (this.f11409x == null) {
                this.f11409x = bundle.getStringArrayList("signEditedImageList");
                return;
            }
            return;
        }
        g0();
        this.f11409x = new ArrayList<>();
    }

    public /* synthetic */ Bitmap s0() {
        float f10;
        float f11;
        int rotationDegree = k0().getRotationDegree();
        String color = k0().getColor();
        float darkenValue = k0().getDarkenValue();
        int width = k0().getWidth();
        int height = k0().getHeight();
        try {
            Bitmap i02 = i0(o0());
            if (rotationDegree > 0) {
                Matrix matrix = new Matrix();
                matrix.postRotate(rotationDegree);
                i02 = Bitmap.createBitmap(i02, 0, 0, i02.getWidth(), i02.getHeight(), matrix, true);
            }
            if (color != null) {
                Paint paint = new Paint();
                paint.setColorFilter(new PorterDuffColorFilter(Color.parseColor(color), PorterDuff.Mode.SRC_IN));
                new Canvas(i02).drawBitmap(i02, 0.0f, 0.0f, paint);
            }
            if (width > 0 && height > 0) {
                Bitmap f12 = k.f(i02, width, height);
                if (f12 != i02) {
                    e0.T(i02);
                }
                i02 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(i02);
                int width2 = width - f12.getWidth();
                int height2 = height - f12.getHeight();
                if (width2 != 0) {
                    f10 = width2 / 2.0f;
                } else {
                    f10 = 0.0f;
                }
                if (height2 != 0) {
                    f11 = height2 / 2.0f;
                } else {
                    f11 = 0.0f;
                }
                canvas.drawBitmap(f12, f10, f11, (Paint) null);
                e0.T(f12);
            }
            if (darkenValue != 0.0f) {
                return f.h(i02, darkenValue);
            }
            return i02;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    private void setToolbar() {
        this.f11388c.setTitle("");
        this.f11388c.setTitle(R.string.edit_signature);
        setSupportActionBar(this.f11388c);
        getSupportActionBar().s(true);
        this.f11388c.setNavigationOnClickListener(new c7(this));
    }

    public /* synthetic */ Object t0(k3 k3Var, e eVar) {
        k3Var.e();
        if (!eVar.m()) {
            Bitmap bitmap = (Bitmap) eVar.j();
            P0(bitmap);
            this.f11399n.notifyDataSetChanged();
            S0(null);
            e0.T(bitmap);
        } else {
            Toast.makeText(this.f11386a, o6.a.h(eVar.i()), 0).show();
        }
        return null;
    }

    public /* synthetic */ void u0(int i10) {
        MaterialDialog materialDialog = this.f11394i;
        if (materialDialog != null && materialDialog.isShowing()) {
            this.f11394i.dismiss();
        }
        try {
            k0().setColor(String.format("#%06X", Integer.valueOf(i10 & (-1))));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        f0();
        this.f11400o.notifyDataSetChanged();
    }

    public /* synthetic */ boolean v0(View view, sg.c cVar, SignatureDialogModel signatureDialogModel, int i10) {
        int i11 = d.f11415a[signatureDialogModel.signatureEditOptionEnum.ordinal()];
        if (i11 != 5) {
            if (i11 != 6) {
                if (i11 != 7) {
                    if (i11 == 8) {
                        V0();
                    }
                } else {
                    W0();
                }
            } else if (j8.m()) {
                h3.g(this.f11386a).f(new q6(this));
            } else {
                N0();
            }
        } else if (j8.m()) {
            h3.g(this.f11386a).f(new p6(this));
        } else {
            O0();
        }
        this.f11396k.dismiss();
        return true;
    }

    public /* synthetic */ Object w0() {
        try {
            Bitmap Q0 = Q0();
            File M0 = M0(this, Q0, System.currentTimeMillis() + "_", true);
            this.A = M0;
            w3.e(M0, null, null, getApplicationContext());
            e0.T(Q0);
            return null;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public /* synthetic */ Object x0(k3 k3Var, e eVar) {
        k3Var.e();
        if (!eVar.m()) {
            L0(this.A);
            return null;
        }
        Toast.makeText(this.f11386a, o6.a.h(eVar.i()), 0).show();
        return null;
    }

    public /* synthetic */ Object y0() {
        try {
            File m02 = m0();
            w3.e(m02, null, System.currentTimeMillis() + "_", this);
            return null;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public /* synthetic */ Object z0(k3 k3Var, e eVar) {
        k3Var.e();
        if (!eVar.m()) {
            L0(m0());
            return null;
        }
        Toast.makeText(this.f11386a, o6.a.h(eVar.i()), 0).show();
        return null;
    }

    public void K0(boolean z10) {
        try {
            SignatureEditImageModal signatureEditImageModal = q0().get(this.f11393h.getCurrentItem());
            if (signatureEditImageModal == null) {
                return;
            }
            if (w4.s(signatureEditImageModal.getPath(), "pr_sticker") && !l5.c.b()) {
                x0.o(this.f11386a, null);
                return;
            }
            View inflate = getLayoutInflater().inflate(R.layout.inflate_recyclerview, (ViewGroup) null);
            ArrayList arrayList = new ArrayList();
            if (z10) {
                arrayList.add(new SignatureDialogModel(SignatureEditOptionEnum.SAVE_JPEG));
                arrayList.add(new SignatureDialogModel(SignatureEditOptionEnum.SAVE_PNG));
            } else {
                arrayList.add(new SignatureDialogModel(SignatureEditOptionEnum.SHARE_JPG));
                arrayList.add(new SignatureDialogModel(SignatureEditOptionEnum.SHARE_PNG));
            }
            RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.recycler_view);
            recyclerView.setLayoutManager(new LinearLayoutManager(com.cv.lufick.common.helper.c.d(), 1, false));
            ug.a aVar = new ug.a();
            recyclerView.setAdapter(aVar);
            aVar.C0(arrayList);
            aVar.q0(new y6(this));
            this.f11396k = new MaterialDialog.e(this.f11386a).o(inflate, false).f(true).P();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void Y0(SignaturePreviewIconModel signaturePreviewIconModel) {
        View inflate = getLayoutInflater().inflate(R.layout.material_dialog_color, (ViewGroup) null);
        ArrayList<ColorSelectorModel> j02 = j0();
        j02.get(2).withSetSelected(true);
        Iterator<ColorSelectorModel> it2 = j02.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            ColorSelectorModel next = it2.next();
            if (next.colorSubMenuOptionEnum == k0().colorSubMenuOptionEnum) {
                j02.get(2).withSetSelected(false);
                next.withSetSelected(true);
                break;
            }
        }
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.color_list);
        ug.a aVar = new ug.a();
        aVar.z0(true);
        aVar.y0(true);
        aVar.m0(false);
        recyclerView.setLayoutManager(new GridLayoutManager(this.f11386a, 4));
        recyclerView.setAdapter(aVar);
        aVar.C0(j02);
        j02.clear();
        aVar.q0(new z6(this));
        this.f11394i = new MaterialDialog.e(this.f11386a).T(q3.e(R.string.signature_color)).o(inflate, false).f(false).M(q3.e(R.string.select)).K(new a7(this, signaturePreviewIconModel)).F(q3.e(R.string.cancel)).I(new b7(this, signaturePreviewIconModel)).P();
    }

    @Override // o2.b.h
    public void e(o2.b bVar, int i10) {
        MaterialDialog materialDialog = this.f11394i;
        if (materialDialog != null && materialDialog.isShowing()) {
            this.f11394i.dismiss();
        }
        try {
            String format = String.format("#%06X", Integer.valueOf(i10 & (-1)));
            if (k0() != null) {
                k0().setColor(format);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        f0();
        this.f11400o.notifyDataSetChanged();
    }

    public void f0() {
        e.d(new d7(this)).g(new n6(this, new k3(this.f11386a).j()), e.f48664k);
    }

    public SignatureEditImageModal k0() {
        try {
            return this.f11395j.get(l0());
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.appcompat.app.d, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        MaterialDialog materialDialog;
        super.onConfigurationChanged(configuration);
        ca caVar = this.f11405t;
        if (caVar != null && (materialDialog = caVar.f42941c) != null && materialDialog.isShowing()) {
            this.f11405t.f42941c.dismiss();
            this.f11405t.u();
            return;
        }
        MaterialDialog materialDialog2 = this.f11394i;
        if (materialDialog2 != null && materialDialog2.isShowing()) {
            this.f11394i.dismiss();
            SignaturePreviewIconModel signaturePreviewIconModel = this.f11401p;
            if (signaturePreviewIconModel.signatureEditOptionEnum == SignatureEditOptionEnum.COLOR) {
                Y0(signaturePreviewIconModel);
                return;
            }
            return;
        }
        MaterialDialog materialDialog3 = this.f11396k;
        if (materialDialog3 != null && materialDialog3.isShowing()) {
            this.f11396k.dismiss();
            K0(this.f11402q);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_signature_preview);
        w4.i1();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f11403r = extras.getInt("SIGNATURE_POSITION_FOR_VIEW_PAGER_ACTIVITY", 0);
            if (bundle != null && bundle.getInt(b9.h.L) != this.f11403r) {
                this.f11403r = bundle.getInt(b9.h.L);
            }
            this.f11404s = extras.getBoolean("SIGNATURE_SINGLE_IMAGE_VIEW_PAGER_ACTIVITY", false);
        }
        if (this.f11403r < 0) {
            finish();
            return;
        }
        r0(bundle);
        setToolbar();
        S0(bundle);
        X0();
        U0(this.f11393h.getCurrentItem() + 1);
        R0();
        T0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, android.app.Activity
    public void onResume() {
        super.onResume();
        o4.k(this.f11386a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putStringArrayList("signEditedImageList", this.f11409x);
        bundle.putString(b9.h.S, k0().getColor());
        bundle.putInt("rotation", k0().getRotationDegree());
        bundle.putInt("height", k0().getHeight());
        bundle.putInt("width", k0().getWidth());
        bundle.putInt(b9.h.L, this.f11403r);
    }

    public Bitmap p0() {
        File file = new File(x3.E(this), n0());
        try {
            if (!file.exists()) {
                return i0(o0());
            }
            return i0(file.getPath());
        } catch (Throwable th2) {
            o6.a.h(th2);
            return null;
        }
    }

    /* loaded from: classes.dex */
    public class a implements ViewPager.j {
        a() {
            SignaturePreviewActivity.this = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageSelected(int i10) {
            SignaturePreviewActivity signaturePreviewActivity = SignaturePreviewActivity.this;
            signaturePreviewActivity.f11403r = i10;
            signaturePreviewActivity.U0(i10 + 1);
            SignaturePreviewActivity signaturePreviewActivity2 = SignaturePreviewActivity.this;
            signaturePreviewActivity2.f11411z.setProgress(signaturePreviewActivity2.k0().getDarkenValue());
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageScrollStateChanged(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageScrolled(int i10, float f10, int i11) {
        }
    }

    @Override // o2.b.h
    public void z(o2.b bVar) {
    }

    /* loaded from: classes.dex */
    public class b implements BubbleSeekBar.k {
        b() {
            SignaturePreviewActivity.this = r1;
        }

        @Override // com.xw.repo.BubbleSeekBar.k
        public void b(BubbleSeekBar bubbleSeekBar, int i10, float f10) {
            if (SignaturePreviewActivity.this.k0() != null) {
                SignaturePreviewActivity.this.k0().setDarkenValue(i10);
            }
            SignaturePreviewActivity.this.f0();
        }

        @Override // com.xw.repo.BubbleSeekBar.k
        public void a(BubbleSeekBar bubbleSeekBar, int i10, float f10, boolean z10) {
        }

        @Override // com.xw.repo.BubbleSeekBar.k
        public void c(BubbleSeekBar bubbleSeekBar, int i10, float f10, boolean z10) {
        }
    }
}

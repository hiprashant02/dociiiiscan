package com.cv.lufick.pdfpreviewcompress.helper;

import android.content.DialogInterface;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity;
import com.cv.lufick.advancepdfpreview.helper.e2;
import com.cv.lufick.common.helper.HorizontalRecyclerView;
import com.cv.lufick.common.helper.WaterMarkTypeOptions;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r4;
import com.cv.lufick.common.model.WaterMarkDataModel;
import com.cv.lufick.pdfpreviewcompress.activity.CompressedPDFActivity;
import com.google.gson.Gson;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mikepenz.iconics.view.IconicsImageView;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.xw.repo.BubbleSeekBar;
import java.util.ArrayList;
/* loaded from: classes2.dex */
public class WatermarkUIHandler {

    /* renamed from: a */
    public androidx.appcompat.app.d f15116a;

    /* renamed from: b */
    v5.a f15117b;

    /* renamed from: c */
    m0 f15118c;

    /* renamed from: d */
    WaterMarkDataModel f15119d;

    /* renamed from: e */
    tg.a f15120e;

    /* renamed from: f */
    sg.b f15121f;

    /* renamed from: g */
    RecyclerView f15122g;

    /* renamed from: h */
    e2 f15123h;

    /* renamed from: i */
    PDFType f15124i;

    /* renamed from: j */
    RecyclerView f15125j;

    /* renamed from: k */
    yg.a f15126k;

    /* renamed from: l */
    public u0 f15127l;

    /* loaded from: classes2.dex */
    public enum PDFType {
        ORIGINAL_PDF("WATERMARK_DATA_ORIGINAL_PDF"),
        IMAGE_PDF("WATERMARK_DATA");
        
        final String watermarkStorageKey;

        PDFType(String str) {
            this.watermarkStorageKey = str;
        }

        public String getWatermarkStorageKey() {
            return this.watermarkStorageKey;
        }
    }

    /* loaded from: classes2.dex */
    public class b extends BubbleSeekBar.l {
        b() {
            WatermarkUIHandler.this = r1;
        }

        @Override // com.xw.repo.BubbleSeekBar.k
        public void b(BubbleSeekBar bubbleSeekBar, int i10, float f10) {
            WatermarkUIHandler watermarkUIHandler = WatermarkUIHandler.this;
            androidx.appcompat.app.d dVar = watermarkUIHandler.f15116a;
            if ((dVar instanceof CompressedPDFActivity) && ((CompressedPDFActivity) dVar).f15113s) {
                bubbleSeekBar.setProgress(watermarkUIHandler.f15119d.c());
                return;
            }
            watermarkUIHandler.f15119d.l(i10);
            WatermarkUIHandler.this.R();
            WatermarkUIHandler.this.f15117b.u(true);
        }
    }

    /* loaded from: classes2.dex */
    public class c extends BubbleSeekBar.l {
        c() {
            WatermarkUIHandler.this = r1;
        }

        @Override // com.xw.repo.BubbleSeekBar.k
        public void b(BubbleSeekBar bubbleSeekBar, int i10, float f10) {
            WatermarkUIHandler watermarkUIHandler = WatermarkUIHandler.this;
            androidx.appcompat.app.d dVar = watermarkUIHandler.f15116a;
            if (dVar instanceof AdvancePDFActivity) {
                if (((AdvancePDFActivity) dVar).f12632d.E) {
                    Toast.makeText(dVar, (int) R.string.please_wait_processing, 1).show();
                    bubbleSeekBar.setProgress(WatermarkUIHandler.this.f15119d.c());
                    return;
                } else if (((AdvancePDFActivity) dVar).f12632d.D) {
                    bubbleSeekBar.setProgress(watermarkUIHandler.f15119d.c());
                    return;
                }
            }
            watermarkUIHandler.f15119d.l(i10);
            WatermarkUIHandler.this.R();
            WatermarkUIHandler.this.f15117b.u(true);
        }
    }

    /* loaded from: classes2.dex */
    public class d extends BubbleSeekBar.l {
        d() {
            WatermarkUIHandler.this = r1;
        }

        @Override // com.xw.repo.BubbleSeekBar.k
        public void b(BubbleSeekBar bubbleSeekBar, int i10, float f10) {
            WatermarkUIHandler watermarkUIHandler = WatermarkUIHandler.this;
            androidx.appcompat.app.d dVar = watermarkUIHandler.f15116a;
            if ((dVar instanceof CompressedPDFActivity) && ((CompressedPDFActivity) dVar).f15113s) {
                bubbleSeekBar.setProgress(watermarkUIHandler.f15119d.e());
                return;
            }
            watermarkUIHandler.f15119d.n(i10);
            WatermarkUIHandler.this.R();
            WatermarkUIHandler.this.f15117b.u(true);
        }
    }

    /* loaded from: classes2.dex */
    public class e extends BubbleSeekBar.l {
        e() {
            WatermarkUIHandler.this = r1;
        }

        @Override // com.xw.repo.BubbleSeekBar.k
        public void b(BubbleSeekBar bubbleSeekBar, int i10, float f10) {
            WatermarkUIHandler watermarkUIHandler = WatermarkUIHandler.this;
            androidx.appcompat.app.d dVar = watermarkUIHandler.f15116a;
            if (dVar instanceof AdvancePDFActivity) {
                if (((AdvancePDFActivity) dVar).f12632d.E) {
                    Toast.makeText(dVar, (int) R.string.please_wait_processing, 1).show();
                    bubbleSeekBar.setProgress(WatermarkUIHandler.this.f15119d.e());
                    return;
                } else if (((AdvancePDFActivity) dVar).f12632d.D) {
                    bubbleSeekBar.setProgress(watermarkUIHandler.f15119d.e());
                    return;
                }
            }
            watermarkUIHandler.f15119d.n(i10);
            WatermarkUIHandler.this.R();
            WatermarkUIHandler.this.f15117b.u(true);
        }
    }

    /* loaded from: classes2.dex */
    public class f extends BubbleSeekBar.l {
        f() {
            WatermarkUIHandler.this = r1;
        }

        @Override // com.xw.repo.BubbleSeekBar.k
        public void b(BubbleSeekBar bubbleSeekBar, int i10, float f10) {
            WatermarkUIHandler watermarkUIHandler = WatermarkUIHandler.this;
            androidx.appcompat.app.d dVar = watermarkUIHandler.f15116a;
            if (dVar instanceof AdvancePDFActivity) {
                if (((AdvancePDFActivity) dVar).f12632d.E) {
                    Toast.makeText(dVar, (int) R.string.please_wait_processing, 1).show();
                    bubbleSeekBar.setProgress(WatermarkUIHandler.this.f15119d.e());
                    return;
                } else if (((AdvancePDFActivity) dVar).f12632d.D) {
                    bubbleSeekBar.setProgress(watermarkUIHandler.f15119d.e());
                    return;
                }
            }
            if ((dVar instanceof CompressedPDFActivity) && ((CompressedPDFActivity) dVar).f15113s) {
                bubbleSeekBar.setProgress(watermarkUIHandler.f15119d.e());
                return;
            }
            watermarkUIHandler.f15119d.n(i10);
            WatermarkUIHandler.this.R();
            WatermarkUIHandler.this.f15117b.u(true);
        }
    }

    /* loaded from: classes2.dex */
    public static /* synthetic */ class g {

        /* renamed from: a */
        static final /* synthetic */ int[] f15134a;

        static {
            int[] iArr = new int[WaterMarkTypeOptions.values().length];
            f15134a = iArr;
            try {
                iArr[WaterMarkTypeOptions.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15134a[WaterMarkTypeOptions.STYLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15134a[WaterMarkTypeOptions.FONT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15134a[WaterMarkTypeOptions.ROTATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15134a[WaterMarkTypeOptions.SIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15134a[WaterMarkTypeOptions.OPACITY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f15134a[WaterMarkTypeOptions.COLOR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f15134a[WaterMarkTypeOptions.WATERMARK_TEXT_STYLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f15134a[WaterMarkTypeOptions.REMOVE_TEXT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public WatermarkUIHandler(PDFType pDFType, v5.a aVar, androidx.appcompat.app.d dVar, m0 m0Var, e2 e2Var, u0 u0Var) {
        this.f15127l = u0Var;
        this.f15117b = aVar;
        this.f15116a = dVar;
        this.f15118c = m0Var;
        this.f15123h = e2Var;
        this.f15124i = pDFType;
        try {
            String watermarkStorageKey = pDFType.getWatermarkStorageKey();
            Gson gson = new Gson();
            this.f15119d = (WaterMarkDataModel) gson.o(com.cv.lufick.common.helper.c.d().f().j(watermarkStorageKey, gson.y(new WaterMarkDataModel(), WaterMarkDataModel.class)), WaterMarkDataModel.class);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        if (this.f15119d == null) {
            this.f15119d = new WaterMarkDataModel();
        }
    }

    public /* synthetic */ void B(View view) {
        if (this.f15123h.f12747j.getProgress() != 60) {
            Toast.makeText(this.f15116a, "Opacity has been reset successfully", 1).show();
            this.f15123h.f12747j.setProgress(60.0f);
            this.f15119d.l(60);
            R();
            this.f15117b.u(true);
        }
    }

    public static /* synthetic */ SparseArray C(int i10, SparseArray sparseArray) {
        sparseArray.clear();
        sparseArray.put(0, String.valueOf(45));
        sparseArray.put(1, String.valueOf((int) Sdk$SDKError.Reason.INVALID_CONFIG_RESPONSE_VALUE));
        sparseArray.put(2, String.valueOf(225));
        sparseArray.put(3, String.valueOf((int) Sdk$SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE));
        return sparseArray;
    }

    public static /* synthetic */ SparseArray D(int i10, SparseArray sparseArray) {
        sparseArray.clear();
        return sparseArray;
    }

    public /* synthetic */ void E(RecyclerView recyclerView, CompoundButton compoundButton, boolean z10) {
        q(recyclerView, z10, this.f15126k);
    }

    public /* synthetic */ boolean F(View view, sg.c cVar, sg.l lVar, int i10) {
        androidx.appcompat.app.d dVar = this.f15116a;
        if (dVar instanceof AdvancePDFActivity) {
            return ((AdvancePDFActivity) dVar).f12632d.D;
        }
        if (dVar instanceof CompressedPDFActivity) {
            return ((CompressedPDFActivity) dVar).f15113s;
        }
        return false;
    }

    public /* synthetic */ boolean G(RecyclerView recyclerView, View view, sg.c cVar, sg.l lVar, int i10) {
        yg.a aVar;
        if ((lVar instanceof com.cv.lufick.common.model.k0) && (((com.cv.lufick.common.model.k0) lVar).f13897a instanceof WaterMarkTypeOptions)) {
            if (!this.f15127l.a()) {
                yg.a aVar2 = this.f15126k;
                if (aVar2 != null) {
                    aVar2.o();
                }
                Toast.makeText(this.f15116a, q3.e(R.string.please_enable_watermark), 0).show();
                return true;
            }
            m0 m0Var = this.f15118c;
            if (m0Var != null) {
                m0Var.f15218h.setVisibility(8);
                this.f15118c.f15218h.setOnProgressChangedListener(null);
                this.f15118c.f15219i.setVisibility(8);
            }
            e2 e2Var = this.f15123h;
            if (e2Var != null) {
                e2Var.f12747j.setVisibility(8);
                this.f15123h.f12748k.setVisibility(8);
                this.f15123h.f12747j.setOnProgressChangedListener(null);
                this.f15123h.f12750m.setVisibility(8);
            }
            recyclerView.setVisibility(8);
            if (lVar.isSelectable() && !lVar.isSelected()) {
                return false;
            }
            androidx.appcompat.app.d dVar = this.f15116a;
            if ((dVar instanceof AdvancePDFActivity) && ((AdvancePDFActivity) dVar).f12632d.E) {
                Toast.makeText(dVar, (int) R.string.please_wait_processing, 1).show();
                this.f15126k.o();
                return true;
            }
            if (!lVar.isSelectable() && (aVar = this.f15126k) != null) {
                aVar.o();
            }
            switch (g.f15134a[((com.cv.lufick.common.model.k0) lVar).f13897a.ordinal()]) {
                case 1:
                    V();
                    break;
                case 2:
                    X();
                    break;
                case 3:
                    W(recyclerView);
                    break;
                case 4:
                    x();
                    break;
                case 5:
                    z();
                    break;
                case 6:
                    w();
                    break;
                case 7:
                    U(recyclerView);
                    break;
                case 8:
                    T();
                    break;
                case 9:
                    S();
                    break;
            }
        }
        return false;
    }

    public /* synthetic */ void H(MaterialDialog materialDialog, DialogAction dialogAction) {
        q(this.f15125j, false, this.f15126k);
        Toast.makeText(this.f15116a, q3.e(R.string.remove_sucessfully), 0).show();
    }

    public /* synthetic */ void J(DialogInterface dialogInterface, int i10) {
        if (i10 == 0) {
            this.f15119d.o(false);
            this.f15119d.p(32.0f);
        } else {
            this.f15119d.o(true);
            this.f15119d.p(64.0f);
        }
        this.f15119d.n(45);
        R();
        this.f15117b.u(true);
        dialogInterface.dismiss();
    }

    public /* synthetic */ boolean K(View view, sg.c cVar, sg.l lVar, int i10) {
        androidx.appcompat.app.d dVar = this.f15116a;
        if (dVar instanceof AdvancePDFActivity) {
            return ((AdvancePDFActivity) dVar).f12632d.D;
        }
        if (dVar instanceof CompressedPDFActivity) {
            return ((CompressedPDFActivity) dVar).f15113s;
        }
        return false;
    }

    public /* synthetic */ boolean L(sg.b bVar, View view, sg.c cVar, m8.n nVar, int i10) {
        androidx.appcompat.app.d dVar = this.f15116a;
        if ((dVar instanceof AdvancePDFActivity) && ((AdvancePDFActivity) dVar).f12632d.E) {
            Toast.makeText(dVar, (int) R.string.please_wait_processing, 1).show();
            bVar.v();
            return true;
        }
        this.f15119d.j(nVar.f48796a);
        R();
        this.f15117b.u(true);
        return false;
    }

    public /* synthetic */ void M(r4 r4Var, EditText editText, DialogInterface dialogInterface, int i10) {
        r4Var.b(editText);
        dialogInterface.dismiss();
        String valueOf = String.valueOf(editText.getText());
        if (TextUtils.isEmpty(valueOf)) {
            Toast.makeText(this.f15116a, q3.e(R.string.title_not_empty), 0).show();
            return;
        }
        this.f15119d.r(valueOf);
        this.f15119d.m(false);
        R();
        this.f15117b.u(true);
    }

    public static /* synthetic */ void N(r4 r4Var, EditText editText, DialogInterface dialogInterface, int i10) {
        r4Var.b(editText);
        dialogInterface.dismiss();
    }

    public /* synthetic */ boolean O(View view, sg.c cVar, sg.l lVar, int i10) {
        androidx.appcompat.app.d dVar = this.f15116a;
        if (dVar instanceof AdvancePDFActivity) {
            return ((AdvancePDFActivity) dVar).f12632d.D;
        }
        if (dVar instanceof CompressedPDFActivity) {
            return ((CompressedPDFActivity) dVar).f15113s;
        }
        return false;
    }

    public /* synthetic */ boolean P(sg.b bVar, View view, sg.c cVar, com.cv.lufick.common.model.r rVar, int i10) {
        androidx.appcompat.app.d dVar = this.f15116a;
        if ((dVar instanceof AdvancePDFActivity) && ((AdvancePDFActivity) dVar).f12632d.E) {
            Toast.makeText(dVar, (int) R.string.please_wait_processing, 1).show();
            bVar.v();
            return true;
        }
        this.f15119d.k(rVar.f13974a);
        R();
        this.f15117b.u(true);
        return false;
    }

    public /* synthetic */ void Q(DialogInterface dialogInterface, int i10) {
        this.f15119d.q(i10);
        R();
        this.f15117b.u(true);
        dialogInterface.dismiss();
    }

    private void S() {
        new MaterialDialog.e(this.f15116a).T(q3.e(R.string.confirmation)).m(q3.e(R.string.remove_confirm)).f(false).M(q3.e(R.string.remove)).K(new g1(this)).F(q3.e(R.string.cancel)).I(new h1()).P();
    }

    private void q(RecyclerView recyclerView, boolean z10, yg.a aVar) {
        this.f15127l.b(z10);
        if (aVar != null) {
            aVar.o();
        }
        this.f15120e.n().T();
        m0 m0Var = this.f15118c;
        if (m0Var != null) {
            m0Var.f15218h.setVisibility(8);
            this.f15118c.f15218h.setOnProgressChangedListener(null);
            this.f15118c.f15219i.setVisibility(8);
        }
        e2 e2Var = this.f15123h;
        if (e2Var != null) {
            e2Var.f12747j.setVisibility(8);
            this.f15123h.f12748k.setVisibility(8);
            this.f15123h.f12747j.setOnProgressChangedListener(null);
            this.f15123h.f12750m.setVisibility(8);
        }
        recyclerView.setVisibility(8);
        this.f15117b.u(true);
    }

    public static ArrayList<com.cv.lufick.common.model.r> r() {
        ArrayList<com.cv.lufick.common.model.r> arrayList = new ArrayList<>();
        try {
            String[] list = com.cv.lufick.common.helper.c.d().getAssets().list("text_fonts");
            if (list != null && list.length > 0) {
                for (String str : list) {
                    arrayList.add(new com.cv.lufick.common.model.r("text_fonts/" + str));
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        return arrayList;
    }

    private com.xw.repo.a s(boolean z10) {
        BubbleSeekBar bubbleSeekBar;
        int i10;
        m0 m0Var = this.f15118c;
        if (m0Var != null) {
            bubbleSeekBar = m0Var.f15218h;
        } else {
            bubbleSeekBar = null;
        }
        e2 e2Var = this.f15123h;
        if (e2Var != null) {
            bubbleSeekBar = e2Var.f12747j;
            e2Var.f12748k.setVisibility(0);
            IconicsImageView iconicsImageView = this.f15123h.f12749l;
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            iconicsImageView.setVisibility(i10);
            if (z10) {
                this.f15123h.f12749l.setOnClickListener(new z0(this));
            }
        }
        if (bubbleSeekBar == null) {
            return null;
        }
        com.xw.repo.a k10 = bubbleSeekBar.getConfigBuilder().s(androidx.core.content.b.getColor(this.f15116a, R.color.white)).h(com.lufick.globalappsmodule.theme.b.f30219c).o(com.lufick.globalappsmodule.theme.b.f30219c).n().j(androidx.core.content.b.getColor(this.f15116a, R.color.white)).l(14).p(8).q(12).r(18).a(com.lufick.globalappsmodule.theme.b.f30219c).b(18).k(2);
        bubbleSeekBar.setVisibility(0);
        return k10;
    }

    private void v() {
        BubbleSeekBar bubbleSeekBar;
        m0 m0Var = this.f15118c;
        if (m0Var != null) {
            bubbleSeekBar = m0Var.f15219i;
        } else {
            bubbleSeekBar = null;
        }
        e2 e2Var = this.f15123h;
        if (e2Var != null) {
            bubbleSeekBar = e2Var.f12750m;
        }
        if (bubbleSeekBar == null) {
            return;
        }
        bubbleSeekBar.getConfigBuilder().f(45.0f).e(315.0f).g(this.f15119d.e()).i(3).m().s(androidx.core.content.b.getColor(this.f15116a, R.color.white)).h(com.lufick.globalappsmodule.theme.b.f30219c).o(com.lufick.globalappsmodule.theme.b.f30219c).n().j(androidx.core.content.b.getColor(this.f15116a, R.color.white)).l(14).p(8).q(12).r(18).a(com.lufick.globalappsmodule.theme.b.f30219c).b(18).k(2).c();
        bubbleSeekBar.setCustomSectionTextArray(new j1());
        bubbleSeekBar.setOnProgressChangedListener(new f());
        bubbleSeekBar.setVisibility(0);
    }

    private void w() {
        s(true).f(10.0f).e(255.0f).g(this.f15119d.c()).i(1).c();
        m0 m0Var = this.f15118c;
        if (m0Var != null) {
            m0Var.f15218h.setOnProgressChangedListener(new b());
        }
        e2 e2Var = this.f15123h;
        if (e2Var != null) {
            e2Var.f12747j.setOnProgressChangedListener(new c());
        }
    }

    private void x() {
        if (this.f15119d.i()) {
            s(false).f(0.0f).e(360.0f).g(this.f15119d.e()).i(8).c();
            m0 m0Var = this.f15118c;
            if (m0Var != null) {
                m0Var.f15218h.setOnProgressChangedListener(new d());
            }
            e2 e2Var = this.f15123h;
            if (e2Var != null) {
                e2Var.f12747j.setOnProgressChangedListener(new e());
                return;
            }
            return;
        }
        v();
    }

    private void y(int i10, int i11, int i12, int i13, int i14, BubbleSeekBar.k kVar) {
        BubbleSeekBar bubbleSeekBar;
        m0 m0Var = this.f15118c;
        if (m0Var != null) {
            bubbleSeekBar = m0Var.f15218h;
        } else {
            bubbleSeekBar = null;
        }
        e2 e2Var = this.f15123h;
        if (e2Var != null) {
            bubbleSeekBar = e2Var.f12747j;
            e2Var.f12749l.setVisibility(8);
        }
        if (bubbleSeekBar == null) {
            return;
        }
        bubbleSeekBar.getConfigBuilder().f(i10).e(i11).g(i12).i(i13).s(androidx.core.content.b.getColor(this.f15116a, R.color.white)).h(com.lufick.globalappsmodule.theme.b.f30219c).o(com.lufick.globalappsmodule.theme.b.f30219c).n().j(androidx.core.content.b.getColor(this.f15116a, R.color.white)).l(14).p(8).q(12).r(18).a(com.lufick.globalappsmodule.theme.b.f30219c).b(18).k(i14).c();
        bubbleSeekBar.setOnProgressChangedListener(kVar);
        bubbleSeekBar.setCustomSectionTextArray(new k1());
        bubbleSeekBar.setVisibility(0);
        e2 e2Var2 = this.f15123h;
        if (e2Var2 != null) {
            e2Var2.f12748k.setVisibility(0);
        }
    }

    private void z() {
        y(10, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, (int) this.f15119d.f(), 1, -1, new a());
    }

    public void A(HorizontalRecyclerView horizontalRecyclerView, RecyclerView recyclerView) {
        this.f15125j = recyclerView;
        this.f15122g = horizontalRecyclerView;
        horizontalRecyclerView.setVisibility(0);
        com.cv.lufick.common.helper.c.d().f();
        tg.a aVar = new tg.a();
        this.f15120e = aVar;
        this.f15121f = sg.b.l0(aVar);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f15116a, 0, false);
        com.cv.lufick.common.model.j0 withSelectable = new com.cv.lufick.common.model.j0(this).withSelectable(false);
        this.f15120e.d(withSelectable);
        this.f15120e.r(u());
        horizontalRecyclerView.setAdapter(this.f15121f);
        horizontalRecyclerView.setLayoutManager(linearLayoutManager);
        this.f15121f.y0(true);
        this.f15121f.z0(true);
        this.f15121f.p0(false);
        this.f15121f.m0(true);
        this.f15126k = (yg.a) this.f15121f.A(yg.a.class);
        withSelectable.f13891a = new v0(this, recyclerView);
        this.f15121f.s0(new c1(this));
        this.f15121f.q0(new d1(this, recyclerView));
    }

    public void R() {
        String x10 = new Gson().x(this.f15119d);
        com.cv.lufick.common.helper.c.d().f().o(this.f15124i.getWatermarkStorageKey(), x10);
    }

    public void T() {
        String[] strArr = {this.f15116a.getString(R.string.repeat_text), this.f15116a.getString(R.string.single_text)};
        bb.b bVar = new bb.b(this.f15116a);
        bVar.t(R.string.watermark_style);
        bVar.s(strArr, this.f15119d.i() ? 1 : 0, new i1(this));
        bVar.a().show();
    }

    public void U(RecyclerView recyclerView) {
        recyclerView.setVisibility(0);
        tg.a aVar = new tg.a();
        sg.b l02 = sg.b.l0(aVar);
        aVar.r(t());
        RecyclerView.o linearLayoutManager = new LinearLayoutManager(this.f15116a, 0, false);
        recyclerView.setAdapter(l02);
        recyclerView.setLayoutManager(linearLayoutManager);
        l02.y0(true);
        l02.z0(true);
        l02.p0(false);
        l02.m0(false);
        l02.s0(new a1(this));
        l02.q0(new b1(this, l02));
    }

    public void V() {
        View inflate = this.f15116a.getLayoutInflater().inflate(R.layout.input_dialog, (ViewGroup) null);
        EditText editText = (EditText) inflate.findViewById(R.id.edittext);
        editText.setText(this.f15119d.h());
        try {
            editText.selectAll();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        r4 r4Var = new r4();
        new bb.b(this.f15116a).t(R.string.watermark_text).v(inflate).d(false).q(q3.e(R.string.f11025ok), new x0(this, r4Var, editText)).l(q3.e(R.string.cancel), new y0(r4Var, editText)).w();
        r4Var.e(editText);
    }

    public void W(RecyclerView recyclerView) {
        recyclerView.setVisibility(0);
        RecyclerView.o linearLayoutManager = new LinearLayoutManager(this.f15116a, 0, false);
        tg.a aVar = new tg.a();
        sg.b l02 = sg.b.l0(aVar);
        aVar.r(r());
        recyclerView.setAdapter(l02);
        recyclerView.setLayoutManager(linearLayoutManager);
        l02.y0(true);
        l02.z0(true);
        l02.p0(false);
        l02.m0(false);
        l02.s0(new e1(this));
        l02.q0(new f1(this, l02));
    }

    public void X() {
        bb.b bVar = new bb.b(this.f15116a);
        bVar.t(R.string.text_font);
        bVar.s(new String[]{"NORMAL", "BOLD", "ITALIC"}, this.f15119d.g(), new w0(this));
        bVar.a().show();
    }

    ArrayList<m8.n> t() {
        ArrayList<m8.n> arrayList = new ArrayList<>();
        arrayList.add(new m8.n(WaterMarkDataModel.WatermarkColor.DARK_GRAY));
        arrayList.add(new m8.n(WaterMarkDataModel.WatermarkColor.LIGHT_GRAY));
        arrayList.add(new m8.n(WaterMarkDataModel.WatermarkColor.WHITE));
        arrayList.add(new m8.n(WaterMarkDataModel.WatermarkColor.CUSTOM_RED));
        arrayList.add(new m8.n(WaterMarkDataModel.WatermarkColor.CUSTOM_BLUE));
        arrayList.add(new m8.n(WaterMarkDataModel.WatermarkColor.CUSTOM_BLUE_GRAY));
        arrayList.add(new m8.n(WaterMarkDataModel.WatermarkColor.CUSTOM_GREEN));
        arrayList.add(new m8.n(WaterMarkDataModel.WatermarkColor.CUSTOM_INDIGO));
        arrayList.add(new m8.n(WaterMarkDataModel.WatermarkColor.CUSTOM_ORANGE));
        arrayList.add(new m8.n(WaterMarkDataModel.WatermarkColor.CUSTOM_PURPLE));
        arrayList.add(new m8.n(WaterMarkDataModel.WatermarkColor.CUSTOM_TEAL));
        return arrayList;
    }

    public ArrayList<com.mikepenz.fastadapter.items.a> u() {
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList = new ArrayList<>();
        arrayList.add(new com.cv.lufick.common.model.k0(this, WaterMarkTypeOptions.TEXT).withSelectable(false));
        arrayList.add(new com.cv.lufick.common.model.k0(this, WaterMarkTypeOptions.SIZE).withSelectable(true));
        arrayList.add(new com.cv.lufick.common.model.k0(this, WaterMarkTypeOptions.COLOR).withSelectable(true));
        arrayList.add(new com.cv.lufick.common.model.k0(this, WaterMarkTypeOptions.OPACITY).withSelectable(true));
        arrayList.add(new com.cv.lufick.common.model.k0(this, WaterMarkTypeOptions.FONT).withSelectable(true));
        arrayList.add(new com.cv.lufick.common.model.k0(this, WaterMarkTypeOptions.STYLE).withSelectable(false));
        arrayList.add(new com.cv.lufick.common.model.k0(this, WaterMarkTypeOptions.ROTATE).withSelectable(true));
        arrayList.add(new com.cv.lufick.common.model.k0(this, WaterMarkTypeOptions.WATERMARK_TEXT_STYLE).withSelectable(false));
        arrayList.add(new com.cv.lufick.common.model.k0(this, WaterMarkTypeOptions.REMOVE_TEXT).withSelectable(false));
        return arrayList;
    }

    /* loaded from: classes2.dex */
    public class a implements BubbleSeekBar.k {
        a() {
            WatermarkUIHandler.this = r1;
        }

        @Override // com.xw.repo.BubbleSeekBar.k
        public void b(BubbleSeekBar bubbleSeekBar, int i10, float f10) {
            WatermarkUIHandler watermarkUIHandler = WatermarkUIHandler.this;
            androidx.appcompat.app.d dVar = watermarkUIHandler.f15116a;
            if (dVar instanceof AdvancePDFActivity) {
                if (((AdvancePDFActivity) dVar).f12632d.E) {
                    Toast.makeText(dVar, (int) R.string.please_wait_processing, 1).show();
                    bubbleSeekBar.setProgress(WatermarkUIHandler.this.f15119d.f());
                    return;
                } else if (((AdvancePDFActivity) dVar).f12632d.D) {
                    bubbleSeekBar.setProgress(watermarkUIHandler.f15119d.f());
                    return;
                }
            }
            if ((dVar instanceof CompressedPDFActivity) && ((CompressedPDFActivity) dVar).f15113s) {
                bubbleSeekBar.setProgress(watermarkUIHandler.f15119d.f());
                return;
            }
            watermarkUIHandler.f15119d.p(f10);
            WatermarkUIHandler.this.R();
            WatermarkUIHandler.this.f15117b.u(true);
        }

        @Override // com.xw.repo.BubbleSeekBar.k
        public void a(BubbleSeekBar bubbleSeekBar, int i10, float f10, boolean z10) {
        }

        @Override // com.xw.repo.BubbleSeekBar.k
        public void c(BubbleSeekBar bubbleSeekBar, int i10, float f10, boolean z10) {
        }
    }
}

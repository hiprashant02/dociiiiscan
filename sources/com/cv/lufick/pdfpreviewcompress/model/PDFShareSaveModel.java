package com.cv.lufick.pdfpreviewcompress.model;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.enums.FileTypeEnum;
import com.cv.lufick.common.helper.c;
import com.cv.lufick.common.helper.f3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x0;
import com.cv.lufick.common.helper.y2;
import com.cv.lufick.pdfpreviewcompress.activity.CompressedPDFActivity;
import com.cv.lufick.pdfpreviewcompress.helper.m0;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.switchmaterial.SwitchMaterial;
import java.io.Serializable;
import java.util.List;
import m8.d;
import m8.e;
import m8.f;
import m8.g;
import m8.h;
import m8.i;
import m8.j;
import m8.k;
import m8.l;
import sg.b;
/* loaded from: classes2.dex */
public class PDFShareSaveModel extends l6.a {

    /* renamed from: a */
    public FileTypeEnum f15297a;

    /* renamed from: c */
    public a f15299c;

    /* renamed from: d */
    CompressedPDFActivity f15300d;

    /* renamed from: i */
    y2 f15305i;

    /* renamed from: j */
    public String f15306j;

    /* renamed from: k */
    public String f15307k;

    /* renamed from: b */
    public String f15298b = null;

    /* renamed from: e */
    public ACTION_TYPE f15301e = ACTION_TYPE.SHARE;

    /* renamed from: f */
    public boolean f15302f = false;

    /* renamed from: g */
    public boolean f15303g = false;

    /* renamed from: h */
    public boolean f15304h = false;

    /* loaded from: classes2.dex */
    public enum ACTION_TYPE {
        SAVE,
        SHARE,
        PDF_TOOL
    }

    /* loaded from: classes2.dex */
    public interface a {
        void a();

        void b();

        void onCancel();
    }

    public PDFShareSaveModel(CompressedPDFActivity compressedPDFActivity) {
        this.f15297a = FileTypeEnum.PDF;
        this.f15300d = compressedPDFActivity;
        this.f15305i = compressedPDFActivity.f15108n;
        String i10 = c.d().f().i("PDF_SS_FILE_TYPE_PREF_KEY");
        try {
            if (!TextUtils.isEmpty(i10)) {
                this.f15297a = FileTypeEnum.valueOf(i10);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public b getViewHolder(View view) {
        return new b(view);
    }

    public boolean g() {
        if (this.f15297a == FileTypeEnum.PDF && !TextUtils.isEmpty(this.f15298b)) {
            return true;
        }
        return false;
    }

    @Override // l6.a
    public l6.c getBSDataModel() {
        return null;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.bottomsheet_share_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.share_bottom_sheet_container;
    }

    public boolean h() {
        if (!this.f15302f && !this.f15303g) {
            return false;
        }
        return true;
    }

    public void i(Bundle bundle) {
        if (bundle != null) {
            try {
                String name = this.f15301e.name();
                Serializable serializable = bundle.getSerializable(name + "PDF_SS_FILE_TYPE");
                if (serializable instanceof FileTypeEnum) {
                    this.f15297a = (FileTypeEnum) serializable;
                }
                this.f15302f = bundle.getBoolean(name + "PDF_SS_CREATE_ZIP_FILE", false);
                this.f15304h = bundle.getBoolean(name + "PDF_SS_CREATE_LONG_IMAGE", false);
                this.f15306j = bundle.getString(name + "PDF_SS_USER_INPUT_NAME", null);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    public void j(Bundle bundle) {
        try {
            String name = this.f15301e.name();
            bundle.putSerializable(name + "PDF_SS_FILE_TYPE", this.f15297a);
            bundle.putBoolean(name + "PDF_SS_CREATE_ZIP_FILE", this.f15302f);
            bundle.putBoolean(name + "PDF_SS_CREATE_LONG_IMAGE", this.f15304h);
            bundle.putString(name + "PDF_SS_USER_INPUT_NAME", this.f15306j);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void l(String str) {
        this.f15307k = str;
    }

    /* loaded from: classes2.dex */
    public class b extends b.f<PDFShareSaveModel> {

        /* renamed from: b */
        MaterialButtonToggleGroup f15308b;

        /* renamed from: c */
        SwitchMaterial f15309c;

        /* renamed from: d */
        SwitchMaterial f15310d;

        /* renamed from: e */
        SwitchMaterial f15311e;

        /* renamed from: f */
        SwitchMaterial f15312f;

        /* renamed from: g */
        Button f15313g;

        /* renamed from: h */
        Button f15314h;

        /* renamed from: i */
        View f15315i;

        /* renamed from: j */
        View f15316j;

        /* renamed from: k */
        TextView f15317k;

        /* renamed from: l */
        TextView f15318l;

        /* renamed from: m */
        TextView f15319m;

        /* renamed from: n */
        LinearLayout f15320n;

        /* renamed from: o */
        LinearLayout f15321o;

        /* renamed from: p */
        TextView f15322p;

        /* renamed from: q */
        TextView f15323q;

        /* renamed from: r */
        Button f15324r;

        /* loaded from: classes2.dex */
        public class a implements r3 {

            /* renamed from: a */
            final /* synthetic */ PDFShareSaveModel f15326a;

            a(PDFShareSaveModel pDFShareSaveModel) {
                b.this = r1;
                this.f15326a = pDFShareSaveModel;
            }

            @Override // com.cv.lufick.common.helper.r3
            public void a(String str) {
                this.f15326a.f15298b = str;
            }

            @Override // com.cv.lufick.common.helper.r3
            public void onCancel() {
                b.this.f15309c.setChecked(false);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(View view) {
            super(view);
            PDFShareSaveModel.this = r2;
            this.f15308b = (MaterialButtonToggleGroup) view.findViewById(R.id.pdf_image_toggle_button);
            this.f15309c = (SwitchMaterial) view.findViewById(R.id.password_switch);
            this.f15310d = (SwitchMaterial) view.findViewById(R.id.ocr_text_switch);
            this.f15311e = (SwitchMaterial) view.findViewById(R.id.create_zip);
            this.f15312f = (SwitchMaterial) view.findViewById(R.id.create_long_image);
            this.f15316j = view.findViewById(R.id.pdf_size_divider);
            this.f15313g = (Button) view.findViewById(R.id.share_button);
            this.f15314h = (Button) view.findViewById(R.id.cancel_button);
            this.f15315i = view.findViewById(R.id.share_buttons_container);
            this.f15317k = (TextView) view.findViewById(R.id.share_format_text);
            this.f15318l = (TextView) view.findViewById(R.id.compress_txt);
            this.f15319m = (TextView) view.findViewById(R.id.compress_link_txt);
            this.f15320n = (LinearLayout) view.findViewById(R.id.compress_layout);
            this.f15321o = (LinearLayout) view.findViewById(R.id.pdf_size_layout);
            this.f15324r = (Button) view.findViewById(R.id.image_button);
            this.f15322p = (TextView) view.findViewById(R.id.pdf_size_text);
            this.f15323q = (TextView) view.findViewById(R.id.pdf_page_size);
            if (r2.f15301e == ACTION_TYPE.SHARE) {
                this.f15315i.setVisibility(0);
            } else {
                this.f15315i.setVisibility(8);
            }
        }

        public /* synthetic */ void o(PDFShareSaveModel pDFShareSaveModel, MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z10) {
            if (i10 == R.id.pdf_button && z10) {
                this.f15309c.setEnabled(true);
                this.f15310d.setEnabled(true);
                this.f15312f.setEnabled(false);
                this.f15312f.setChecked(false);
                this.f15321o.setVisibility(0);
                this.f15316j.setVisibility(0);
                pDFShareSaveModel.f15297a = FileTypeEnum.PDF;
            } else if (i10 == R.id.image_button && z10) {
                this.f15309c.setEnabled(false);
                this.f15309c.setChecked(false);
                this.f15310d.setEnabled(false);
                this.f15310d.setChecked(false);
                this.f15312f.setEnabled(true);
                this.f15321o.setVisibility(8);
                this.f15316j.setVisibility(8);
                pDFShareSaveModel.f15297a = FileTypeEnum.IMAGE;
            }
            if (pDFShareSaveModel.f15297a != null) {
                c.d().f().o("PDF_SS_FILE_TYPE_PREF_KEY", pDFShareSaveModel.f15297a.name());
            }
            y();
        }

        public /* synthetic */ void p(PDFShareSaveModel pDFShareSaveModel, CompoundButton compoundButton, boolean z10) {
            if (z10) {
                n(pDFShareSaveModel);
            } else {
                pDFShareSaveModel.f15298b = null;
            }
        }

        public /* synthetic */ void q(View view) {
            m0.l0(PDFShareSaveModel.this.f15300d, this.f15322p);
        }

        public static /* synthetic */ void r(PDFShareSaveModel pDFShareSaveModel, CompoundButton compoundButton, boolean z10) {
            pDFShareSaveModel.f15305i.f13668g = z10;
        }

        public /* synthetic */ void t(PDFShareSaveModel pDFShareSaveModel, CompoundButton compoundButton, boolean z10) {
            if (w4.V0()) {
                m(pDFShareSaveModel, z10);
                return;
            }
            x0.o(PDFShareSaveModel.this.f15300d, null);
            if (z10) {
                this.f15312f.setChecked(false);
            }
        }

        public /* synthetic */ void u(View view) {
            a aVar = PDFShareSaveModel.this.f15299c;
            if (aVar != null) {
                aVar.a();
            }
        }

        public /* synthetic */ void v(View view) {
            a aVar = PDFShareSaveModel.this.f15299c;
            if (aVar != null) {
                aVar.onCancel();
            }
        }

        public /* synthetic */ void w(View view) {
            a aVar = PDFShareSaveModel.this.f15299c;
            if (aVar != null) {
                aVar.b();
            }
        }

        private void y() {
            int checkedButtonId = this.f15308b.getCheckedButtonId();
            if (checkedButtonId == R.id.pdf_button) {
                if (PDFShareSaveModel.this.f15301e == ACTION_TYPE.SHARE) {
                    this.f15317k.setText(R.string.share_as_pdf);
                } else {
                    this.f15317k.setText(R.string.save_as_pdf);
                }
            } else if (checkedButtonId == R.id.image_button) {
                if (PDFShareSaveModel.this.f15301e == ACTION_TYPE.SHARE) {
                    this.f15317k.setText(R.string.share_as_image);
                } else {
                    this.f15317k.setText(R.string.save_as_image);
                }
            }
        }

        private void z() {
            if (TextUtils.isEmpty(PDFShareSaveModel.this.f15298b)) {
                this.f15309c.setChecked(false);
            } else {
                this.f15309c.setChecked(true);
            }
        }

        @Override // sg.b.f
        /* renamed from: l */
        public void bindView(PDFShareSaveModel pDFShareSaveModel, List<Object> list) {
            String e10 = q3.e(R.string.image);
            String str = e10 + "(JPG)";
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new RelativeSizeSpan(1.0f), 0, e10.length(), 33);
            spannableString.setSpan(new RelativeSizeSpan(0.5f), e10.length(), str.length(), 33);
            this.f15324r.setText(spannableString);
            this.f15308b.b(new d(this, pDFShareSaveModel));
            if (pDFShareSaveModel.f15297a == FileTypeEnum.PDF) {
                this.f15308b.e(R.id.pdf_button);
                this.f15312f.setEnabled(false);
                this.f15312f.setChecked(false);
                this.f15321o.setVisibility(0);
                this.f15316j.setVisibility(0);
            } else {
                this.f15308b.e(R.id.image_button);
                this.f15312f.setEnabled(true);
                this.f15321o.setVisibility(8);
                this.f15316j.setVisibility(8);
            }
            z();
            this.f15309c.setOnCheckedChangeListener(new e(this, pDFShareSaveModel));
            this.f15322p.setText(w4.G0().j("pdf_page_size", "A4"));
            this.f15323q.setText(q3.e(R.string.title_pdf_page_size) + ":");
            this.f15321o.setOnClickListener(new f(this));
            this.f15310d.setChecked(pDFShareSaveModel.f15305i.f13668g);
            this.f15310d.setOnCheckedChangeListener(new g(pDFShareSaveModel));
            this.f15311e.setChecked(pDFShareSaveModel.f15302f);
            this.f15311e.setOnCheckedChangeListener(new h(pDFShareSaveModel));
            this.f15312f.setChecked(pDFShareSaveModel.f15304h);
            this.f15312f.setOnCheckedChangeListener(new i(this, pDFShareSaveModel));
            this.f15313g.setOnClickListener(new j(this));
            this.f15314h.setOnClickListener(new k(this));
            y();
            if (!TextUtils.isEmpty(PDFShareSaveModel.this.f15307k)) {
                this.f15320n.setVisibility(0);
                if (PDFShareSaveModel.this.f15300d.f15105k.p()) {
                    this.f15318l.setText(PDFShareSaveModel.this.f15307k);
                    this.f15318l.setVisibility(0);
                } else {
                    this.f15318l.setVisibility(8);
                }
                SpannableString spannableString2 = new SpannableString(q3.e(R.string.compress_now));
                spannableString2.setSpan(new UnderlineSpan(), 0, spannableString2.length(), 0);
                this.f15319m.setText(spannableString2);
            } else {
                this.f15320n.setVisibility(8);
            }
            this.f15319m.setOnClickListener(new l(this));
        }

        public void m(PDFShareSaveModel pDFShareSaveModel, boolean z10) {
            pDFShareSaveModel.f15304h = z10;
            PDFShareSaveModel.this.f15300d.f15106l.p();
        }

        public void n(PDFShareSaveModel pDFShareSaveModel) {
            f3.f(PDFShareSaveModel.this.f15300d, new a(pDFShareSaveModel));
        }

        @Override // sg.b.f
        /* renamed from: x */
        public void unbindView(PDFShareSaveModel pDFShareSaveModel) {
        }
    }
}

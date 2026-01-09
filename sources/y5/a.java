package y5;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity;
import com.cv.lufick.common.enums.FileTypeEnum;
import com.cv.lufick.common.helper.f3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x0;
import com.cv.lufick.pdfpreviewcompress.model.PDFShareSaveModel;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.switchmaterial.SwitchMaterial;
import java.util.List;
import sg.b;
/* compiled from: AdvancePDFShareModel.java */
/* loaded from: classes2.dex */
public class a extends l6.a {

    /* renamed from: c */
    AdvancePDFActivity f55069c;

    /* renamed from: i */
    public String f55075i;

    /* renamed from: j */
    String f55076j;

    /* renamed from: k */
    String f55077k;

    /* renamed from: l */
    public i f55078l;

    /* renamed from: m */
    public i f55079m;

    /* renamed from: n */
    public MaterialButtonToggleGroup f55080n;

    /* renamed from: a */
    public FileTypeEnum f55067a = FileTypeEnum.PDF;

    /* renamed from: b */
    public String f55068b = null;

    /* renamed from: d */
    public PDFShareSaveModel.ACTION_TYPE f55070d = PDFShareSaveModel.ACTION_TYPE.SHARE;

    /* renamed from: e */
    public boolean f55071e = false;

    /* renamed from: f */
    public boolean f55072f = true;

    /* renamed from: g */
    public boolean f55073g = false;

    /* renamed from: h */
    public boolean f55074h = false;

    /* compiled from: AdvancePDFShareModel.java */
    /* renamed from: y5.a$a */
    /* loaded from: classes2.dex */
    public interface InterfaceC0752a {
        void a();

        void onCancel();
    }

    public a(AdvancePDFActivity advancePDFActivity) {
        this.f55069c = advancePDFActivity;
    }

    public void f(i iVar) {
        this.f55079m = iVar;
    }

    public void g(i iVar) {
        this.f55078l = iVar;
    }

    @Override // l6.a
    public l6.c getBSDataModel() {
        return null;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.bottomsheet_advance_pdf_share_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.share_bottom_sheet_container;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: h */
    public b getViewHolder(View view) {
        return new b(view);
    }

    public boolean i() {
        if (this.f55067a == FileTypeEnum.PDF && !TextUtils.isEmpty(this.f55068b)) {
            return true;
        }
        return false;
    }

    public boolean j() {
        if (!this.f55071e && !this.f55073g) {
            return false;
        }
        return true;
    }

    public void l(String str) {
        this.f55076j = str;
    }

    public void m(String str) {
        this.f55077k = str;
    }

    public void n(String str) {
        this.f55075i = str;
    }

    /* compiled from: AdvancePDFShareModel.java */
    /* loaded from: classes2.dex */
    public class b extends b.f<a> {

        /* renamed from: b */
        Button f55081b;

        /* renamed from: c */
        Button f55082c;

        /* renamed from: d */
        SwitchMaterial f55083d;

        /* renamed from: e */
        SwitchMaterial f55084e;

        /* renamed from: f */
        SwitchMaterial f55085f;

        /* renamed from: g */
        TextView f55086g;

        /* renamed from: h */
        SwitchMaterial f55087h;

        /* renamed from: i */
        View f55088i;

        /* compiled from: AdvancePDFShareModel.java */
        /* renamed from: y5.a$b$a */
        /* loaded from: classes2.dex */
        public class C0753a implements r3 {

            /* renamed from: a */
            final /* synthetic */ a f55090a;

            C0753a(a aVar) {
                b.this = r1;
                this.f55090a = aVar;
            }

            @Override // com.cv.lufick.common.helper.r3
            public void a(String str) {
                a aVar = this.f55090a;
                aVar.f55068b = str;
                b.this.u(aVar);
            }

            @Override // com.cv.lufick.common.helper.r3
            public void onCancel() {
                b.this.f55083d.setChecked(false);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            a.this = r2;
            r2.f55080n = (MaterialButtonToggleGroup) view.findViewById(R.id.pdf_image_toggle_button);
            this.f55083d = (SwitchMaterial) view.findViewById(R.id.password_switch);
            this.f55084e = (SwitchMaterial) view.findViewById(R.id.create_zip);
            this.f55085f = (SwitchMaterial) view.findViewById(R.id.create_long_image);
            this.f55081b = (Button) view.findViewById(R.id.pdf_button);
            this.f55082c = (Button) view.findViewById(R.id.image_button);
            this.f55086g = (TextView) view.findViewById(R.id.share_format_text);
            this.f55087h = (SwitchMaterial) view.findViewById(R.id.share_all_checkbox);
            this.f55088i = view.findViewById(R.id.share_all_divider);
            if (r2.f55070d == PDFShareSaveModel.ACTION_TYPE.SHARE) {
                this.f55087h.setText(R.string.share_all);
            } else {
                this.f55087h.setText(R.string.save_all);
            }
        }

        private void l(a aVar, boolean z10) {
            aVar.f55074h = z10;
        }

        private void m(a aVar) {
            f3.f(a.this.f55069c, new C0753a(aVar));
        }

        public /* synthetic */ void n(a aVar, MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z10) {
            if (i10 == R.id.pdf_button && z10) {
                this.f55083d.setEnabled(true);
                this.f55085f.setChecked(false);
                this.f55085f.setEnabled(false);
                aVar.f55067a = FileTypeEnum.PDF;
            } else if (i10 == R.id.image_button && z10) {
                this.f55083d.setEnabled(false);
                this.f55083d.setChecked(false);
                this.f55085f.setEnabled(true);
                aVar.f55067a = FileTypeEnum.IMAGE;
            }
            w();
        }

        public /* synthetic */ void o(a aVar, View view) {
            u(aVar);
        }

        public /* synthetic */ void p(a aVar, View view) {
            u(aVar);
        }

        public /* synthetic */ void q(a aVar, CompoundButton compoundButton, boolean z10) {
            if (z10) {
                m(aVar);
            } else {
                aVar.f55068b = null;
            }
            u(aVar);
        }

        public /* synthetic */ void r(a aVar, CompoundButton compoundButton, boolean z10) {
            aVar.f55071e = z10;
            u(aVar);
        }

        public static /* synthetic */ void s(a aVar, CompoundButton compoundButton, boolean z10) {
            aVar.f55072f = z10;
            i iVar = aVar.f55079m;
            if (iVar != null) {
                iVar.success();
            }
        }

        public /* synthetic */ void t(a aVar, CompoundButton compoundButton, boolean z10) {
            if (w4.V0()) {
                l(aVar, z10);
            } else {
                x0.o(a.this.f55069c, null);
                if (z10) {
                    this.f55085f.setChecked(false);
                }
            }
            u(aVar);
        }

        public void u(a aVar) {
            i iVar = aVar.f55078l;
            if (iVar != null) {
                iVar.success();
            }
        }

        private void w() {
            int checkedButtonId = a.this.f55080n.getCheckedButtonId();
            if (checkedButtonId == R.id.pdf_button) {
                if (a.this.f55070d == PDFShareSaveModel.ACTION_TYPE.SHARE) {
                    this.f55086g.setText(R.string.share_as_pdf);
                } else {
                    this.f55086g.setText(R.string.save_as_pdf);
                }
            } else if (checkedButtonId == R.id.image_button) {
                if (a.this.f55070d == PDFShareSaveModel.ACTION_TYPE.SHARE) {
                    this.f55086g.setText(R.string.share_as_image);
                } else {
                    this.f55086g.setText(R.string.save_as_image);
                }
            }
        }

        private void x(a aVar) {
            this.f55083d.setChecked(!TextUtils.isEmpty(aVar.f55068b));
        }

        @Override // sg.b.f
        /* renamed from: k */
        public void bindView(a aVar, List<Object> list) {
            String e10 = q3.e(R.string.image);
            String str = e10 + "(JPG)";
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new RelativeSizeSpan(1.0f), 0, e10.length(), 33);
            spannableString.setSpan(new RelativeSizeSpan(0.5f), e10.length(), str.length(), 33);
            this.f55082c.setText(spannableString);
            a.this.f55080n.b(new y5.b(this, aVar));
            this.f55081b.setOnClickListener(new c(this, aVar));
            this.f55082c.setOnClickListener(new d(this, aVar));
            if (aVar.f55067a == FileTypeEnum.PDF) {
                a.this.f55080n.e(R.id.pdf_button);
                this.f55085f.setEnabled(false);
                this.f55085f.setChecked(false);
            } else {
                a.this.f55080n.e(R.id.image_button);
                this.f55085f.setEnabled(true);
            }
            x(aVar);
            this.f55083d.setOnCheckedChangeListener(new e(this, aVar));
            this.f55084e.setChecked(aVar.f55071e);
            this.f55084e.setOnCheckedChangeListener(new f(this, aVar));
            if (a.this.f55069c.f12633e.v()) {
                this.f55087h.setVisibility(8);
                this.f55088i.setVisibility(8);
                aVar.f55072f = false;
            } else {
                this.f55087h.setChecked(aVar.f55072f);
                this.f55087h.setOnCheckedChangeListener(new g(aVar));
            }
            this.f55085f.setChecked(aVar.f55074h);
            this.f55085f.setOnCheckedChangeListener(new h(this, aVar));
            w();
        }

        @Override // sg.b.f
        /* renamed from: v */
        public void unbindView(a aVar) {
        }
    }
}

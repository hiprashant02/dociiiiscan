package l8;

import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.ScaleTypeOptions;
import com.cv.lufick.common.helper.ScannerOptions;
import com.cv.lufick.common.helper.h0;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.u4;
import com.cv.lufick.common.helper.w2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.model.c0;
import com.cv.lufick.common.model.j;
import com.cv.lufick.pdfpreviewcompress.activity.CompressedPDFActivity;
import com.cv.lufick.pdfpreviewcompress.helper.t0;
import java.io.File;
import java.util.ArrayList;
import m8.m;
/* compiled from: CompressedPDFHelper.java */
/* loaded from: classes2.dex */
public class h {

    /* renamed from: f  reason: collision with root package name */
    public static boolean f48392f = true;

    /* renamed from: a  reason: collision with root package name */
    CompressedPDFActivity f48393a;

    /* renamed from: b  reason: collision with root package name */
    public m f48394b;

    /* renamed from: c  reason: collision with root package name */
    u4 f48395c = com.cv.lufick.common.helper.c.d().f();

    /* renamed from: d  reason: collision with root package name */
    public ArrayList<File> f48396d = new ArrayList<>();

    /* renamed from: e  reason: collision with root package name */
    com.cv.lufick.pdfpreviewcompress.helper.d f48397e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CompressedPDFHelper.java */
    /* loaded from: classes2.dex */
    public class a implements MaterialDialog.k {
        a() {
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            materialDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CompressedPDFHelper.java */
    /* loaded from: classes2.dex */
    public class b implements MaterialDialog.k {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ EditText f48399a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ EditText f48400b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ EditText f48401c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ m8.a f48402d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ CheckBox f48403e;

        b(EditText editText, EditText editText2, EditText editText3, m8.a aVar, CheckBox checkBox) {
            this.f48399a = editText;
            this.f48400b = editText2;
            this.f48401c = editText3;
            this.f48402d = aVar;
            this.f48403e = checkBox;
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            String obj = this.f48399a.getText().toString();
            String obj2 = this.f48400b.getText().toString();
            String obj3 = this.f48401c.getText().toString();
            try {
                if (!TextUtils.isEmpty(obj)) {
                    if (h.this.f(Integer.parseInt(obj))) {
                        this.f48402d.m(Integer.parseInt(obj));
                    } else {
                        throw new DSException.InvalidValueException(q3.e(R.string.invalid_value));
                    }
                } else {
                    this.f48402d.m(-1);
                }
                if (!TextUtils.isEmpty(obj2)) {
                    if (h.this.f(Integer.parseInt(obj2))) {
                        this.f48402d.j(Integer.parseInt(obj2));
                    } else {
                        throw new DSException.InvalidValueException(q3.e(R.string.invalid_value));
                    }
                } else {
                    this.f48402d.j(-1);
                }
                if (!TextUtils.isEmpty(obj3)) {
                    if (h.this.f(Integer.parseInt(obj3))) {
                        this.f48402d.i(Integer.parseInt(obj3));
                    } else {
                        throw new DSException.InvalidValueException(q3.e(R.string.invalid_value));
                    }
                } else {
                    this.f48402d.i(-1);
                }
                com.cv.lufick.common.helper.c.d().f().k("PDF_STRETCH_SIZE", this.f48403e.isChecked());
                materialDialog.dismiss();
                h.this.f48393a.b0();
            } catch (DSException.InvalidValueException e10) {
                Toast.makeText(h.this.f48393a, e10.getMessage(), 1).show();
            } catch (NumberFormatException unused) {
                Toast.makeText(h.this.f48393a, q3.e(R.string.invalid_value), 1).show();
            }
        }
    }

    public h(CompressedPDFActivity compressedPDFActivity, com.cv.lufick.pdfpreviewcompress.helper.d dVar) {
        this.f48393a = compressedPDFActivity;
        this.f48397e = dVar;
    }

    public static void c() {
        try {
            h0.f13406a = null;
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static void d(Activity activity, long j10) {
        if (j10 > 10000 && f48392f && w2.h()) {
            f48392f = false;
            w4.z1(activity, q3.e(R.string.pdf_ocr_slow_warning));
        }
    }

    public ArrayList<com.mikepenz.fastadapter.items.a> a() {
        boolean f10 = t0.f();
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList = new ArrayList<>();
        arrayList.add(new c0(ScaleTypeOptions.SCALE_TYPE_DEFAULT).withSelectable(true));
        arrayList.add(new c0(ScaleTypeOptions.SCALE_TYPE_AUTO_FIT).g(f10).withSelectable(true));
        arrayList.add(new c0(ScaleTypeOptions.SCALE_TYPE_FULL_PAGE_CROP).withSelectable(true));
        arrayList.add(new c0(ScaleTypeOptions.SCALE_TYPE_STRETCH).withSelectable(true));
        arrayList.add(new c0(ScaleTypeOptions.SCALE_TYPE_SMALL_SIZE).withSelectable(true));
        return arrayList;
    }

    public ArrayList<com.mikepenz.fastadapter.items.a> b() {
        boolean f10 = t0.f();
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList = new ArrayList<>();
        m withSelectable = new m("").withSelectable(false);
        this.f48394b = withSelectable;
        arrayList.add(withSelectable);
        arrayList.add(new com.cv.lufick.common.model.m());
        arrayList.add(new j(ScannerOptions.SHARE).withSelectable(false));
        arrayList.add(new j(ScannerOptions.SAVE).withSelectable(false));
        arrayList.add(new j(ScannerOptions.COMPRESS));
        arrayList.add(new j(ScannerOptions.WATERMARK));
        arrayList.add(new j(ScannerOptions.FIT_TYPE).g(f10));
        arrayList.add(new j(ScannerOptions.SIZE).withSelectable(false));
        arrayList.add(new j(ScannerOptions.ORIENTATION).withSelectable(false));
        arrayList.add(new j(ScannerOptions.PRINT).withSelectable(false));
        arrayList.add(new j(ScannerOptions.MORE).withSelectable(false));
        return arrayList;
    }

    public void e() {
        View inflate = LayoutInflater.from(this.f48393a).inflate(R.layout.resize_width_height_layout, (ViewGroup) null);
        EditText editText = (EditText) inflate.findViewById(R.id.input_width);
        EditText editText2 = (EditText) inflate.findViewById(R.id.input_height);
        EditText editText3 = (EditText) inflate.findViewById(R.id.input_dpi);
        CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.checkbox);
        m8.a aVar = this.f48393a.f15096b;
        if (f(aVar.f())) {
            editText.setText(String.valueOf(aVar.f()));
        }
        if (f(aVar.c())) {
            editText2.setText(String.valueOf(aVar.c()));
        }
        if (f(aVar.b())) {
            editText3.setText(String.valueOf(aVar.b()));
        }
        checkBox.setChecked(this.f48393a.f15103i.e());
        new MaterialDialog.e(this.f48393a).S(R.string.set_max_width_height).o(inflate, false).L(R.string.f11025ok).c(false).K(new b(editText, editText2, editText3, aVar, checkBox)).E(R.string.cancel).I(new a()).P();
    }

    public boolean f(int i10) {
        if (i10 > 0 && i10 < Integer.MAX_VALUE) {
            return true;
        }
        return false;
    }
}

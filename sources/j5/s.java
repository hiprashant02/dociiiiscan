package j5;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.newocr.AFTER_OCR_ACTION;
import com.cv.docscanner.newocr.OcrActivity;
import com.cv.lufick.common.db.LocalDatabase;
import com.cv.lufick.common.enums.COLUMN_OCR_MODE;
import com.cv.lufick.common.enums.OCREngine;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.o4;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.u4;
import com.cv.lufick.common.helper.w2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.common.helper.z3;
import g5.r7;
import g5.s7;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
/* compiled from: OcrActivityHelper.java */
/* loaded from: classes2.dex */
public class s {

    /* renamed from: b */
    private static String f46961b = "ocrtext";

    /* renamed from: c */
    public static COLUMN_OCR_MODE f46962c = COLUMN_OCR_MODE.SINGLE_COLUMN;

    /* renamed from: a */
    OcrActivity f46963a;

    /* compiled from: OcrActivityHelper.java */
    /* loaded from: classes2.dex */
    public class a implements s7 {
        a() {
            s.this = r1;
        }

        @Override // g5.s7
        public void onSuccess(String str) {
            Toast.makeText(s.this.f46963a, str, 1).show();
        }
    }

    public s(OcrActivity ocrActivity) {
        this.f46963a = ocrActivity;
    }

    public /* synthetic */ void A(ArrayList arrayList, ArrayList arrayList2, AFTER_OCR_ACTION after_ocr_action, MaterialDialog materialDialog, DialogAction dialogAction) {
        n(arrayList, arrayList2, after_ocr_action);
        materialDialog.dismiss();
    }

    private void E(ArrayList<com.cv.lufick.common.model.p> arrayList, AFTER_OCR_ACTION after_ocr_action) {
        String str = "";
        int i10 = 0;
        while (i10 < arrayList.size()) {
            String T0 = LocalDatabase.I0().T0(arrayList.get(i10).B(), "image_ocr_text");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Page ");
            i10++;
            sb2.append(i10);
            String n10 = arrayList.get(i10).n(sb2.toString());
            if (TextUtils.isEmpty(T0)) {
                str = str + n10 + "\n\n\n";
            } else {
                str = str + n10 + "\n" + T0 + "\n\n";
            }
        }
        if (after_ocr_action == AFTER_OCR_ACTION.SAVE) {
            try {
                File file = new File(x3.i(com.cv.lufick.common.helper.c.d()), f46961b);
                if (!file.exists()) {
                    file.mkdir();
                }
                G(file, "OcrText_" + System.currentTimeMillis() + ".txt", str);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        } else if (after_ocr_action == AFTER_OCR_ACTION.COPY) {
            m(str);
        }
    }

    private void G(File file, String str, String str2) {
        FileOutputStream fileOutputStream;
        File file2 = new File(file, str);
        try {
            fileOutputStream = new FileOutputStream(file + File.separator + str);
        } catch (FileNotFoundException e10) {
            e10.printStackTrace();
            fileOutputStream = null;
        }
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream);
        N(q3.e(R.string.saved_successfully), file2.getPath());
        try {
            try {
                outputStreamWriter.append((CharSequence) str2);
            } finally {
                w4.q(outputStreamWriter);
                w4.q(fileOutputStream);
            }
        } catch (Exception e11) {
            o6.a.h(e11);
        }
    }

    private void H(String str, String str2) {
        try {
            File file = new File(x3.i(com.cv.lufick.common.helper.c.d()), f46961b);
            if (!file.exists()) {
                file.mkdir();
            }
            File[] listFiles = new File(String.valueOf(file)).listFiles();
            boolean z10 = false;
            if (listFiles.length > 0) {
                boolean z11 = false;
                for (int i10 = 0; i10 < listFiles.length; i10++) {
                    if (listFiles[i10].isFile()) {
                        String name = listFiles[i10].getName();
                        String substring = name.substring(0, name.indexOf("."));
                        if (substring.contains("_")) {
                            String substring2 = substring.substring(0, substring.indexOf("_"));
                            String substring3 = substring.substring(substring.indexOf("_") + 1);
                            if (substring2.equals(str2)) {
                                String str3 = str2 + "_" + (Integer.parseInt(substring3) + 1) + ".txt";
                                File file2 = new File(file, name);
                                File file3 = new File(file, str3);
                                if (file2.renameTo(file3)) {
                                    N(q3.e(R.string.saved_successfully), file3.getPath());
                                }
                                z11 = true;
                            }
                        }
                    }
                }
                z10 = z11;
            }
            if (!z10) {
                G(file, str2 + "_1.txt", str);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void K(com.cv.lufick.common.model.p pVar) {
        int i10;
        ArrayList arrayList = new ArrayList();
        arrayList.add(q3.e(R.string.single_column_ocr));
        arrayList.add(q3.e(R.string.two_column_ocr));
        if (f46962c == COLUMN_OCR_MODE.SINGLE_COLUMN) {
            i10 = 0;
        } else {
            i10 = 1;
        }
        new MaterialDialog.e(this.f46963a).S(R.string.select_ocr_mode).y(arrayList).C(i10, new g(this, pVar)).L(R.string.select).P();
    }

    private void N(String str, String str2) {
        new MaterialDialog.e(this.f46963a).T(str).m(str2).L(R.string.copy_path).K(new j(this, str2)).E(R.string.close).I(new k()).G(R.string.open_file).J(new l(this, str2)).P();
    }

    private void O(ArrayList<com.cv.lufick.common.model.p> arrayList, ArrayList<com.cv.lufick.common.model.p> arrayList2, AFTER_OCR_ACTION after_ocr_action) {
        try {
            new MaterialDialog.e(this.f46963a).m(q3.e(R.string.multiple_ocr_not_found)).L(R.string.f11025ok).K(new m(this, arrayList, arrayList2, after_ocr_action)).E(R.string.cancel).I(new n()).P();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void P(String str, com.cv.lufick.common.model.p pVar) {
        LocalDatabase.I0().x1(str, pVar);
        Toast.makeText(com.cv.lufick.common.helper.c.d(), q3.e(R.string.ocr_text_updated), 0).show();
    }

    public static /* synthetic */ Integer q(k3 k3Var, ArrayList arrayList) {
        k3Var.a(arrayList.size());
        int i10 = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            k3Var.b(1, q3.e(R.string.recognizing_text), true);
            try {
                w2.k((com.cv.lufick.common.model.p) arrayList.get(i11), z3.d(((com.cv.lufick.common.model.p) arrayList.get(i11)).Q().getPath(), f46962c, OCREngine.ALL), true);
            } catch (Throwable th2) {
                Log.e(OcrActivity.class.getSimpleName(), "Error:", th2);
                i10++;
            }
        }
        return Integer.valueOf(i10);
    }

    public /* synthetic */ Object r(k3 k3Var, ArrayList arrayList, AFTER_OCR_ACTION after_ocr_action, ArrayList arrayList2, m2.e eVar) {
        k3Var.e();
        int intValue = ((Integer) eVar.j()).intValue();
        if (!eVar.m()) {
            if (intValue > 0) {
                Toast.makeText(com.cv.lufick.common.helper.c.d(), q3.e(R.string.ocr_issues_on_some_image), 0).show();
                E(arrayList, after_ocr_action);
                return null;
            } else if (intValue == arrayList2.size()) {
                Toast.makeText(com.cv.lufick.common.helper.c.d(), q3.e(R.string.unable_to_process_request), 0).show();
                return null;
            } else {
                E(arrayList, after_ocr_action);
                return null;
            }
        }
        return null;
    }

    public /* synthetic */ boolean s(com.cv.lufick.common.model.p pVar, MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
        if (i10 == 0) {
            f46962c = COLUMN_OCR_MODE.SINGLE_COLUMN;
        } else {
            f46962c = COLUMN_OCR_MODE.TWO_COLUMN;
        }
        F(pVar);
        return true;
    }

    public static /* synthetic */ void t(u4 u4Var, MaterialDialog materialDialog, DialogAction dialogAction) {
        u4Var.k("OCR_CHOICE", !materialDialog.s());
    }

    public /* synthetic */ void u(MaterialDialog materialDialog, DialogAction dialogAction) {
        materialDialog.dismiss();
        this.f46963a.finish();
    }

    public /* synthetic */ boolean v(u4 u4Var, com.cv.lufick.common.model.p pVar, MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
        try {
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
        if (i10 == 0) {
            u4Var.o("OCR_LAST_CHOICE", "FULL_SCAN");
            this.f46963a.a0(pVar, "FULL_SCAN");
        } else {
            if (i10 == 1) {
                u4Var.o("OCR_LAST_CHOICE", "SELECTED_SCAN");
                this.f46963a.a0(pVar, "SELECTED_SCAN");
            }
            return true;
        }
        return true;
    }

    public /* synthetic */ void w(MaterialDialog materialDialog, DialogAction dialogAction) {
        L();
        materialDialog.dismiss();
    }

    public /* synthetic */ void x(String str, MaterialDialog materialDialog, DialogAction dialogAction) {
        m(str);
        materialDialog.dismiss();
    }

    public /* synthetic */ void z(String str, MaterialDialog materialDialog, DialogAction dialogAction) {
        try {
            o4.j(str, this.f46963a);
            materialDialog.dismiss();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void C(ArrayList<com.cv.lufick.common.model.p> arrayList, AFTER_OCR_ACTION after_ocr_action) {
        ArrayList<com.cv.lufick.common.model.p> arrayList2 = new ArrayList<>();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (TextUtils.isEmpty(LocalDatabase.I0().T0(arrayList.get(i10).B(), "image_ocr_text"))) {
                arrayList2.add(arrayList.get(i10));
            }
        }
        if (arrayList2.size() > 0) {
            O(arrayList, arrayList2, after_ocr_action);
        } else {
            E(arrayList, after_ocr_action);
        }
    }

    public void D(int i10, String str, String str2, ArrayList<com.cv.lufick.common.model.p> arrayList, com.cv.lufick.common.model.p pVar) {
        switch (i10) {
            case R.id.change_langauge /* 2131362283 */:
                L();
                this.f46963a.f12238a.setDrawRect(null);
                this.f46963a.f12238a.invalidate();
                return;
            case R.id.change_scan_area /* 2131362287 */:
                try {
                    this.f46963a.a0(pVar, "SELECTED_SCAN");
                    return;
                } catch (Throwable th2) {
                    o6.a.h(th2);
                    return;
                }
            case R.id.copy /* 2131362421 */:
            case R.id.menu_copy /* 2131363329 */:
                m(String.valueOf(str2));
                w4.j1("OCR Activity Copy");
                return;
            case R.id.copy_multiple /* 2131362425 */:
                C(arrayList, AFTER_OCR_ACTION.COPY);
                w4.j1("OCR Activity For Multiple Copy");
                return;
            case R.id.export /* 2131362704 */:
                H(str2, str);
                w4.j1("OCR Activity Export");
                return;
            case R.id.export_multiple /* 2131362705 */:
                C(arrayList, AFTER_OCR_ACTION.SAVE);
                w4.j1("OCR Activity For Multiple Export");
                return;
            case R.id.re_scan /* 2131363820 */:
            case R.id.re_scan_out /* 2131363821 */:
                F(pVar);
                return;
            case R.id.save /* 2131363994 */:
                P(str2, pVar);
                return;
            case R.id.share /* 2131364116 */:
                J(String.valueOf(str2));
                return;
            case R.id.translate /* 2131364493 */:
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                I(String.valueOf(str2));
                return;
            case R.id.two_column_ocr /* 2131364518 */:
                K(pVar);
                return;
            default:
                return;
        }
    }

    public void F(com.cv.lufick.common.model.p pVar) {
        if ((this.f46963a.f12238a.getDrawable() instanceof BitmapDrawable) && this.f46963a.f12238a.getDrawable() != null) {
            Bitmap bitmap = ((BitmapDrawable) this.f46963a.f12238a.getDrawable()).getBitmap();
            if (bitmap != null && !bitmap.isRecycled()) {
                this.f46963a.T(bitmap, pVar);
                return;
            }
            return;
        }
        this.f46963a.a0(pVar, "FULL_SCAN");
    }

    public void I(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        try {
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.setPackage("com.google.android.apps.translate");
                intent.putExtra("android.intent.extra.TEXT", sb2.toString());
                intent.setFlags(268435456);
                this.f46963a.startActivity(intent);
            } catch (Exception unused) {
                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("https://translate.google.com/#auto/en/" + sb2.toString()));
                intent2.setFlags(268435456);
                this.f46963a.startActivity(intent2);
            }
        } catch (Exception unused2) {
        }
    }

    public void J(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        this.f46963a.startActivity(Intent.createChooser(intent, "OCR Text"));
    }

    public void L() {
        r7.a(this.f46963a, new a());
    }

    public void M(com.cv.lufick.common.model.p pVar) {
        u4 f10 = com.cv.lufick.common.helper.c.d().f();
        MaterialDialog.e f11 = new MaterialDialog.e(this.f46963a).S(R.string.ocr).f(false);
        f11.m(q3.e(R.string.selected_langauge) + " : " + f10.j("CURRENT_OCR_LANGUAGE", "English")).y(o()).C(p(), new q(this, f10, pVar)).L(R.string.select).F(q3.e(R.string.change_langauge)).I(new r(this)).K(new h(f10)).G(R.string.back).J(new i(this)).i(R.string.remember_my_mychoice, false, null).P();
    }

    public void m(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ((ClipboardManager) this.f46963a.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("TextScanner", str));
            Toast.makeText(this.f46963a, q3.e(R.string.text_copied_to_clipboard), 1).show();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void n(ArrayList<com.cv.lufick.common.model.p> arrayList, ArrayList<com.cv.lufick.common.model.p> arrayList2, AFTER_OCR_ACTION after_ocr_action) {
        k3 j10 = new k3(this.f46963a).j();
        m2.e.d(new o(j10, arrayList2)).g(new p(this, j10, arrayList, after_ocr_action, arrayList2), m2.e.f48664k);
    }

    public ArrayList<String> o() {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(q3.e(R.string.recognize_ful_page));
        arrayList.add(q3.e(R.string.select_an_area));
        return arrayList;
    }

    public int p() {
        u4 f10 = com.cv.lufick.common.helper.c.d().f();
        if (f10.j("OCR_LAST_CHOICE", "").equals("FULL_SCAN") || !f10.j("OCR_LAST_CHOICE", "").equals("SELECTED_SCAN")) {
            return 0;
        }
        return 1;
    }
}

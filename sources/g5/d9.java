package g5;

import android.app.Activity;
import android.app.ActivityManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.widget.Toast;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.model.SuccessInfoModel;
import com.cv.lufick.common.exceptions.DSException;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.shockwave.pdfium.PdfDocument;
import com.shockwave.pdfium.PdfiumCore;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: ShareAsLongImageHelper.java */
/* loaded from: classes2.dex */
public class d9 {

    /* renamed from: a */
    Activity f42977a;

    /* renamed from: b */
    ArrayList<File> f42978b;

    /* renamed from: e */
    int f42981e;

    /* renamed from: h */
    public String f42984h;

    /* renamed from: c */
    boolean f42979c = false;

    /* renamed from: d */
    boolean f42980d = false;

    /* renamed from: f */
    int f42982f = 0;

    /* renamed from: g */
    int f42983g = 0;

    public d9(Activity activity, ArrayList<File> arrayList) {
        this.f42981e = 1500;
        this.f42977a = activity;
        this.f42978b = arrayList;
        if (arrayList.size() > 20) {
            this.f42981e = 1000;
        }
    }

    private int j(Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888) {
            return 4;
        }
        if (config == Bitmap.Config.RGB_565 || config == Bitmap.Config.ARGB_4444) {
            return 2;
        }
        Bitmap.Config config2 = Bitmap.Config.ALPHA_8;
        return 1;
    }

    public /* synthetic */ File l(boolean z10) {
        k();
        if (!z10) {
            f();
        }
        return g(this.f42984h);
    }

    public /* synthetic */ Object m(com.cv.lufick.common.helper.k3 k3Var, m2.e eVar) {
        if (k3Var != null) {
            k3Var.e();
        }
        if (!eVar.m()) {
            File file = (File) eVar.j();
            if (!file.exists()) {
                Toast.makeText(this.f42977a, (int) R.string.file_not_found, 0).show();
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(file);
            SuccessInfoModel successInfoModel = new SuccessInfoModel(com.cv.lufick.common.helper.q3.e(R.string.shared_successfully));
            successInfoModel.setFileName(file.getName());
            com.cv.lufick.common.helper.o4.o(this.f42977a, arrayList, file.getName(), successInfoModel);
            return null;
        } else if (eVar.i() != null) {
            if (eVar.i() instanceof DSException.LongImageCreateLimitException) {
                q(eVar.i().getMessage());
                return null;
            }
            Toast.makeText(this.f42977a, o6.a.h(eVar.i()), 0).show();
            return null;
        } else {
            return null;
        }
    }

    public /* synthetic */ Object n() {
        com.cv.lufick.common.helper.c d10 = com.cv.lufick.common.helper.c.d();
        Toast.makeText(d10, "Total " + this.f42983g + " no of pages will be created", 1).show();
        return null;
    }

    public /* synthetic */ void o(MaterialDialog materialDialog, DialogAction dialogAction) {
        materialDialog.dismiss();
        i(true);
    }

    private void q(String str) {
        new MaterialDialog.e(this.f42977a).m(str).f(false).M(com.cv.lufick.common.helper.q3.e(R.string.continu)).K(new a9(this)).E(R.string.cancel).I(new b9()).P();
    }

    private File r(Bitmap bitmap, String str) {
        FileOutputStream fileOutputStream;
        String y02 = com.cv.lufick.common.helper.w4.y0(str);
        if (!TextUtils.isEmpty(this.f42984h)) {
            y02 = this.f42984h;
        }
        File file = new File(com.cv.lufick.common.helper.x3.j(this.f42977a));
        File file2 = new File(file.getPath() + File.separator + y02 + ".jpg");
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file2);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
            fileOutputStream.flush();
            com.cv.lufick.common.helper.w4.q(fileOutputStream);
            return file2;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            com.cv.lufick.common.helper.w4.q(fileOutputStream2);
            throw th;
        }
    }

    public void f() {
        if (!this.f42980d) {
            return;
        }
        throw new DSException.LongImageCreateLimitException(com.cv.lufick.common.helper.q3.e(R.string.caution) + "\n" + com.cv.lufick.common.helper.q3.e(R.string.insufficient_ram_detected) + TokenAuthenticationScheme.SCHEME_DELIMITER + this.f42983g + TokenAuthenticationScheme.SCHEME_DELIMITER + com.cv.lufick.common.helper.q3.e(R.string.files));
    }

    public File g(String str) {
        try {
            try {
                k();
                Canvas canvas = new Canvas();
                Bitmap createBitmap = Bitmap.createBitmap(this.f42981e, this.f42982f, Bitmap.Config.RGB_565);
                canvas.setBitmap(createBitmap);
                canvas.drawColor(-1);
                Paint paint = new Paint();
                float f10 = 0.0f;
                for (int i10 = 0; i10 < this.f42983g; i10++) {
                    Bitmap c10 = com.cv.lufick.common.helper.q1.c(this.f42978b.get(i10).getPath(), this.f42981e, false, true);
                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(c10, this.f42981e, Math.round(this.f42981e / (c10.getWidth() / c10.getHeight())), false);
                    canvas.drawBitmap(createScaledBitmap, 0.0f, f10, paint);
                    f10 += createScaledBitmap.getHeight();
                    com.cv.lufick.common.helper.e0.T(createScaledBitmap);
                    com.cv.lufick.common.helper.e0.T(c10);
                }
                File r10 = r(createBitmap, str);
                com.cv.lufick.common.helper.e0.T(createBitmap);
                return r10;
            } catch (Exception e10) {
                throw e10;
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0124: INVOKE  (r12 I:java.io.Closeable) type: STATIC call: com.cv.lufick.common.helper.w4.q(java.io.Closeable):void, block:B:137:0x0121 */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0121: INVOKE  (r11v0 ?? I:com.shockwave.pdfium.PdfiumCore), (r13 I:com.shockwave.pdfium.PdfDocument) type: STATIC call: com.cv.lufick.common.helper.w4.p(com.shockwave.pdfium.PdfiumCore, com.shockwave.pdfium.PdfDocument):void, block:B:137:0x0121 */
    public File h(File file, String str) {
        PdfDocument p10;
        Closeable q10;
        int i10;
        Bitmap bitmap;
        int pageHeightPoint;
        Bitmap createBitmap;
        float f10;
        int i11;
        Paint paint;
        int i12;
        PdfiumCore pdfiumCore = new PdfiumCore(com.cv.lufick.common.helper.c.d());
        try {
            try {
                ParcelFileDescriptor open = ParcelFileDescriptor.open(file, 268435456);
                try {
                    PdfDocument newDocument = pdfiumCore.newDocument(open);
                    try {
                        int pageCount = pdfiumCore.getPageCount(newDocument);
                        int i13 = 0;
                        int i14 = 0;
                        int i15 = 0;
                        while (true) {
                            i10 = IronSourceConstants.RV_OPERATIONAL_LOAD_AD;
                            if (i13 >= pageCount) {
                                break;
                            }
                            pdfiumCore.openPage(newDocument, i13);
                            int pageHeightPoint2 = ((pdfiumCore.getPageHeightPoint(newDocument, i13) * IronSourceConstants.RV_OPERATIONAL_LOAD_AD) / pdfiumCore.getPageWidthPoint(newDocument, i13)) + i14;
                            if (pageHeightPoint2 > 50000) {
                                this.f42980d = true;
                                this.f42983g = i15;
                                m2.e.b(new c9(this), m2.e.f48664k);
                                break;
                            }
                            i15++;
                            i13++;
                            i14 = pageHeightPoint2;
                        }
                        Canvas canvas = new Canvas();
                        Bitmap createBitmap2 = Bitmap.createBitmap(IronSourceConstants.RV_OPERATIONAL_LOAD_AD, i14, Bitmap.Config.RGB_565);
                        try {
                            canvas.setBitmap(createBitmap2);
                            canvas.drawColor(-1);
                            Paint paint2 = new Paint();
                            float f11 = 0.0f;
                            int i16 = 0;
                            while (i16 < i15) {
                                try {
                                    pdfiumCore.openPage(newDocument, i16);
                                    pageHeightPoint = (pdfiumCore.getPageHeightPoint(newDocument, i16) * i10) / pdfiumCore.getPageWidthPoint(newDocument, i16);
                                    createBitmap = Bitmap.createBitmap(i10, pageHeightPoint, Bitmap.Config.RGB_565);
                                    f10 = f11;
                                    i11 = i16;
                                    paint = paint2;
                                    bitmap = createBitmap2;
                                    i12 = i10;
                                } catch (Exception e10) {
                                    e = e10;
                                    bitmap = createBitmap2;
                                } catch (Throwable th2) {
                                    th = th2;
                                    bitmap = createBitmap2;
                                }
                                try {
                                    pdfiumCore.renderPageBitmap(newDocument, createBitmap, i16, 0, 0, IronSourceConstants.RV_OPERATIONAL_LOAD_AD, pageHeightPoint, true);
                                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, i12, Math.round(i12 / (createBitmap.getWidth() / createBitmap.getHeight())), false);
                                    canvas.drawBitmap(createScaledBitmap, 0.0f, f10, paint);
                                    float height = f10 + createScaledBitmap.getHeight();
                                    com.cv.lufick.common.helper.e0.T(createScaledBitmap);
                                    com.cv.lufick.common.helper.e0.T(createBitmap);
                                    paint2 = paint;
                                    f11 = height;
                                    i10 = i12;
                                    createBitmap2 = bitmap;
                                    i16 = i11 + 1;
                                } catch (Exception e11) {
                                    e = e11;
                                    throw e;
                                } catch (Throwable th3) {
                                    th = th3;
                                    throw o6.a.l(th);
                                }
                            }
                            Bitmap bitmap2 = createBitmap2;
                            File r10 = r(bitmap2, str);
                            if (bitmap2 != null) {
                                com.cv.lufick.common.helper.e0.T(bitmap2);
                            }
                            com.cv.lufick.common.helper.w4.p(pdfiumCore, newDocument);
                            com.cv.lufick.common.helper.w4.q(open);
                            return r10;
                        } catch (Exception e12) {
                            throw e12;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Exception e13) {
                        throw e13;
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Exception e14) {
                    throw e14;
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                if (0 != 0) {
                    com.cv.lufick.common.helper.e0.T(null);
                }
                com.cv.lufick.common.helper.w4.p(pdfiumCore, p10);
                com.cv.lufick.common.helper.w4.q(q10);
                throw th7;
            }
        } catch (Exception e15) {
            throw e15;
        } catch (Throwable th8) {
            th = th8;
        }
    }

    public void i(boolean z10) {
        if (!com.cv.lufick.common.helper.w4.V0()) {
            com.cv.lufick.common.helper.x0.o(this.f42977a, null);
            return;
        }
        m2.e.d(new y8(this, z10)).g(new z8(this, new com.cv.lufick.common.helper.k3(this.f42977a).j()), m2.e.f48664k);
    }

    public void k() {
        if (this.f42979c) {
            return;
        }
        this.f42982f = 0;
        this.f42983g = 0;
        ((ActivityManager) com.cv.lufick.common.helper.c.d().getSystemService("activity")).getMemoryInfo(new ActivityManager.MemoryInfo());
        Iterator<File> it2 = this.f42978b.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            String path = it2.next().getPath();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(path, options);
            int round = Math.round(this.f42981e / (options.outWidth / options.outHeight));
            j(options.inPreferredConfig);
            int i10 = this.f42982f;
            if (i10 > 50000) {
                this.f42980d = true;
                break;
            } else {
                this.f42982f = i10 + round;
                this.f42983g++;
            }
        }
        this.f42979c = true;
    }
}

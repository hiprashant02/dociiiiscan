package com.cv.docscanner.conversion;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.p4;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import com.google.api.client.util.IOUtils;
import g5.a8;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import m2.e;
import y4.n;
import y4.p;
import y4.q;
import y4.r;
import y4.s;
import y4.t;
/* loaded from: classes2.dex */
public class PDFConversionActivity extends com.cv.lufick.common.activity.b {

    /* renamed from: a */
    Activity f12057a;

    /* renamed from: b */
    Toolbar f12058b;

    /* renamed from: c */
    RecyclerView f12059c;

    /* renamed from: d */
    ug.a<com.mikepenz.fastadapter.items.a> f12060d;

    /* renamed from: e */
    ConversionEnum f12061e = ConversionEnum.PDF_TO_DOCX;

    /* loaded from: classes2.dex */
    public class a extends GridLayoutManager.c {

        /* renamed from: e */
        final /* synthetic */ GridLayoutManager f12062e;

        a(GridLayoutManager gridLayoutManager) {
            PDFConversionActivity.this = r1;
            this.f12062e = gridLayoutManager;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int f(int i10) {
            try {
                if (PDFConversionActivity.this.f12060d.getItemViewType(i10) == 123421) {
                    return this.f12062e.g3();
                }
                if (!(PDFConversionActivity.this.f12060d.G0(i10) instanceof p4)) {
                    return 1;
                }
                return this.f12062e.g3();
            } catch (Exception e10) {
                o6.a.h(e10);
                return 1;
            }
        }
    }

    private ArrayList<com.mikepenz.fastadapter.items.a> Q() {
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList = new ArrayList<>();
        arrayList.add(new y4.a());
        arrayList.add(new t("Format conversion"));
        arrayList.add(new b(ConversionEnum.PDF_TO_DOCX, R.color.light_blue_500));
        arrayList.add(new b(ConversionEnum.PDF_TO_DOC, R.color.blue_500));
        arrayList.add(new b(ConversionEnum.PDF_TO_PPTX, R.color.orange_500));
        arrayList.add(new b(ConversionEnum.PDF_TO_XLSX, R.color.green_500));
        arrayList.add(new b(ConversionEnum.PDF_TO_HTML, R.color.cyan_500));
        arrayList.add(new b(ConversionEnum.PDF_TO_ODT, R.color.light_green_500));
        arrayList.add(new t("Other process"));
        arrayList.add(new b(ConversionEnum.DOCX_TO_PDF, R.color.green_500));
        arrayList.add(new b(ConversionEnum.DOC_TO_PDF, R.color.blue_500));
        arrayList.add(new b(ConversionEnum.PPTX_TO_PDF, R.color.orange_500));
        arrayList.add(new b(ConversionEnum.XLSX_TO_PDF, R.color.cyan_500));
        return arrayList;
    }

    private void S() {
        this.f12057a = this;
        this.f12059c = (RecyclerView) findViewById(R.id.recycler_view);
        this.f12058b = (Toolbar) findViewById(R.id.toolbar);
        this.f12060d = new ug.a<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.io.Closeable] */
    public /* synthetic */ File T(String str, Uri uri) {
        Throwable th2;
        try {
            try {
                String a02 = w4.a0(str);
                if (!TextUtils.isEmpty(a02)) {
                    File file = new File(x3.j(this.f12057a), w4.I0() + a02);
                    str = this.f12057a.getContentResolver().openInputStream(uri);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            IOUtils.copy(str, fileOutputStream);
                            w4.q(fileOutputStream);
                            if (file.length() != 0) {
                                w4.q(fileOutputStream);
                                w4.q(str);
                                return file;
                            }
                            throw new DSException("Unable to copy file into app.", true);
                        } catch (Exception e10) {
                            throw e10;
                        }
                    } catch (Exception e11) {
                        throw e11;
                    } catch (Throwable th3) {
                        th2 = th3;
                        uri = 0;
                        w4.q(uri);
                        w4.q(str);
                        throw th2;
                    }
                }
                throw new DSException("File extension not found", true);
            } catch (Throwable th4) {
                th2 = th4;
            }
        } catch (Exception e12) {
            throw e12;
        } catch (Throwable th5) {
            uri = 0;
            th2 = th5;
            str = 0;
        }
    }

    public /* synthetic */ Object U(k3 k3Var, String str, e eVar) {
        k3Var.e();
        if (eVar.m()) {
            Toast.makeText(this.f12057a, o6.a.h(eVar.i()), 1).show();
            return null;
        }
        Intent intent = new Intent(this.f12057a, DocConvertActivity.class);
        intent.putExtra("CONVERSION_FILE_NAME", str);
        intent.putExtra("CONVERSION_FILE_PATH", ((File) eVar.j()).getPath());
        intent.putExtra("CONVERSION_TYPE", this.f12061e.name());
        startActivity(intent);
        return null;
    }

    public /* synthetic */ boolean V(View view, sg.c cVar, com.mikepenz.fastadapter.items.a aVar, int i10) {
        if (aVar instanceof b) {
            W((ConversionEnum) ((b) aVar).f12070a);
            return false;
        } else if (aVar instanceof y4.a) {
            startActivity(new Intent(this.f12057a, ConversionListActivity.class));
            return false;
        } else {
            return false;
        }
    }

    private void W(ConversionEnum conversionEnum) {
        this.f12061e = conversionEnum;
        n.d(this.f12057a, conversionEnum.name(), false, null);
    }

    private void X() {
        this.f12060d.C0(Q());
        this.f12059c.setAdapter(this.f12060d);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f12057a, R());
        gridLayoutManager.o3(new a(gridLayoutManager));
        this.f12059c.setLayoutManager(gridLayoutManager);
        this.f12060d.q0(new q(this));
    }

    private void Y() {
        try {
            this.f12058b.setTitle(q3.e(R.string.tools));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public /* synthetic */ void lambda$setToolbar$0(View view) {
        finish();
    }

    private void setToolbar() {
        this.f12058b.setTitle("");
        setSupportActionBar(this.f12058b);
        if (getSupportActionBar() != null) {
            getSupportActionBar().s(true);
            Y();
            this.f12058b.setNavigationOnClickListener(new p(this));
        }
    }

    public int R() {
        int i10;
        try {
            i10 = h6.a.n(sh.a.f(this.f12057a)) / 190;
        } catch (Exception e10) {
            o6.a.h(e10);
            i10 = 0;
        }
        return Math.max(i10, 4);
    }

    @Override // androidx.fragment.app.j, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        Uri data;
        super.onActivityResult(i10, i11, intent);
        if (i11 == -1 && i10 == 80 && intent != null && (data = intent.getData()) != null) {
            String c10 = a8.c(data, this.f12057a, true);
            e.d(new r(this, c10, data)).g(new s(this, new k3(this.f12057a).j(), c10), e.f48664k);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_pdfconversion);
        S();
        setToolbar();
        X();
    }
}

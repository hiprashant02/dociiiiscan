package com.cv.docscanner.conversion;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import at.grabner.circleprogress.CircleProgressView;
import com.android.volley.VolleyError;
import com.android.volley.f;
import com.cv.docscanner.R;
import com.cv.docscanner.conversion.c;
import com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import com.google.android.material.card.MaterialCardView;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import u2.n;
import y4.h;
import y4.i;
import y4.j;
import y4.k;
import y4.o;
/* loaded from: classes2.dex */
public class DocConvertActivity extends com.cv.lufick.common.activity.b {

    /* renamed from: a */
    CircleProgressView f12037a;

    /* renamed from: b */
    TextView f12038b;

    /* renamed from: c */
    TextView f12039c;

    /* renamed from: d */
    MaterialCardView f12040d;

    /* renamed from: e */
    Activity f12041e;

    /* renamed from: f */
    String f12042f;

    /* renamed from: g */
    com.android.volley.e f12043g;

    /* renamed from: h */
    String f12044h = "https://31.220.6.19/docs_convert/docs_convert/";

    /* renamed from: i */
    String f12045i = this.f12044h + "download_api.php";

    /* renamed from: j */
    String f12046j = this.f12044h + "upload_api.php";

    /* renamed from: k */
    String f12047k = "";

    /* renamed from: l */
    String f12048l = "";

    /* renamed from: m */
    ConversionEnum f12049m = ConversionEnum.PDF_TO_DOCX;

    /* loaded from: classes2.dex */
    public class a extends com.cv.docscanner.conversion.c {

        /* renamed from: w */
        final /* synthetic */ byte[] f12050w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i10, String str, f.b bVar, f.a aVar, byte[] bArr) {
            super(i10, str, bVar, aVar);
            DocConvertActivity.this = r1;
            this.f12050w = bArr;
        }

        @Override // com.cv.docscanner.conversion.c
        protected Map<String, c.a> T() {
            HashMap hashMap = new HashMap();
            hashMap.put("name", new c.a("MyUploadFile", this.f12050w));
            return hashMap;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.android.volley.Request
        public Map<String, String> p() {
            HashMap hashMap = new HashMap();
            hashMap.put("file_conversion_type", DocConvertActivity.this.f12049m.name());
            return hashMap;
        }
    }

    /* loaded from: classes2.dex */
    public class b implements f.b<String> {
        b() {
            DocConvertActivity.this = r1;
        }

        @Override // com.android.volley.f.b
        /* renamed from: b */
        public void a(String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.getInt("status") != 101) {
                    DocConvertActivity.this.Z(jSONObject.getString("message"));
                } else {
                    DocConvertActivity.this.f12047k = jSONObject.getString("path_url");
                    e eVar = new e();
                    eVar.execute(DocConvertActivity.this.f12044h + DocConvertActivity.this.f12047k);
                }
            } catch (JSONException e10) {
                DocConvertActivity.this.Z(e10.getMessage());
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c implements f.a {
        c() {
            DocConvertActivity.this = r1;
        }

        @Override // com.android.volley.f.a
        public void b(VolleyError volleyError) {
            DocConvertActivity.this.Z(volleyError.getMessage());
        }
    }

    /* loaded from: classes2.dex */
    public class d extends n {

        /* renamed from: s */
        final /* synthetic */ String f12054s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i10, String str, f.b bVar, f.a aVar, String str2) {
            super(i10, str, bVar, aVar);
            DocConvertActivity.this = r1;
            this.f12054s = str2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.android.volley.Request
        public Map<String, String> p() {
            HashMap hashMap = new HashMap();
            hashMap.put("upload_id", this.f12054s);
            return hashMap;
        }
    }

    /* loaded from: classes2.dex */
    public class e extends AsyncTask<String, String, String> {
        e() {
            DocConvertActivity.this = r1;
        }

        @Override // android.os.AsyncTask
        /* renamed from: a */
        public String doInBackground(String... strArr) {
            File n10 = x3.n(DocConvertActivity.this.f12041e);
            String b10 = org.apache.commons.io.a.b(DocConvertActivity.this.f12047k);
            File file = new File(n10, new File(w4.d0(DocConvertActivity.this.f12042f)).getName() + "." + b10);
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new URL(strArr[0]).openStream());
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = bufferedInputStream.read(bArr, 0, 1024);
                    if (read == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
                fileOutputStream.close();
                bufferedInputStream.close();
            } catch (Exception e10) {
                Log.e("conversion_error", e10.getMessage());
            }
            return file.getPath();
        }

        @Override // android.os.AsyncTask
        /* renamed from: b */
        public void onPostExecute(String str) {
            DocConvertActivity.this.a0(false, q3.e(R.string.file_converted_successfully), "Conversion Process");
            File file = new File(str);
            DocConvertActivity.this.b0(file);
            if (file.exists()) {
                Toast.makeText(DocConvertActivity.this.f12041e, q3.e(R.string.file_converted_successfully), 0).show();
            } else {
                Toast.makeText(DocConvertActivity.this.f12041e, q3.e(R.string.conversion_failed), 0).show();
            }
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            DocConvertActivity docConvertActivity = DocConvertActivity.this;
            docConvertActivity.a0(true, docConvertActivity.getString(R.string.converted_file_being_downloding), q3.e(R.string.downloading));
            super.onPreExecute();
        }
    }

    private void V() {
        this.f12041e = this;
        this.f12037a = (CircleProgressView) findViewById(R.id.progress_view);
        this.f12038b = (TextView) findViewById(R.id.loading_title);
        this.f12039c = (TextView) findViewById(R.id.loading_message);
        this.f12040d = (MaterialCardView) findViewById(R.id.file_list_crd);
        k3.g(this.f12037a);
    }

    public /* synthetic */ void W(DialogInterface dialogInterface, int i10) {
        finish();
    }

    public /* synthetic */ void X(t2.d dVar) {
        try {
            this.f12043g.d().clear();
            JSONObject jSONObject = new JSONObject(new String(dVar.f52794b));
            String string = jSONObject.getString("upload_id");
            if (jSONObject.getInt("status") == 101) {
                T(string);
            } else {
                Z(jSONObject.getString("message"));
            }
        } catch (JSONException e10) {
            Z(o6.a.h(e10));
        }
    }

    public /* synthetic */ void Y(VolleyError volleyError) {
        Z(o6.a.h(volleyError));
    }

    public void Z(String str) {
        new bb.b(this).i(str).p(R.string.f11025ok, new k(this)).w();
    }

    public void b0(File file) {
        ConversionEnum conversionEnum = this.f12049m;
        if (conversionEnum != ConversionEnum.PDF_TO_DOCX && conversionEnum != ConversionEnum.PDF_TO_DOC && conversionEnum != ConversionEnum.PDF_TO_PPTX && conversionEnum != ConversionEnum.PDF_TO_XLSX && conversionEnum != ConversionEnum.PDF_TO_ODT && conversionEnum != ConversionEnum.PDF_TO_HTML) {
            ArrayList<File> arrayList = new ArrayList<>();
            arrayList.add(file);
            com.cv.lufick.common.model.a aVar = new com.cv.lufick.common.model.a();
            aVar.f(arrayList);
            Intent intent = new Intent(this.f12041e, AdvancePDFActivity.class);
            intent.putExtra("PDF_TOOL_LIST_DATA", aVar);
            startActivity(intent);
        } else {
            startActivity(new Intent(this.f12041e, ConversionListActivity.class));
        }
        finish();
    }

    private void c0() {
        try {
            a0(true, q3.e(R.string.file_is_uploading_for_conversion), q3.e(R.string.uploading));
            byte[] S = S(getContentResolver().openInputStream(Uri.fromFile(new File(this.f12042f))));
            o.a();
            a aVar = new a(1, this.f12046j, new i(this), new j(this), S);
            aVar.K(new t2.a(0, 1, 1.0f));
            com.android.volley.e a10 = u2.o.a(this);
            this.f12043g = a10;
            a10.a(aVar);
        } catch (Exception e10) {
            Z(o6.a.h(e10));
        }
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        startActivity(new Intent(this.f12041e, ConversionListActivity.class));
    }

    public byte[] S(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    public void T(String str) {
        try {
            a0(true, q3.e(R.string.file_is_converting), q3.e(R.string.converting));
            this.f12043g = u2.o.a(this);
            this.f12043g.a(new d(1, this.f12045i, new b(), new c(), str));
        } catch (Exception e10) {
            Z(e10.getMessage());
        }
    }

    public ConversionEnum U(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return ConversionEnum.valueOf(str);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        return ConversionEnum.PDF_TO_DOCX;
    }

    public void a0(boolean z10, String str, String str2) {
        if (!z10) {
            this.f12037a.setValue(100.0f);
            this.f12037a.setBarColor(com.lufick.globalappsmodule.theme.b.f(), q3.b(R.color.green_500));
            this.f12040d.setVisibility(0);
        } else {
            this.f12037a.F();
            this.f12040d.setVisibility(8);
        }
        this.f12038b.setText(str2);
        this.f12039c.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_doc_convert);
        this.f12042f = getIntent().getStringExtra("CONVERSION_FILE_PATH");
        this.f12048l = getIntent().getStringExtra("CONVERSION_FILE_NAME");
        if (TextUtils.isEmpty(this.f12042f)) {
            Toast.makeText(this.f12041e, q3.e(R.string.file_not_found), 0).show();
            finish();
            return;
        }
        this.f12049m = U(getIntent().getStringExtra("CONVERSION_TYPE"));
        V();
        c0();
        this.f12040d.setOnClickListener(new h(this));
    }
}

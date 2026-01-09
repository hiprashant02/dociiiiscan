package com.cv.docscanner.views;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.FileProvider;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import com.google.zxing.WriterException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
/* loaded from: classes2.dex */
public class QrGenerator extends com.cv.lufick.common.activity.b {

    /* renamed from: m  reason: collision with root package name */
    public static int f12352m;

    /* renamed from: b  reason: collision with root package name */
    EditText f12354b;

    /* renamed from: c  reason: collision with root package name */
    ImageView f12355c;

    /* renamed from: d  reason: collision with root package name */
    Button f12356d;

    /* renamed from: e  reason: collision with root package name */
    Button f12357e;

    /* renamed from: f  reason: collision with root package name */
    Toolbar f12358f;

    /* renamed from: g  reason: collision with root package name */
    String f12359g;

    /* renamed from: h  reason: collision with root package name */
    Bitmap f12360h;

    /* renamed from: i  reason: collision with root package name */
    q5.b f12361i;

    /* renamed from: j  reason: collision with root package name */
    File f12362j;

    /* renamed from: l  reason: collision with root package name */
    Spinner f12364l;

    /* renamed from: a  reason: collision with root package name */
    String f12353a = "GenerateQRCode";

    /* renamed from: k  reason: collision with root package name */
    String f12363k = null;

    private File Q() {
        File file = new File(x3.j(this));
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        File file2 = new File(file.getPath() + File.separator + "temp.jpg");
        this.f12362j = file2;
        return file2;
    }

    public static boolean R(Context context, View view) {
        boolean z10;
        InputMethodManager inputMethodManager;
        try {
            view.requestFocus();
            z10 = ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 2);
        } catch (Exception unused) {
            z10 = false;
        }
        if (!z10 && (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) != null) {
            return inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(View view) {
        P();
    }

    private void T() {
        File Q = Q();
        if (Q == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(Q);
            this.f12360h.compress(Bitmap.CompressFormat.PNG, com.cv.lufick.common.misc.i.i(), fileOutputStream);
            fileOutputStream.close();
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(View view) {
        this.f12359g = this.f12354b.getText().toString().trim();
        R(this, view);
        if (this.f12359g.length() > 0) {
            Display defaultDisplay = ((WindowManager) getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getSize(point);
            int i10 = point.x;
            int i11 = point.y;
            if (i10 >= i11) {
                i10 = i11;
            }
            q5.b bVar = new q5.b(this.f12359g, null, this.f12363k, (i10 * 3) / 4);
            this.f12361i = bVar;
            try {
                Bitmap a10 = bVar.a();
                this.f12360h = a10;
                this.f12355c.setImageBitmap(a10);
                T();
                this.f12354b.setText("");
            } catch (WriterException e10) {
                Log.v(this.f12353a, e10.toString());
            }
            this.f12356d.setVisibility(0);
            return;
        }
        this.f12354b.setError("Required");
        this.f12356d.setVisibility(8);
    }

    protected void P() {
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/jpeg");
            File file = this.f12362j;
            if (file == null && !file.exists()) {
                Toast.makeText(this, q3.e(R.string.file_not_found), 0).show();
                return;
            }
            Uri f10 = FileProvider.f(this, getApplicationContext().getPackageName() + ".provider", file);
            w4.M(this, intent, f10);
            intent.putExtra("android.intent.extra.STREAM", f10);
            startActivity(Intent.createChooser(intent, getString(R.string.share_image_using)));
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(this, getString(R.string.activity_not_found), 0).show();
        } catch (Exception e10) {
            Toast.makeText(this, o6.a.h(e10), 0).show();
        }
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.qr_generator);
        this.f12358f = (Toolbar) findViewById(R.id.qr_toolbar);
        this.f12355c = (ImageView) findViewById(R.id.QR_Image);
        this.f12354b = (EditText) findViewById(R.id.edt_value);
        this.f12357e = (Button) findViewById(R.id.start);
        this.f12364l = (Spinner) findViewById(R.id.language);
        this.f12356d = (Button) findViewById(R.id.share_btn);
        this.f12358f.setTitle(R.string.qr_generate);
        setSupportActionBar(this.f12358f);
        getSupportActionBar().s(true);
        this.f12358f.setTitle(R.string.qr_generate);
        this.f12358f.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QrGenerator.this.lambda$onCreate$0(view);
            }
        });
        this.f12364l.setAdapter((SpinnerAdapter) new ArrayAdapter(this, 17367043, Arrays.asList(getString(R.string.text), getString(R.string.Email), getString(R.string.Phone), getString(R.string.Sms), getString(R.string.Url_key))));
        this.f12364l.setOnItemSelectedListener(new a());
        this.f12357e.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QrGenerator.this.lambda$onCreate$1(view);
            }
        });
        this.f12356d.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QrGenerator.this.S(view);
            }
        });
    }

    /* loaded from: classes2.dex */
    class a implements AdapterView.OnItemSelectedListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            QrGenerator.f12352m = i10;
            if (i10 == 0) {
                QrGenerator qrGenerator = QrGenerator.this;
                qrGenerator.f12363k = "TEXT_TYPE";
                qrGenerator.f12354b.setHint(R.string.text);
            } else if (i10 == 1) {
                QrGenerator qrGenerator2 = QrGenerator.this;
                qrGenerator2.f12363k = "EMAIL_TYPE";
                qrGenerator2.f12354b.setHint(R.string.Email);
            } else if (i10 == 2) {
                QrGenerator qrGenerator3 = QrGenerator.this;
                qrGenerator3.f12363k = "PHONE_TYPE";
                qrGenerator3.f12354b.setHint(R.string.Phone);
            } else if (i10 == 3) {
                QrGenerator qrGenerator4 = QrGenerator.this;
                qrGenerator4.f12363k = "SMS_TYPE";
                qrGenerator4.f12354b.setHint(R.string.Sms);
            } else if (i10 == 4) {
                QrGenerator qrGenerator5 = QrGenerator.this;
                qrGenerator5.f12363k = "URL_KEY";
                qrGenerator5.f12354b.setHint(R.string.Url_key);
            } else {
                QrGenerator qrGenerator6 = QrGenerator.this;
                qrGenerator6.f12363k = "TEXT_TYPE";
                qrGenerator6.f12354b.setHint(R.string.text);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }
}

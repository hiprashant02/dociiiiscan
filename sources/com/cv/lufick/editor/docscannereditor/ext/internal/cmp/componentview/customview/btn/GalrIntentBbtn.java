package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.btn;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.provider.MediaStore;
import android.util.AttributeSet;
import androidx.appcompat.widget.o;
import com.cv.lufick.common.helper.p1;
import com.cv.lufick.common.helper.q1;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.qrgenratorpro.my_qr_db.QRContract;
import java.io.File;
/* loaded from: classes2.dex */
public class GalrIntentBbtn extends o {

    /* loaded from: classes2.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GalrIntentBbtn.this.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            new c(GalrIntentBbtn.this, null).execute(new Void[0]);
        }
    }

    /* loaded from: classes2.dex */
    private class c extends AsyncTask<Void, Void, Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        int f14519a;

        /* renamed from: b  reason: collision with root package name */
        int f14520b;

        /* synthetic */ c(GalrIntentBbtn galrIntentBbtn, a aVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a */
        public Bitmap doInBackground(Void... voidArr) {
            Cursor query = com.cv.lufick.common.helper.c.d().getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{QRContract.Columns._ID, "_data", "bucket_display_name", "datetaken", "mime_type"}, null, null, "datetaken DESC");
            if (query != null) {
                try {
                    if (query.getCount() > 0) {
                        query.moveToFirst();
                        do {
                            String string = query.getString(1);
                            this.f14520b = p1.b(string);
                            if (string.contains("DCIM") && new File(string).exists()) {
                                return q1.b(string, this.f14519a, true);
                            }
                        } while (query.moveToNext());
                    }
                } finally {
                    query.close();
                }
            }
            return query != null ? null : null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: b */
        public void onPostExecute(Bitmap bitmap) {
            if (bitmap != null) {
                GalrIntentBbtn.this.setImageBitmap(bitmap);
            }
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
            this.f14519a = GalrIntentBbtn.this.getMeasuredWidth();
        }

        private c() {
            this.f14519a = 1;
            this.f14520b = 0;
        }
    }

    public GalrIntentBbtn(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (w4.f(getContext(), w4.Q())) {
            b();
        }
    }

    public void b() {
        post(new b());
    }

    public GalrIntentBbtn(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        post(new a());
    }
}

package com.theartofdev.edmodo.cropper;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.DisplayMetrics;
import com.theartofdev.edmodo.cropper.c;
import java.lang.ref.WeakReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BitmapLoadingWorkerTask.java */
/* loaded from: classes4.dex */
public final class b extends AsyncTask<Void, Void, a> {

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<CropImageView> f40809a;

    /* renamed from: b  reason: collision with root package name */
    private final Uri f40810b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f40811c;

    /* renamed from: d  reason: collision with root package name */
    private final int f40812d;

    /* renamed from: e  reason: collision with root package name */
    private final int f40813e;

    public b(CropImageView cropImageView, Uri uri) {
        DisplayMetrics displayMetrics;
        double d10;
        this.f40810b = uri;
        this.f40809a = new WeakReference<>(cropImageView);
        this.f40811c = cropImageView.getContext();
        float f10 = cropImageView.getResources().getDisplayMetrics().density;
        if (f10 > 1.0f) {
            d10 = 1.0f / f10;
        } else {
            d10 = 1.0d;
        }
        this.f40812d = (int) (displayMetrics.widthPixels * d10);
        this.f40813e = (int) (displayMetrics.heightPixels * d10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a */
    public a doInBackground(Void... voidArr) {
        try {
            if (!isCancelled()) {
                c.a l10 = c.l(this.f40811c, this.f40810b, this.f40812d, this.f40813e);
                if (!isCancelled()) {
                    c.b A = c.A(l10.f40826a, this.f40811c, this.f40810b);
                    return new a(this.f40810b, A.f40828a, l10.f40827b, A.f40829b);
                }
                return null;
            }
            return null;
        } catch (Exception e10) {
            return new a(this.f40810b, e10);
        }
    }

    public Uri b() {
        return this.f40810b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: c */
    public void onPostExecute(a aVar) {
        boolean z10;
        Bitmap bitmap;
        CropImageView cropImageView;
        if (aVar != null) {
            if (!isCancelled() && (cropImageView = this.f40809a.get()) != null) {
                cropImageView.n(aVar);
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10 && (bitmap = aVar.f40815b) != null) {
                bitmap.recycle();
            }
        }
    }

    /* compiled from: BitmapLoadingWorkerTask.java */
    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Uri f40814a;

        /* renamed from: b  reason: collision with root package name */
        public final Bitmap f40815b;

        /* renamed from: c  reason: collision with root package name */
        public final int f40816c;

        /* renamed from: d  reason: collision with root package name */
        public final int f40817d;

        /* renamed from: e  reason: collision with root package name */
        public final Exception f40818e;

        a(Uri uri, Bitmap bitmap, int i10, int i11) {
            this.f40814a = uri;
            this.f40815b = bitmap;
            this.f40816c = i10;
            this.f40817d = i11;
            this.f40818e = null;
        }

        a(Uri uri, Exception exc) {
            this.f40814a = uri;
            this.f40815b = null;
            this.f40816c = 0;
            this.f40817d = 0;
            this.f40818e = exc;
        }
    }
}

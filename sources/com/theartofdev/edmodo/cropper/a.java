package com.theartofdev.edmodo.cropper;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import com.theartofdev.edmodo.cropper.CropImageView;
import com.theartofdev.edmodo.cropper.c;
import java.lang.ref.WeakReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BitmapCroppingWorkerTask.java */
/* loaded from: classes4.dex */
public final class a extends AsyncTask<Void, Void, C0455a> {

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<CropImageView> f40785a;

    /* renamed from: b  reason: collision with root package name */
    private final Bitmap f40786b;

    /* renamed from: c  reason: collision with root package name */
    private final Uri f40787c;

    /* renamed from: d  reason: collision with root package name */
    private final Context f40788d;

    /* renamed from: e  reason: collision with root package name */
    private final float[] f40789e;

    /* renamed from: f  reason: collision with root package name */
    private final int f40790f;

    /* renamed from: g  reason: collision with root package name */
    private final int f40791g;

    /* renamed from: h  reason: collision with root package name */
    private final int f40792h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f40793i;

    /* renamed from: j  reason: collision with root package name */
    private final int f40794j;

    /* renamed from: k  reason: collision with root package name */
    private final int f40795k;

    /* renamed from: l  reason: collision with root package name */
    private final int f40796l;

    /* renamed from: m  reason: collision with root package name */
    private final int f40797m;

    /* renamed from: n  reason: collision with root package name */
    private final boolean f40798n;

    /* renamed from: o  reason: collision with root package name */
    private final boolean f40799o;

    /* renamed from: p  reason: collision with root package name */
    private final CropImageView.RequestSizeOptions f40800p;

    /* renamed from: q  reason: collision with root package name */
    private final Uri f40801q;

    /* renamed from: r  reason: collision with root package name */
    private final Bitmap.CompressFormat f40802r;

    /* renamed from: s  reason: collision with root package name */
    private final int f40803s;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(CropImageView cropImageView, Bitmap bitmap, float[] fArr, int i10, boolean z10, int i11, int i12, int i13, int i14, boolean z11, boolean z12, CropImageView.RequestSizeOptions requestSizeOptions, Uri uri, Bitmap.CompressFormat compressFormat, int i15) {
        this.f40785a = new WeakReference<>(cropImageView);
        this.f40788d = cropImageView.getContext();
        this.f40786b = bitmap;
        this.f40789e = fArr;
        this.f40787c = null;
        this.f40790f = i10;
        this.f40793i = z10;
        this.f40794j = i11;
        this.f40795k = i12;
        this.f40796l = i13;
        this.f40797m = i14;
        this.f40798n = z11;
        this.f40799o = z12;
        this.f40800p = requestSizeOptions;
        this.f40801q = uri;
        this.f40802r = compressFormat;
        this.f40803s = i15;
        this.f40791g = 0;
        this.f40792h = 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a */
    public C0455a doInBackground(Void... voidArr) {
        c.a g10;
        boolean z10 = true;
        try {
            if (isCancelled()) {
                return null;
            }
            Uri uri = this.f40787c;
            if (uri != null) {
                g10 = c.d(this.f40788d, uri, this.f40789e, this.f40790f, this.f40791g, this.f40792h, this.f40793i, this.f40794j, this.f40795k, this.f40796l, this.f40797m, this.f40798n, this.f40799o);
            } else {
                Bitmap bitmap = this.f40786b;
                if (bitmap != null) {
                    g10 = c.g(bitmap, this.f40789e, this.f40790f, this.f40793i, this.f40794j, this.f40795k, this.f40798n, this.f40799o);
                } else {
                    return new C0455a((Bitmap) null, 1);
                }
            }
            Bitmap y10 = c.y(g10.f40826a, this.f40796l, this.f40797m, this.f40800p);
            Uri uri2 = this.f40801q;
            if (uri2 == null) {
                return new C0455a(y10, g10.f40827b);
            }
            c.C(this.f40788d, y10, uri2, this.f40802r, this.f40803s);
            if (y10 != null) {
                y10.recycle();
            }
            return new C0455a(this.f40801q, g10.f40827b);
        } catch (Exception e10) {
            if (this.f40801q == null) {
                z10 = false;
            }
            return new C0455a(e10, z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: b */
    public void onPostExecute(C0455a c0455a) {
        boolean z10;
        Bitmap bitmap;
        CropImageView cropImageView;
        if (c0455a != null) {
            if (!isCancelled() && (cropImageView = this.f40785a.get()) != null) {
                cropImageView.m(c0455a);
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10 && (bitmap = c0455a.f40804a) != null) {
                bitmap.recycle();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BitmapCroppingWorkerTask.java */
    /* renamed from: com.theartofdev.edmodo.cropper.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0455a {

        /* renamed from: a  reason: collision with root package name */
        public final Bitmap f40804a;

        /* renamed from: b  reason: collision with root package name */
        public final Uri f40805b;

        /* renamed from: c  reason: collision with root package name */
        final Exception f40806c;

        /* renamed from: d  reason: collision with root package name */
        final boolean f40807d;

        /* renamed from: e  reason: collision with root package name */
        final int f40808e;

        C0455a(Bitmap bitmap, int i10) {
            this.f40804a = bitmap;
            this.f40805b = null;
            this.f40806c = null;
            this.f40807d = false;
            this.f40808e = i10;
        }

        C0455a(Uri uri, int i10) {
            this.f40804a = null;
            this.f40805b = uri;
            this.f40806c = null;
            this.f40807d = true;
            this.f40808e = i10;
        }

        C0455a(Exception exc, boolean z10) {
            this.f40804a = null;
            this.f40805b = null;
            this.f40806c = exc;
            this.f40807d = z10;
            this.f40808e = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(CropImageView cropImageView, Uri uri, float[] fArr, int i10, int i11, int i12, boolean z10, int i13, int i14, int i15, int i16, boolean z11, boolean z12, CropImageView.RequestSizeOptions requestSizeOptions, Uri uri2, Bitmap.CompressFormat compressFormat, int i17) {
        this.f40785a = new WeakReference<>(cropImageView);
        this.f40788d = cropImageView.getContext();
        this.f40787c = uri;
        this.f40789e = fArr;
        this.f40790f = i10;
        this.f40793i = z10;
        this.f40794j = i13;
        this.f40795k = i14;
        this.f40791g = i11;
        this.f40792h = i12;
        this.f40796l = i15;
        this.f40797m = i16;
        this.f40798n = z11;
        this.f40799o = z12;
        this.f40800p = requestSizeOptions;
        this.f40801q = uri2;
        this.f40802r = compressFormat;
        this.f40803s = i17;
        this.f40786b = null;
    }
}

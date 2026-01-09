package s4;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.Button;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.cv.docscanner.R;
import com.cv.docscanner.SelectableOcrHelper.OCRTouchImageView;
import com.cv.docscanner.SelectableOcrHelper.UntouchableWebViewLayout;
import com.cv.lufick.common.model.e0;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.File;
import java.util.List;
import sg.b;
/* compiled from: BatchEditorAdapter.java */
/* loaded from: classes.dex */
public class f extends com.mikepenz.fastadapter.items.a<f, a> {

    /* renamed from: c */
    public static boolean f52220c;

    /* renamed from: a */
    e0 f52221a;

    /* renamed from: b */
    private OCRTouchImageView f52222b;

    /* compiled from: BatchEditorAdapter.java */
    /* loaded from: classes.dex */
    public static class a extends b.f<f> {

        /* renamed from: b */
        SubsamplingScaleImageView f52223b;

        /* renamed from: c */
        OCRTouchImageView f52224c;

        /* renamed from: d */
        UntouchableWebViewLayout f52225d;

        /* renamed from: e */
        Button f52226e;

        /* compiled from: BatchEditorAdapter.java */
        /* renamed from: s4.f$a$a */
        /* loaded from: classes.dex */
        public class C0697a implements com.bumptech.glide.request.g<Drawable> {

            /* renamed from: a */
            final /* synthetic */ f f52227a;

            C0697a(f fVar) {
                a.this = r1;
                this.f52227a = fVar;
            }

            @Override // com.bumptech.glide.request.g
            /* renamed from: a */
            public boolean b(Drawable drawable, Object obj, q3.h<Drawable> hVar, DataSource dataSource, boolean z10) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                a aVar = a.this;
                aVar.f52224c.q0(this.f52227a.f52221a.f13845a, aVar.f52225d, intrinsicWidth, intrinsicHeight, aVar.f52226e);
                return false;
            }

            @Override // com.bumptech.glide.request.g
            public boolean c(GlideException glideException, Object obj, q3.h<Drawable> hVar, boolean z10) {
                return false;
            }
        }

        public a(View view) {
            super(view);
            this.f52223b = (SubsamplingScaleImageView) view.findViewById(R.id.scaleImageViewMain);
            this.f52224c = (OCRTouchImageView) view.findViewById(R.id.text_view_selection);
            this.f52225d = (UntouchableWebViewLayout) view.findViewById(R.id.webview_layout);
            this.f52226e = (Button) view.findViewById(R.id.ocr_copy_btn);
        }

        public static /* synthetic */ Bitmap f(f fVar) {
            Throwable th2;
            Bitmap bitmap;
            try {
                bitmap = BitmapFactory.decodeFile(fVar.f52221a.a().Q().getPath());
                try {
                    try {
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(0.0f);
                        colorMatrix.set(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                        Canvas canvas = new Canvas(createBitmap);
                        Paint paint = new Paint();
                        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                        com.cv.lufick.common.helper.e0.T(bitmap);
                        return createBitmap;
                    } catch (Exception e10) {
                        e = e10;
                        o6.a.h(e);
                        com.cv.lufick.common.helper.e0.T(bitmap);
                        return null;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    com.cv.lufick.common.helper.e0.T(bitmap);
                    throw th2;
                }
            } catch (Exception e11) {
                e = e11;
                bitmap = null;
            } catch (Throwable th4) {
                th2 = th4;
                bitmap = null;
                com.cv.lufick.common.helper.e0.T(bitmap);
                throw th2;
            }
        }

        public /* synthetic */ Object g(int i10, f fVar, m2.e eVar) {
            if (!eVar.m()) {
                h((Bitmap) eVar.j(), null, i10, fVar);
            }
            return null;
        }

        private void h(Bitmap bitmap, File file, int i10, f fVar) {
            com.bumptech.glide.g<Drawable> s10;
            try {
                if (bitmap != null) {
                    s10 = com.bumptech.glide.b.u(this.f52224c.getContext()).q(bitmap);
                } else if (file != null) {
                    s10 = com.bumptech.glide.b.u(this.f52224c.getContext()).s(file);
                } else {
                    return;
                }
                s10.c0(i10, i10).m0(new s3.d(Long.valueOf(fVar.f52221a.a().Q().lastModified()))).v0(new C0697a(fVar)).I0(this.f52224c);
                this.f52224c.setZoom(1.0f);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }

        @Override // sg.b.f
        /* renamed from: e */
        public void bindView(f fVar, List<Object> list) {
            File Q = fVar.f52221a.a().Q();
            BitmapFactory.Options i10 = fVar.i(Q.getPath());
            int min = Math.min(Math.max(i10.outHeight, i10.outWidth), com.cv.lufick.common.misc.i.f());
            fVar.f52222b = this.f52224c;
            try {
                if (f.f52220c) {
                    m2.e.d(new d(fVar)).g(new e(this, min, fVar), m2.e.f48664k);
                } else {
                    h(null, Q, min, fVar);
                }
            } catch (Exception e10) {
                h(null, Q, min, fVar);
                o6.a.h(e10);
            }
        }

        @Override // sg.b.f
        /* renamed from: i */
        public void unbindView(f fVar) {
            this.f52224c.setImageURI(null);
        }
    }

    public f(e0 e0Var) {
        this.f52221a = e0Var;
    }

    public OCRTouchImageView g() {
        return this.f52222b;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.batch_editor_pager_item;
    }

    @Override // sg.l
    public int getType() {
        return R.id.scaleImageViewMain;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: h */
    public a getViewHolder(View view) {
        return new a(view);
    }

    BitmapFactory.Options i(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        return options;
    }
}

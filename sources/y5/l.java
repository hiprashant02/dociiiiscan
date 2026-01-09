package y5;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.ParcelFileDescriptor;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.SuccessActivity;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.pdfpreviewcompress.helper.o0;
import com.google.android.material.card.MaterialCardView;
import com.shockwave.pdfium.PdfDocument;
import com.shockwave.pdfium.PdfiumCore;
import java.io.File;
import java.util.List;
import sg.b;
/* compiled from: PDFToolDocumentModel.java */
/* loaded from: classes2.dex */
public class l extends com.mikepenz.fastadapter.items.a {

    /* renamed from: a  reason: collision with root package name */
    public j f55127a;

    public l(j jVar) {
        this.f55127a = jVar;
    }

    public static Bitmap f(File file, Context context, int i10, float f10) {
        PdfiumCore pdfiumCore;
        ParcelFileDescriptor parcelFileDescriptor;
        PdfDocument pdfDocument;
        Bitmap bitmap = null;
        try {
            pdfiumCore = new PdfiumCore(context);
        } catch (Throwable unused) {
            pdfiumCore = null;
            parcelFileDescriptor = null;
        }
        try {
            parcelFileDescriptor = ParcelFileDescriptor.open(file, 268435456);
            try {
                pdfDocument = pdfiumCore.newDocument(parcelFileDescriptor);
                try {
                    pdfiumCore.openPage(pdfDocument, i10);
                    int[] b10 = o0.b(pdfiumCore.getPageWidthPoint(pdfDocument, i10), pdfiumCore.getPageHeightPoint(pdfDocument, i10), 300, 300, false);
                    int i11 = b10[0];
                    int i12 = b10[1];
                    Bitmap createBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.RGB_565);
                    Matrix matrix = new Matrix();
                    matrix.postRotate(f10);
                    pdfiumCore.renderPageBitmap(pdfDocument, createBitmap, i10, 0, 0, i11, i12, true);
                    bitmap = Bitmap.createBitmap(createBitmap, 0, 0, createBitmap.getWidth(), createBitmap.getHeight(), matrix, true);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                pdfDocument = null;
            }
        } catch (Throwable unused4) {
            parcelFileDescriptor = null;
            pdfDocument = parcelFileDescriptor;
            w4.p(pdfiumCore, pdfDocument);
            w4.q(parcelFileDescriptor);
            return bitmap;
        }
        w4.p(pdfiumCore, pdfDocument);
        w4.q(parcelFileDescriptor);
        return bitmap;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: g */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.pdf_document_model_view;
    }

    @Override // sg.l
    public int getType() {
        return R.id.pdf_document_model_view_container;
    }

    /* compiled from: PDFToolDocumentModel.java */
    /* loaded from: classes2.dex */
    public class a extends b.f<l> {

        /* renamed from: b  reason: collision with root package name */
        public AppCompatImageView f55128b;

        /* renamed from: c  reason: collision with root package name */
        public View f55129c;

        /* renamed from: d  reason: collision with root package name */
        MaterialCardView f55130d;

        /* renamed from: e  reason: collision with root package name */
        public RelativeLayout f55131e;

        a(View view) {
            super(view);
            this.f55128b = (AppCompatImageView) view.findViewById(R.id.imageView);
            this.f55129c = view.findViewById(R.id.selected_view);
            this.f55130d = (MaterialCardView) view.findViewById(R.id.pdf_document_model_view_container);
            this.f55131e = (RelativeLayout) view.findViewById(R.id.close_btn);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(l lVar, List<Object> list) {
            com.bumptech.glide.b.u(this.f55128b.getContext()).u(lVar.f55127a.z().getPath()).g(com.bumptech.glide.load.engine.i.f9683d).e0(SuccessActivity.U("iconPathDummy.pdf")).I0(this.f55128b);
            if (lVar.isSelected()) {
                this.f55129c.setVisibility(0);
                this.f55130d.setStrokeColor(com.lufick.globalappsmodule.theme.b.f30219c);
                return;
            }
            this.f55129c.setVisibility(8);
            this.f55130d.setStrokeColor(q3.b(R.color.grey_700));
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(l lVar) {
        }
    }
}

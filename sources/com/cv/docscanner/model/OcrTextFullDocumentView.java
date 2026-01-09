package com.cv.docscanner.model;

import android.view.View;
import android.widget.ImageView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.model.p;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import sg.b;
/* loaded from: classes2.dex */
public class OcrTextFullDocumentView extends com.mikepenz.fastadapter.items.a<OcrTextFullDocumentView, ViewHolder> {
    public p fileDataModels;

    /* loaded from: classes2.dex */
    public class ViewHolder extends b.f<OcrTextFullDocumentView> {
        MaterialCardView ocrImageViewCard;
        ImageView thumbnail;

        public ViewHolder(View view) {
            super(view);
            this.thumbnail = (ImageView) view.findViewById(R.id.thumbnail);
            this.ocrImageViewCard = (MaterialCardView) view.findViewById(R.id.ocr_image_view_card);
        }

        @Override // sg.b.f
        public /* bridge */ /* synthetic */ void bindView(OcrTextFullDocumentView ocrTextFullDocumentView, List list) {
            bindView2(ocrTextFullDocumentView, (List<Object>) list);
        }

        @Override // sg.b.f
        public void unbindView(OcrTextFullDocumentView ocrTextFullDocumentView) {
        }

        /* renamed from: bindView  reason: avoid collision after fix types in other method */
        public void bindView2(OcrTextFullDocumentView ocrTextFullDocumentView, List<Object> list) {
            com.bumptech.glide.b.u(com.cv.lufick.common.helper.c.d()).s(ocrTextFullDocumentView.fileDataModels.Q()).m0(w4.B0(ocrTextFullDocumentView.fileDataModels.Q())).c().I0(this.thumbnail);
            this.ocrImageViewCard.setCardBackgroundColor(com.lufick.globalappsmodule.theme.b.f30221e);
            if (ocrTextFullDocumentView.isSelected()) {
                this.ocrImageViewCard.setStrokeColor(com.lufick.globalappsmodule.theme.b.f30219c);
            } else {
                this.ocrImageViewCard.setStrokeColor(com.lufick.globalappsmodule.theme.b.f30221e);
            }
        }
    }

    public OcrTextFullDocumentView(p pVar) {
        this.fileDataModels = pVar;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.inflate_ocrfull_document_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.ocr_image_view_card;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public ViewHolder getViewHolder(View view) {
        return new ViewHolder(view);
    }
}

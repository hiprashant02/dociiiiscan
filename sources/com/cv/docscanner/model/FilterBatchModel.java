package com.cv.docscanner.model;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import bg.f;
import com.bumptech.glide.load.engine.i;
import com.cv.docscanner.R;
import com.cv.docscanner.cameraX.k0;
import com.cv.docscanner.model.FilterBatchModel;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.i0;
import com.cv.lufick.common.helper.q1;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ColorOptionEnum;
import com.google.android.material.card.MaterialCardView;
import com.mikepenz.iconics.view.IconicsImageView;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import java.util.concurrent.Callable;
import sg.b;
/* loaded from: classes2.dex */
public class FilterBatchModel extends com.mikepenz.fastadapter.items.a<FilterBatchModel, Viewholder> {
    public ColorOptionEnum colorOptionEnum;
    public String imageSrc;

    /* loaded from: classes2.dex */
    public static class Viewholder extends b.f<FilterBatchModel> {
        TextView filterName;
        public LinearLayout filterNameLayout;
        MaterialCardView filterPreviewCard;
        ImageView imageView;
        ProgressBar progressBar;
        IconicsImageView seekbarIcon;
        public LinearLayout seekbarLayout;

        public Viewholder(View view) {
            super(view);
            this.progressBar = (ProgressBar) view.findViewById(R.id.progress_bar);
            this.imageView = (ImageView) view.findViewById(R.id.filter_preview_image_view);
            this.filterPreviewCard = (MaterialCardView) view.findViewById(R.id.filter_preview_card);
            this.filterName = (TextView) view.findViewById(R.id.filter_name);
            this.filterNameLayout = (LinearLayout) view.findViewById(R.id.filter_name_layout);
            this.seekbarLayout = (LinearLayout) view.findViewById(R.id.seekbar_layout);
            this.seekbarIcon = (IconicsImageView) view.findViewById(R.id.seekbar_icon);
        }

        private void createThumbTempPath(final FilterBatchModel filterBatchModel, final File file) {
            this.progressBar.setVisibility(0);
            m2.e.d(new Callable() { // from class: com.cv.docscanner.model.a
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Object lambda$createThumbTempPath$0;
                    lambda$createThumbTempPath$0 = FilterBatchModel.Viewholder.this.lambda$createThumbTempPath$0(filterBatchModel, file);
                    return lambda$createThumbTempPath$0;
                }
            }).g(new m2.d() { // from class: com.cv.docscanner.model.b
                @Override // m2.d
                public final Object a(m2.e eVar) {
                    Object lambda$createThumbTempPath$1;
                    lambda$createThumbTempPath$1 = FilterBatchModel.Viewholder.this.lambda$createThumbTempPath$1(file, eVar);
                    return lambda$createThumbTempPath$1;
                }
            }, m2.e.f48664k);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$createThumbTempPath$0(FilterBatchModel filterBatchModel, File file) {
            try {
                Bitmap c10 = q1.c(filterBatchModel.imageSrc, 350, false, false);
                Bitmap h10 = k0.h(c10, filterBatchModel.colorOptionEnum);
                storeBitmap(h10, file);
                e0.T(c10);
                e0.T(h10);
                return null;
            } catch (Throwable th2) {
                throw o6.a.l(th2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$createThumbTempPath$1(File file, m2.e eVar) {
            this.progressBar.setVisibility(8);
            if (!eVar.m()) {
                if (file.exists()) {
                    com.bumptech.glide.b.u(this.imageView.getContext()).s(file).g(i.f9681b).o0(true).h().I0(this.imageView);
                    return null;
                }
                return null;
            }
            o6.a.h(eVar.i());
            return null;
        }

        @Override // sg.b.f
        public /* bridge */ /* synthetic */ void bindView(FilterBatchModel filterBatchModel, List list) {
            bindView2(filterBatchModel, (List<Object>) list);
        }

        public void storeBitmap(Bitmap bitmap, File file) {
            FileOutputStream fileOutputStream;
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Exception e10) {
                    e = e10;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                i0.d(bitmap, com.facebook.spectrum.a.c(fileOutputStream));
                fileOutputStream.flush();
                w4.q(fileOutputStream);
            } catch (Exception e11) {
                e = e11;
                fileOutputStream2 = fileOutputStream;
                o6.a.h(e);
                w4.q(fileOutputStream2);
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream2 = fileOutputStream;
                w4.q(fileOutputStream2);
                throw th;
            }
        }

        @Override // sg.b.f
        public void unbindView(FilterBatchModel filterBatchModel) {
        }

        /* renamed from: bindView  reason: avoid collision after fix types in other method */
        public void bindView2(FilterBatchModel filterBatchModel, List<Object> list) {
            if (filterBatchModel.isSelected()) {
                this.filterPreviewCard.setStrokeWidth(q3.c(2));
                this.filterPreviewCard.setStrokeColor(com.lufick.globalappsmodule.theme.b.f());
                this.filterNameLayout.setBackgroundColor(com.lufick.globalappsmodule.theme.b.f());
                this.seekbarLayout.setVisibility(0);
            } else {
                this.filterPreviewCard.setStrokeWidth(q3.c(1));
                this.filterPreviewCard.setStrokeColor(com.lufick.globalappsmodule.theme.b.f30230n);
                this.filterNameLayout.setBackgroundColor(f.a(R.color.black_transparent_53));
                this.seekbarLayout.setVisibility(8);
            }
            if ((filterBatchModel.isSelected() && filterBatchModel.colorOptionEnum == ColorOptionEnum.ORIGINAL) || filterBatchModel.colorOptionEnum == ColorOptionEnum.NEW_BLACK_AND_WHITE) {
                this.seekbarLayout.setVisibility(8);
            }
            this.filterName.setText(filterBatchModel.colorOptionEnum.getName());
            File file = new File(x3.w(com.cv.lufick.common.helper.c.d()), filterBatchModel.colorOptionEnum.getName() + "_thumb_filter_" + new File(filterBatchModel.imageSrc).getName());
            if (file.exists()) {
                com.bumptech.glide.b.u(this.imageView.getContext()).s(file).m0(w4.B0(file)).I0(this.imageView);
            } else {
                createThumbTempPath(filterBatchModel, file);
            }
        }
    }

    public FilterBatchModel(ColorOptionEnum colorOptionEnum, String str) {
        this.imageSrc = str;
        this.colorOptionEnum = colorOptionEnum;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.filter_batch_preview_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.filter_preview_card;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public Viewholder getViewHolder(View view) {
        return new Viewholder(view);
    }
}

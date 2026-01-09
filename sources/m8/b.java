package m8;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.model.p;
import com.google.android.material.card.MaterialCardView;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import sg.b;
/* compiled from: PDFDocumentModel.java */
/* loaded from: classes2.dex */
public class b extends com.mikepenz.fastadapter.items.a {

    /* renamed from: a  reason: collision with root package name */
    public ArrayList<p> f48772a;

    public b(ArrayList<p> arrayList) {
        this.f48772a = arrayList;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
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

    /* compiled from: PDFDocumentModel.java */
    /* loaded from: classes2.dex */
    public class a extends b.f<b> implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public AppCompatImageView f48773b;

        /* renamed from: c  reason: collision with root package name */
        public View f48774c;

        /* renamed from: d  reason: collision with root package name */
        MaterialCardView f48775d;

        /* renamed from: e  reason: collision with root package name */
        public RelativeLayout f48776e;

        a(View view) {
            super(view);
            this.f48773b = (AppCompatImageView) view.findViewById(R.id.imageView);
            this.f48774c = view.findViewById(R.id.selected_view);
            this.f48775d = (MaterialCardView) view.findViewById(R.id.pdf_document_model_view_container);
            this.f48776e = (RelativeLayout) view.findViewById(R.id.close_btn);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(b bVar, List<Object> list) {
            this.f48776e.setVisibility(8);
            File Q = bVar.f48772a.get(0).Q();
            com.bumptech.glide.b.u(com.cv.lufick.common.helper.c.d()).s(Q).m0(w4.B0(Q)).I0(this.f48773b);
            if (bVar.isSelected()) {
                this.f48774c.setVisibility(0);
                this.f48775d.setStrokeColor(com.lufick.globalappsmodule.theme.b.f30219c);
                return;
            }
            this.f48774c.setVisibility(8);
            this.f48775d.setStrokeColor(q3.b(R.color.grey_700));
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(b bVar) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }
}

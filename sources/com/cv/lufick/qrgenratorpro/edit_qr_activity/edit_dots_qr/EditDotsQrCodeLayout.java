package com.cv.lufick.qrgenratorpro.edit_qr_activity.edit_dots_qr;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.lufick.qrgenratorpro.edit_qr_activity.EditQRActivity;
import com.cv.lufick.qrgenratorpro.edit_qr_activity.EditQrOptions;
import java.util.ArrayList;
import sg.c;
/* loaded from: classes2.dex */
public class EditDotsQrCodeLayout extends LinearLayout implements EditQrOptions, UndoDots {
    EditQRActivity editQRActivity;
    public ug.a<EditDotsItem> fastItemAdapter;

    public EditDotsQrCodeLayout(Context context) {
        super(context);
    }

    public /* synthetic */ boolean lambda$new$0(View view, c cVar, EditDotsItem editDotsItem, int i10) {
        this.editQRActivity.customizedQRDots(editDotsItem.circle.booleanValue(), editDotsItem.roundRect.booleanValue(), editDotsItem.scale.floatValue());
        return true;
    }

    @Override // com.cv.lufick.qrgenratorpro.edit_qr_activity.edit_dots_qr.UndoDots
    public void undoDotsSelection(boolean z10, boolean z11, float f10) {
        for (int i10 = 0; i10 < this.fastItemAdapter.getItemCount(); i10++) {
            if (this.fastItemAdapter.G(i10).circle.equals(Boolean.valueOf(z10)) && this.fastItemAdapter.G(i10).roundRect.equals(Boolean.valueOf(z11)) && this.fastItemAdapter.G(i10).scale.equals(Float.valueOf(f10))) {
                this.fastItemAdapter.i0(i10);
            } else {
                this.fastItemAdapter.w(i10);
            }
        }
    }

    public EditDotsQrCodeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public EditDotsQrCodeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public EditDotsQrCodeLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        View inflate = View.inflate(context, R.layout.edit_dots_qr_layout, this);
        this.editQRActivity = (EditQRActivity) context;
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.edit_dots_recycler_view);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        ug.a<EditDotsItem> aVar = new ug.a<>();
        this.fastItemAdapter = aVar;
        aVar.z0(true);
        this.fastItemAdapter.m0(false);
        this.fastItemAdapter.p0(false);
        this.fastItemAdapter.y0(true);
        ArrayList arrayList = new ArrayList();
        EditDotsItem editDotsItem = new EditDotsItem();
        Boolean bool = Boolean.FALSE;
        arrayList.add(editDotsItem.withImgPath("dots1.webp", context, bool, bool, Float.valueOf(1.0f)));
        EditDotsItem editDotsItem2 = new EditDotsItem();
        Boolean bool2 = Boolean.TRUE;
        Float valueOf = Float.valueOf(0.8f);
        arrayList.add(editDotsItem2.withImgPath("dots2.webp", context, bool2, bool, valueOf));
        arrayList.add(new EditDotsItem().withImgPath("dots3.webp", context, bool2, bool, Float.valueOf(1.5f)));
        arrayList.add(new EditDotsItem().withImgPath("dots4.webp", context, bool, bool2, Float.valueOf(0.5f)));
        arrayList.add(new EditDotsItem().withImgPath("dots5.webp", context, bool, bool2, valueOf));
        this.fastItemAdapter.q0(new a(this));
        this.fastItemAdapter.C0(arrayList);
        recyclerView.setAdapter(this.fastItemAdapter);
    }
}

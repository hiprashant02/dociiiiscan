package com.cv.lufick.qrgenratorpro.edit_qr_activity.edit_logo_qr;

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
public class EditLogoQrCodeLayout extends LinearLayout implements EditQrOptions, UndoLogo {
    EditQRActivity editQRActivity;
    public ug.a<EditLogoItem> fastItemAdapter;

    public EditLogoQrCodeLayout(Context context) {
        super(context);
    }

    public /* synthetic */ boolean lambda$new$0(View view, c cVar, EditLogoItem editLogoItem, int i10) {
        this.editQRActivity.customizedQRLogo(editLogoItem.logoImgPath);
        return true;
    }

    @Override // com.cv.lufick.qrgenratorpro.edit_qr_activity.edit_logo_qr.UndoLogo
    public void undoLogoSelection(String str) {
        for (int i10 = 0; i10 < this.fastItemAdapter.getItemCount(); i10++) {
            if (this.fastItemAdapter.G(i10).logoImgPath == null) {
                this.fastItemAdapter.i0(0);
            } else if (this.fastItemAdapter.G(i10).logoImgPath.equals(str)) {
                this.fastItemAdapter.i0(i10);
                this.fastItemAdapter.w(0);
            } else {
                this.fastItemAdapter.w(i10);
            }
        }
    }

    public EditLogoQrCodeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public EditLogoQrCodeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public EditLogoQrCodeLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        View inflate = View.inflate(context, R.layout.edit_logo_qr_layout, this);
        this.editQRActivity = (EditQRActivity) context;
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.edit_qr_logo_recycler_view);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        ug.a<EditLogoItem> aVar = new ug.a<>();
        this.fastItemAdapter = aVar;
        aVar.z0(true);
        this.fastItemAdapter.m0(false);
        this.fastItemAdapter.p0(false);
        this.fastItemAdapter.y0(true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new EditLogoItem().withLogoPath(context, null));
        for (int i12 = 1; i12 <= 14; i12++) {
            EditLogoItem editLogoItem = new EditLogoItem();
            arrayList.add(editLogoItem.withLogoPath(context, "logo/logo" + i12 + ".webp"));
        }
        this.fastItemAdapter.q0(new a(this));
        this.fastItemAdapter.C0(arrayList);
        recyclerView.setAdapter(this.fastItemAdapter);
    }
}

package com.cv.lufick.qrgenratorpro.edit_qr_activity.edit_color_qr;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.lufick.qrgenratorpro.edit_qr_activity.EditQRActivity;
import com.cv.lufick.qrgenratorpro.edit_qr_activity.EditQrOptions;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes2.dex */
public class EditColorBackgroundQrCodeLayout extends LinearLayout implements EditQrOptions, UndoBackgroundColor {
    sg.b<ColorItem> backgroundFastAdapter;
    tg.a<ColorItem> backgroundItemAdapter;
    RecyclerView backgroundRecyclerView;
    EditQRActivity editQRActivity;

    public EditColorBackgroundQrCodeLayout(Context context) {
        super(context);
    }

    private void addColorsToBackgroundColors(List<String> list) {
        list.add("#FFFFFF");
        list.add("#FFCDD2");
        list.add("#C5CAE9");
        list.add("#B3E5FC");
        list.add("#FFE0B2");
        list.add("#FFF9C4");
        list.add("#FFCCBC");
        list.add("#D7CCC8");
        list.add("#B2DFDB");
        list.add("#B2EBF2");
        list.add("#B3E5FC");
        list.add("#F8BBD0");
        list.add("#D1C4E9");
        list.add("#BBDEFB");
        list.add("#C8E6C9");
        list.add("#DCEDC8");
        list.add("#F0F4C3");
        list.add("#FFECB3");
        list.add("#ECEFF1");
    }

    public /* synthetic */ boolean lambda$new$0(View view, sg.c cVar, ColorItem colorItem, int i10) {
        this.editQRActivity.customizeQRCodeBackgroundColor(colorItem.color);
        this.editQRActivity.backgroundColor = colorItem.color;
        return true;
    }

    @Override // com.cv.lufick.qrgenratorpro.edit_qr_activity.edit_color_qr.UndoBackgroundColor
    public void undoBackgroundColor(String str) {
        for (int i10 = 0; i10 < this.backgroundFastAdapter.getItemCount(); i10++) {
            if (this.backgroundFastAdapter.G(i10).color.equals(str)) {
                this.editQRActivity.backgroundColor = str;
                this.backgroundFastAdapter.i0(i10);
            } else {
                this.backgroundFastAdapter.w(i10);
            }
        }
    }

    public EditColorBackgroundQrCodeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public EditColorBackgroundQrCodeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public EditColorBackgroundQrCodeLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.editQRActivity = (EditQRActivity) context;
        this.backgroundRecyclerView = (RecyclerView) View.inflate(context, R.layout.edit_background_color_qr_layout, this).findViewById(R.id.background_solid_color_recycler_view);
        tg.a<ColorItem> aVar = new tg.a<>();
        this.backgroundItemAdapter = aVar;
        sg.b<ColorItem> l02 = sg.b.l0(aVar);
        this.backgroundFastAdapter = l02;
        l02.z0(true);
        this.backgroundFastAdapter.m0(false);
        this.backgroundFastAdapter.setHasStableIds(true);
        this.backgroundFastAdapter.p0(false);
        this.backgroundFastAdapter.y0(true);
        ArrayList arrayList = new ArrayList();
        addColorsToBackgroundColors(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            arrayList2.add(new ColorItem().withSolidColor(arrayList.get(i12)));
        }
        this.backgroundItemAdapter.r(arrayList2);
        this.backgroundRecyclerView.setAdapter(this.backgroundFastAdapter);
        this.backgroundFastAdapter.q0(new a(this));
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            if (this.backgroundFastAdapter.G(i13).color.equals(this.editQRActivity.backgroundColor)) {
                this.backgroundFastAdapter.i0(i13);
            }
        }
    }
}

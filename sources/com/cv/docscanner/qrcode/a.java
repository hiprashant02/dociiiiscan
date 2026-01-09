package com.cv.docscanner.qrcode;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.e;
import com.cv.docscanner.R;
import com.google.zxing.BarcodeFormat;
import java.util.ArrayList;
import java.util.List;
/* compiled from: FormatSelectorDialogFragment.java */
/* loaded from: classes2.dex */
public class a extends e {

    /* renamed from: a  reason: collision with root package name */
    private ArrayList<Integer> f12285a;

    /* renamed from: b  reason: collision with root package name */
    private d f12286b;

    /* compiled from: FormatSelectorDialogFragment.java */
    /* loaded from: classes2.dex */
    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (a.this.f12286b != null) {
                a.this.f12286b.x(a.this.f12285a);
            }
        }
    }

    /* compiled from: FormatSelectorDialogFragment.java */
    /* loaded from: classes2.dex */
    class c implements DialogInterface.OnMultiChoiceClickListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnMultiChoiceClickListener
        public void onClick(DialogInterface dialogInterface, int i10, boolean z10) {
            if (z10) {
                a.this.f12285a.add(Integer.valueOf(i10));
            } else if (a.this.f12285a.contains(Integer.valueOf(i10))) {
                a.this.f12285a.remove(a.this.f12285a.indexOf(Integer.valueOf(i10)));
            }
        }
    }

    /* compiled from: FormatSelectorDialogFragment.java */
    /* loaded from: classes2.dex */
    public interface d {
        void x(ArrayList<Integer> arrayList);
    }

    public static a s(d dVar, ArrayList<Integer> arrayList) {
        a aVar = new a();
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        aVar.f12285a = new ArrayList<>(arrayList);
        aVar.f12286b = dVar;
        return aVar;
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }

    @Override // androidx.fragment.app.e
    public Dialog onCreateDialog(Bundle bundle) {
        if (this.f12285a != null && this.f12286b != null) {
            List<BarcodeFormat> list = com.cv.docscanner.qrcode.b.f12290l;
            String[] strArr = new String[list.size()];
            boolean[] zArr = new boolean[list.size()];
            int i10 = 0;
            for (BarcodeFormat barcodeFormat : list) {
                strArr[i10] = barcodeFormat.toString();
                if (this.f12285a.contains(Integer.valueOf(i10))) {
                    zArr[i10] = true;
                } else {
                    zArr[i10] = false;
                }
                i10++;
            }
            bb.b bVar = new bb.b(getActivity());
            bVar.t(R.string.choose_formats).j(strArr, zArr, new c()).p(R.string.ok_button, new b()).k(R.string.cancel_button, new DialogInterface$OnClickListenerC0275a());
            return bVar.a();
        }
        dismiss();
        return null;
    }

    /* compiled from: FormatSelectorDialogFragment.java */
    /* renamed from: com.cv.docscanner.qrcode.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class DialogInterface$OnClickListenerC0275a implements DialogInterface.OnClickListener {
        DialogInterface$OnClickListenerC0275a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
        }
    }
}

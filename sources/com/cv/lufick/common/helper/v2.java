package com.cv.lufick.common.helper;

import android.graphics.Color;
import com.cv.docscanner.R;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: NewColorPickerDialog.java */
/* loaded from: classes2.dex */
public class v2 {

    /* renamed from: a  reason: collision with root package name */
    private static int f13609a = 255;

    /* compiled from: NewColorPickerDialog.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(int i10);
    }

    public static void b(int i10, androidx.fragment.app.w wVar, b bVar) {
        if (f13609a != Color.alpha(i10)) {
            f13609a = LoaderCallbackInterface.INIT_FAILED;
        }
        com.jaredrummler.android.colorpicker.c a10 = com.jaredrummler.android.colorpicker.c.z().f(R.string.color_picker).g(0).e(0).d(Color.argb(f13609a, Color.red(i10), Color.green(i10), Color.blue(i10))).i(true).j(true).a();
        a10.F(new a(bVar));
        a10.show(wVar, "Color Picker Dialog Tag");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewColorPickerDialog.java */
    /* loaded from: classes2.dex */
    public class a implements gf.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f13610a;

        a(b bVar) {
            this.f13610a = bVar;
        }

        @Override // gf.a
        public void a(int i10, int i11) {
            int unused = v2.f13609a = Color.alpha(i11);
            b bVar = this.f13610a;
            if (bVar != null) {
                bVar.a(i11);
            }
        }

        @Override // gf.a
        public void b(int i10) {
        }
    }
}

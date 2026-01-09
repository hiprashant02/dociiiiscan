package g5;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.model.ColorFilterRadioButtonListModel;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ColorOptionEnum;
import java.util.ArrayList;
import java.util.Set;
/* compiled from: ColorFilterHelper.java */
/* loaded from: classes2.dex */
public class x2 {
    private static ArrayList<ColorFilterRadioButtonListModel> c() {
        ArrayList<ColorFilterRadioButtonListModel> arrayList = new ArrayList<>();
        arrayList.add(new ColorFilterRadioButtonListModel(ColorOptionEnum.ORIGINAL, R.drawable.filter_original));
        arrayList.add(new ColorFilterRadioButtonListModel(ColorOptionEnum.NATIVE_COLOR_BRIGHTNESS_FILTER, R.drawable.filter_color_1));
        arrayList.add(new ColorFilterRadioButtonListModel(ColorOptionEnum.NATIVE_COLOR_FILTER, R.drawable.filter_color_2));
        arrayList.add(new ColorFilterRadioButtonListModel(ColorOptionEnum.NEW_BLACK_AND_WHITE, R.drawable.filter_black_w_1));
        arrayList.add(new ColorFilterRadioButtonListModel(ColorOptionEnum.BW_OPEN_CV_FILTER, R.drawable.filter_black_w_2));
        return arrayList;
    }

    public static int d(ColorOptionEnum colorOptionEnum) {
        for (int i10 = 0; i10 < c().size(); i10++) {
            if (c().get(i10).colorOptionEnum == colorOptionEnum) {
                return i10;
            }
        }
        return 0;
    }

    private static ColorOptionEnum e(ug.a<ColorFilterRadioButtonListModel> aVar) {
        Set v10 = ((yg.a) aVar.A(yg.a.class)).v();
        if (v10.size() > 0) {
            for (Object obj : v10) {
                if (obj instanceof ColorFilterRadioButtonListModel) {
                    return ((ColorFilterRadioButtonListModel) obj).colorOptionEnum;
                }
            }
            return null;
        }
        return null;
    }

    public static /* synthetic */ void f(ug.a aVar, y2 y2Var, MaterialDialog materialDialog, DialogAction dialogAction) {
        ColorOptionEnum e10 = e(aVar);
        if (e10 != null) {
            materialDialog.dismiss();
        }
        if (y2Var != null) {
            y2Var.a(e10);
        }
    }

    public static void h(Activity activity, ColorOptionEnum colorOptionEnum, y2 y2Var) {
        View inflate = activity.getLayoutInflater().inflate(R.layout.inflate_filter_view, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new GridLayoutManager(com.cv.lufick.common.helper.c.d(), 3));
        ug.a aVar = new ug.a();
        aVar.C0(c());
        aVar.z0(true);
        aVar.m0(false);
        aVar.y0(true);
        aVar.p0(false);
        recyclerView.setAdapter(aVar);
        int d10 = d(colorOptionEnum);
        sg.d A = aVar.A(yg.a.class);
        recyclerView.t1(d10);
        if (A instanceof yg.a) {
            yg.a aVar2 = (yg.a) A;
            aVar2.o();
            aVar2.z(d10, false);
        }
        new MaterialDialog.e(activity).f(false).o(inflate, false).L(R.string.select).K(new v2(aVar, y2Var)).p(new a()).E(R.string.close).I(new w2()).P();
    }

    /* compiled from: ColorFilterHelper.java */
    /* loaded from: classes2.dex */
    public class a implements DialogInterface.OnDismissListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
        }
    }
}

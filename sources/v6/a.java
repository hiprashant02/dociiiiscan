package v6;

import com.cv.docscanner.R;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.BlendTextureEnum;
import java.util.ArrayList;
/* compiled from: BlendModesData.java */
/* loaded from: classes2.dex */
public class a {
    public static ArrayList<i7.d> a() {
        ArrayList<i7.d> arrayList = new ArrayList<>();
        arrayList.add(i7.d.f44909f);
        BlendTextureEnum blendTextureEnum = BlendTextureEnum.MULTIPLY;
        arrayList.add(new i7.d(1, R.drawable.paper_texture_01, blendTextureEnum, 0.8f));
        arrayList.add(new i7.d(2, R.drawable.paper_texture_06, blendTextureEnum, 1.0f));
        BlendTextureEnum blendTextureEnum2 = BlendTextureEnum.DARKEN;
        arrayList.add(new i7.d(3, R.drawable.paper_texture_07, blendTextureEnum2, 1.0f));
        arrayList.add(new i7.d(4, R.drawable.paper_texture_08, blendTextureEnum, 0.75f));
        arrayList.add(new i7.d(5, R.drawable.paper_texture_09, blendTextureEnum, 0.4f));
        arrayList.add(new i7.d(6, R.drawable.paper_texture_02, BlendTextureEnum.NEGATION, 1.0f));
        arrayList.add(new i7.d(7, R.drawable.paper_texture_03, BlendTextureEnum.SUBTRACT, 0.8f));
        arrayList.add(new i7.d(8, R.drawable.paper_texture_04, blendTextureEnum2, 0.8f));
        arrayList.add(new i7.d(9, R.drawable.paper_texture_05, blendTextureEnum, 0.6f));
        arrayList.add(new i7.d(10, R.drawable.paper_texture_10, blendTextureEnum, 0.5f));
        return arrayList;
    }
}

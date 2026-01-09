package com.cv.docscanner.model;

import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import java.util.ArrayList;
import java.util.Arrays;
/* loaded from: classes2.dex */
public class OLanguageAllData {
    public static ArrayList<OtherLanguageModel> getAllOLData() {
        ArrayList<OtherLanguageModel> arrayList = new ArrayList<>();
        arrayList.add(new OtherLanguageModel("google01", "English", q3.e(R.string.english), true));
        arrayList.add(new OtherLanguageModel("google2", "German", "German", true));
        arrayList.add(new OtherLanguageModel("google3", "Romanian", "Romanian", true));
        arrayList.add(new OtherLanguageModel("google4", "Turkish", q3.e(R.string.turkish), true));
        arrayList.add(new OtherLanguageModel("google5", "Spanish", q3.e(R.string.spanish), true));
        arrayList.add(new OtherLanguageModel("google6", "Portuguese", q3.e(R.string.portuguese), true));
        arrayList.add(new OtherLanguageModel("google7", "Italian", q3.e(R.string.italian), true));
        arrayList.add(new OtherLanguageModel("google8", "French", q3.e(R.string.french), true));
        arrayList.add(new OtherLanguageModel("google9", "Dutch", q3.e(R.string.dutch), true));
        arrayList.add(new OtherLanguageModel("google10", "Swedish", q3.e(R.string.swedish), true));
        arrayList.add(new OtherLanguageModel("google11", "Finnish", q3.e(R.string.finnish), true));
        arrayList.add(new OtherLanguageModel("google12", "Danish", q3.e(R.string.danish), true));
        arrayList.add(new OtherLanguageModel("google13", "Norwegian", q3.e(R.string.norwegian), true));
        arrayList.add(new OtherLanguageModel("google14", "Hungarian", q3.e(R.string.hungarian), true));
        ArrayList arrayList2 = new ArrayList(Arrays.asList(com.cv.lufick.common.helper.c.d().getResources().getStringArray(R.array.ocr_engine_lanuage)));
        ArrayList arrayList3 = new ArrayList(Arrays.asList(com.cv.lufick.common.helper.c.d().getResources().getStringArray(R.array.ocr_engine_language_value)));
        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
            arrayList.add(new OtherLanguageModel(((String) arrayList3.get(i10)) + ".traineddata", (String) arrayList2.get(i10), (String) arrayList2.get(i10), false));
        }
        return arrayList;
    }
}

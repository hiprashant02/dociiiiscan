package com.cv.docscanner;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
/* loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.d {

    /* renamed from: a  reason: collision with root package name */
    private static final SparseIntArray f11007a;

    /* loaded from: classes.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        static final HashMap<String, Integer> f11008a;

        static {
            HashMap<String, Integer> hashMap = new HashMap<>(1);
            f11008a = hashMap;
            hashMap.put("layout/file_list_compact_0", Integer.valueOf((int) R.layout.file_list_compact));
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(1);
        f11007a = sparseIntArray;
        sparseIntArray.put(R.layout.file_list_compact, 1);
    }

    @Override // androidx.databinding.d
    public List<androidx.databinding.d> a() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.d
    public ViewDataBinding b(androidx.databinding.e eVar, View view, int i10) {
        int i11 = f11007a.get(i10);
        if (i11 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                if (i11 == 1) {
                    if ("layout/file_list_compact_0".equals(tag)) {
                        return new z4.b(eVar, view);
                    }
                    throw new IllegalArgumentException("The tag for file_list_compact is invalid. Received: " + tag);
                }
                return null;
            }
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.d
    public int c(String str) {
        Integer num;
        if (str == null || (num = a.f11008a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }
}

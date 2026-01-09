package com.microsoft.identity.common;

import android.os.Bundle;
import com.microsoft.identity.common.java.util.ported.PropertyBag;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class PropertyBagUtil {
    public static PropertyBag fromBundle(@NonNull Bundle bundle) {
        if (bundle != null) {
            PropertyBag propertyBag = new PropertyBag();
            for (String str : bundle.keySet()) {
                propertyBag.put(str, bundle.getSerializable(str));
            }
            return propertyBag;
        }
        throw new NullPointerException("bundle is marked non-null but is null");
    }

    public static Bundle toBundle(@NonNull PropertyBag propertyBag) {
        if (propertyBag != null) {
            Bundle bundle = new Bundle();
            for (String str : propertyBag.keySet()) {
                bundle.putSerializable(str, propertyBag.get(str));
            }
            return bundle;
        }
        throw new NullPointerException("propertyBag is marked non-null but is null");
    }
}

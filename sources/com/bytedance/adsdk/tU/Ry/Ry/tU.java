package com.bytedance.adsdk.tU.Ry.Ry;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class tU {
    private final List<eJ> Ry = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry(eJ eJVar) {
        this.Ry.add(eJVar);
    }

    public void Ry(Path path) {
        for (int size = this.Ry.size() - 1; size >= 0; size--) {
            com.bytedance.adsdk.tU.KN.KN.Ry(path, this.Ry.get(size));
        }
    }
}

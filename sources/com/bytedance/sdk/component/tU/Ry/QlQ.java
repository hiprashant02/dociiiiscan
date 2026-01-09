package com.bytedance.sdk.component.tU.Ry;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class QlQ extends fzd {
    List<String> Ry;
    List<String> tU;

    QlQ(List<String> list, List<String> list2) {
        this.Ry = list;
        this.tU = list2;
    }

    /* loaded from: classes.dex */
    public static final class Ry {
        private final List<String> Ry = new ArrayList();
        private final List<String> tU = new ArrayList();

        public Ry Ry(String str, String str2) {
            this.Ry.add(str);
            this.tU.add(str2);
            return this;
        }

        public QlQ Ry() {
            return new QlQ(this.Ry, this.tU);
        }
    }
}

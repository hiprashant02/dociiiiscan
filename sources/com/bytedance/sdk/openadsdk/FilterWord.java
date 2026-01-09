package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class FilterWord {
    private List<FilterWord> LbE;
    private String Ry;
    private String tU;
    private boolean zJ;

    public FilterWord(String str, String str2) {
        this.Ry = str;
        this.tU = str2;
    }

    public void addOption(FilterWord filterWord) {
        if (filterWord == null) {
            return;
        }
        if (this.LbE == null) {
            this.LbE = new ArrayList();
        }
        this.LbE.add(filterWord);
    }

    public boolean equals(Object obj) {
        if (obj instanceof FilterWord) {
            FilterWord filterWord = (FilterWord) obj;
            if (filterWord.getId().equals(getId()) && filterWord.getName().equals(getName())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public String getId() {
        return this.Ry;
    }

    public boolean getIsSelected() {
        return this.zJ;
    }

    public String getName() {
        return this.tU;
    }

    public List<FilterWord> getOptions() {
        return this.LbE;
    }

    public boolean hasSecondOptions() {
        List<FilterWord> list = this.LbE;
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    public boolean isValid() {
        if (!TextUtils.isEmpty(this.Ry) && !TextUtils.isEmpty(this.tU)) {
            return true;
        }
        return false;
    }

    public void setId(String str) {
        this.Ry = str;
    }

    public void setIsSelected(boolean z10) {
        this.zJ = z10;
    }

    public void setName(String str) {
        this.tU = str;
    }

    public FilterWord() {
    }
}

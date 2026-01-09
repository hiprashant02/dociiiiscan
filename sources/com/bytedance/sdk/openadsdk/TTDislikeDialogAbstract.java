package com.bytedance.sdk.openadsdk;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.zJ.BOt;
import java.util.List;
/* loaded from: classes.dex */
public abstract class TTDislikeDialogAbstract extends Dialog implements BOt.tU {
    private View LbE;
    private String QlQ;
    protected String Ry;
    protected List<FilterWord> tU;
    protected final BOt zJ;

    public TTDislikeDialogAbstract(Context context) {
        super(context);
        BOt bOt = new BOt();
        this.zJ = bOt;
        bOt.Ry(this);
    }

    public void destroy() {
        BOt bOt = this.zJ;
        if (bOt != null) {
            bOt.Ry();
        }
    }

    public BOt getDislikeManager() {
        return this.zJ;
    }

    public abstract ViewGroup.LayoutParams getLayoutParams();

    public abstract View getLayoutView();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View layoutView = getLayoutView();
        this.LbE = layoutView;
        if (layoutView == null) {
            AC.tU("getLayoutView,layout  may be abnormal, please check");
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        View view = this.LbE;
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        }
        setContentView(view, layoutParams);
    }

    public void onSuggestionSubmit(String str) {
        BOt bOt = this.zJ;
        if (bOt != null) {
            bOt.zJ(str);
        }
    }

    public void setMaterialMeta(String str, List<FilterWord> list) {
        this.Ry = str;
        this.tU = list;
        this.zJ.Ry(str);
        this.zJ.Ry(this.tU);
    }

    public TTDislikeDialogAbstract(Context context, int i10, String str) {
        super(context, i10);
        this.QlQ = str;
        BOt bOt = new BOt();
        this.zJ = bOt;
        bOt.Ry(this);
    }
}

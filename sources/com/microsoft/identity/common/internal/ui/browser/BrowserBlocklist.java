package com.microsoft.identity.common.internal.ui.browser;

import com.microsoft.identity.common.logging.Logger;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes4.dex */
public class BrowserBlocklist {
    private static final String TAG = "BrowserBlocklist";
    private List<Browser> mBrowsers;

    public BrowserBlocklist(Browser... browserArr) {
        this.mBrowsers = Arrays.asList(browserArr);
    }

    public boolean matches(Browser browser) {
        String str = TAG + ":matches";
        for (Browser browser2 : this.mBrowsers) {
            if (browser2.equals(browser)) {
                Logger.verbose(str, "The target browser is in the block list.");
                return true;
            }
        }
        return false;
    }
}

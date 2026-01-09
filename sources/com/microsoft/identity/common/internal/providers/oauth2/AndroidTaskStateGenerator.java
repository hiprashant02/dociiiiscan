package com.microsoft.identity.common.internal.providers.oauth2;

import com.microsoft.identity.common.java.providers.oauth2.DefaultStateGenerator;
import com.microsoft.identity.common.logging.Logger;
import java.util.Locale;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class AndroidTaskStateGenerator extends DefaultStateGenerator {
    private static final String SPLITTER = ":";
    private static final String TAG = "AndroidTaskStateGenerator";
    private int taskId;

    public AndroidTaskStateGenerator(int i10) {
        this.taskId = i10;
    }

    public static int getTaskFromState(String str) {
        String[] split = str.split(SPLITTER);
        if (split.length < 2) {
            return 0;
        }
        try {
            return Integer.parseInt(split[0]);
        } catch (NumberFormatException e10) {
            Logger.error("AndroidTaskStateGenerator:getTaskFromState", "Unable to parse state", e10);
            return 0;
        }
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.DefaultStateGenerator, com.microsoft.identity.common.java.providers.oauth2.IStateGenerator
    @NonNull
    public String generate() {
        return String.format(Locale.US, "%d%s%s", Integer.valueOf(this.taskId), SPLITTER, super.generate());
    }

    public int getTaskId() {
        return this.taskId;
    }
}

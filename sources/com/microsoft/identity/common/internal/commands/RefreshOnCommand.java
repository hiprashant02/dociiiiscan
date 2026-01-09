package com.microsoft.identity.common.internal.commands;

import android.util.Log;
import com.microsoft.identity.common.java.commands.BaseCommand;
import com.microsoft.identity.common.java.commands.parameters.CommandParameters;
import com.microsoft.identity.common.java.commands.parameters.SilentTokenCommandParameters;
import com.microsoft.identity.common.java.controllers.BaseController;
import com.microsoft.identity.common.java.providers.oauth2.TokenResult;
import com.microsoft.identity.common.java.result.VoidResult;
import com.microsoft.identity.common.logging.Logger;
/* loaded from: classes4.dex */
public class RefreshOnCommand extends BaseCommand<VoidResult> {
    private static final String TAG = "RefreshOnCommand";

    public RefreshOnCommand(CommandParameters commandParameters, BaseController baseController, String str) {
        super(commandParameters, baseController, new RefreshOnCallback(), str);
    }

    @Override // com.microsoft.identity.common.java.commands.BaseCommand, com.microsoft.identity.common.java.commands.ICommand
    public boolean isEligibleForCaching() {
        return false;
    }

    @Override // com.microsoft.identity.common.java.commands.ICommand
    public boolean isEligibleForEstsTelemetry() {
        return false;
    }

    @Override // com.microsoft.identity.common.java.commands.BaseCommand, com.microsoft.identity.common.java.commands.ICommand
    public VoidResult execute() {
        StringBuilder sb2 = new StringBuilder();
        String str = TAG;
        sb2.append(str);
        sb2.append(":execute");
        String sb3 = sb2.toString();
        BaseController defaultController = getDefaultController();
        Logger.verbose(sb3, "Executing with controller: " + defaultController.getClass().getSimpleName());
        TokenResult renewAccessToken = defaultController.renewAccessToken((SilentTokenCommandParameters) getParameters());
        if (!renewAccessToken.getSuccess()) {
            Log.e(str, renewAccessToken.getErrorResponse().getError());
        }
        return new VoidResult();
    }
}

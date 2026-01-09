package com.microsoft.identity.common.internal.commands;

import com.microsoft.identity.common.internal.logging.Logger;
import com.microsoft.identity.common.java.cache.ICacheRecord;
import com.microsoft.identity.common.java.commands.BaseCommand;
import com.microsoft.identity.common.java.commands.CommandCallback;
import com.microsoft.identity.common.java.commands.parameters.CommandParameters;
import com.microsoft.identity.common.java.controllers.BaseController;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public class GetCurrentAccountCommand extends BaseCommand<List<ICacheRecord>> {
    private static final String TAG = "GetCurrentAccountCommand";

    public GetCurrentAccountCommand(CommandParameters commandParameters, BaseController baseController, CommandCallback commandCallback, String str) {
        super(commandParameters, baseController, commandCallback, str);
    }

    @Override // com.microsoft.identity.common.java.commands.BaseCommand
    protected boolean canEqual(Object obj) {
        return obj instanceof GetCurrentAccountCommand;
    }

    @Override // com.microsoft.identity.common.java.commands.BaseCommand
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof GetCurrentAccountCommand) && ((GetCurrentAccountCommand) obj).canEqual(this) && super.equals(obj)) {
            return true;
        }
        return false;
    }

    @Override // com.microsoft.identity.common.java.commands.BaseCommand
    public int hashCode() {
        return super.hashCode();
    }

    @Override // com.microsoft.identity.common.java.commands.ICommand
    public boolean isEligibleForEstsTelemetry() {
        return true;
    }

    public GetCurrentAccountCommand(CommandParameters commandParameters, List<BaseController> list, CommandCallback commandCallback, String str) {
        super(commandParameters, list, commandCallback, str);
    }

    @Override // com.microsoft.identity.common.java.commands.BaseCommand, com.microsoft.identity.common.java.commands.ICommand
    public List<ICacheRecord> execute() {
        String str = TAG + ":execute";
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < getControllers().size(); i10++) {
            BaseController baseController = getControllers().get(i10);
            Logger.verbose(str, "Executing with controller: " + baseController.getClass().getSimpleName());
            arrayList.addAll(baseController.getCurrentAccount(getParameters()));
        }
        return arrayList;
    }
}

package com.microsoft.identity.common.internal.commands;

import com.microsoft.identity.common.internal.logging.Logger;
import com.microsoft.identity.common.java.commands.BaseCommand;
import com.microsoft.identity.common.java.commands.CommandCallback;
import com.microsoft.identity.common.java.commands.parameters.GenerateShrCommandParameters;
import com.microsoft.identity.common.java.controllers.BaseController;
import com.microsoft.identity.common.java.exception.BaseException;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.exception.UiRequiredException;
import com.microsoft.identity.common.java.result.GenerateShrResult;
import java.util.List;
/* loaded from: classes4.dex */
public class GenerateShrCommand extends BaseCommand<GenerateShrResult> {
    private static final String TAG = "GenerateShrCommand";

    /* loaded from: classes4.dex */
    public static abstract class GenerateShrCommandBuilder<C extends GenerateShrCommand, B extends GenerateShrCommandBuilder<C, B>> extends BaseCommand.BaseCommandBuilder<GenerateShrResult, C, B> {
        @Override // com.microsoft.identity.common.java.commands.BaseCommand.BaseCommandBuilder
        public abstract C build();

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.microsoft.identity.common.java.commands.BaseCommand.BaseCommandBuilder
        public abstract B self();

        @Override // com.microsoft.identity.common.java.commands.BaseCommand.BaseCommandBuilder
        public String toString() {
            return "GenerateShrCommand.GenerateShrCommandBuilder(super=" + super.toString() + ")";
        }
    }

    /* loaded from: classes4.dex */
    private static final class GenerateShrCommandBuilderImpl extends GenerateShrCommandBuilder<GenerateShrCommand, GenerateShrCommandBuilderImpl> {
        private GenerateShrCommandBuilderImpl() {
        }

        @Override // com.microsoft.identity.common.internal.commands.GenerateShrCommand.GenerateShrCommandBuilder, com.microsoft.identity.common.java.commands.BaseCommand.BaseCommandBuilder
        public GenerateShrCommand build() {
            return new GenerateShrCommand(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.microsoft.identity.common.internal.commands.GenerateShrCommand.GenerateShrCommandBuilder, com.microsoft.identity.common.java.commands.BaseCommand.BaseCommandBuilder
        public GenerateShrCommandBuilderImpl self() {
            return this;
        }
    }

    protected GenerateShrCommand(GenerateShrCommandBuilder<?, ?> generateShrCommandBuilder) {
        super(generateShrCommandBuilder);
    }

    public static GenerateShrCommandBuilder<?, ?> builder() {
        return new GenerateShrCommandBuilderImpl();
    }

    @Override // com.microsoft.identity.common.java.commands.BaseCommand
    protected boolean canEqual(Object obj) {
        return obj instanceof GenerateShrCommand;
    }

    @Override // com.microsoft.identity.common.java.commands.BaseCommand
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof GenerateShrCommand) && ((GenerateShrCommand) obj).canEqual(this) && super.equals(obj)) {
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
        return false;
    }

    public GenerateShrCommand(GenerateShrCommandParameters generateShrCommandParameters, List<BaseController> list, CommandCallback<GenerateShrResult, BaseException> commandCallback, String str) {
        super(generateShrCommandParameters, list, commandCallback, str);
    }

    @Override // com.microsoft.identity.common.java.commands.BaseCommand, com.microsoft.identity.common.java.commands.ICommand
    public GenerateShrResult execute() {
        String str = TAG + ":execute";
        GenerateShrCommandParameters generateShrCommandParameters = (GenerateShrCommandParameters) getParameters();
        GenerateShrResult generateShrResult = null;
        for (int i10 = 0; i10 < getControllers().size(); i10++) {
            BaseController baseController = getControllers().get(i10);
            Logger.verbose(str, "Executing with controller: " + baseController.getClass().getSimpleName());
            generateShrResult = baseController.generateSignedHttpRequest(generateShrCommandParameters);
            if (generateShrResult.getErrorCode() != null) {
                String errorCode = generateShrResult.getErrorCode();
                String errorMessage = generateShrResult.getErrorMessage();
                if ("no_account_found".equalsIgnoreCase(errorCode)) {
                    if (getControllers().size() <= i10 + 1) {
                        throw new UiRequiredException(errorCode, errorMessage);
                    }
                } else {
                    throw new ClientException(errorCode, errorMessage);
                }
            }
        }
        return generateShrResult;
    }
}

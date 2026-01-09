package com.microsoft.identity.common.java.commands;

import com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters;
import com.microsoft.identity.common.java.controllers.BaseController;
import com.microsoft.identity.common.java.controllers.ExceptionAdapter;
import com.microsoft.identity.common.java.exception.BaseException;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.opentelemetry.AttributeName;
import com.microsoft.identity.common.java.opentelemetry.OTelUtility;
import com.microsoft.identity.common.java.opentelemetry.SpanName;
import com.microsoft.identity.common.java.result.AcquireTokenResult;
import com.microsoft.identity.common.java.util.ported.PropertyBag;
import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.StatusCode;
import io.opentelemetry.context.Scope;
import java.util.List;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class InteractiveTokenCommand extends TokenCommand {
    private static final String TAG = "InteractiveTokenCommand";

    public InteractiveTokenCommand(@NonNull InteractiveTokenCommandParameters interactiveTokenCommandParameters, @NonNull BaseController baseController, @NonNull CommandCallback commandCallback, @NonNull String str) {
        super(interactiveTokenCommandParameters, baseController, commandCallback, str);
        if (interactiveTokenCommandParameters == null) {
            throw new NullPointerException("parameters is marked non-null but is null");
        }
        if (baseController == null) {
            throw new NullPointerException("controller is marked non-null but is null");
        }
        if (commandCallback == null) {
            throw new NullPointerException("callback is marked non-null but is null");
        }
        if (str == null) {
            throw new NullPointerException("publicApiId is marked non-null but is null");
        }
    }

    @Override // com.microsoft.identity.common.java.commands.TokenCommand, com.microsoft.identity.common.java.commands.BaseCommand
    protected boolean canEqual(Object obj) {
        return obj instanceof InteractiveTokenCommand;
    }

    @Override // com.microsoft.identity.common.java.commands.TokenCommand, com.microsoft.identity.common.java.commands.BaseCommand
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof InteractiveTokenCommand) && ((InteractiveTokenCommand) obj).canEqual(this) && super.equals(obj)) {
            return true;
        }
        return false;
    }

    @Override // com.microsoft.identity.common.java.commands.TokenCommand, com.microsoft.identity.common.java.commands.BaseCommand
    public int hashCode() {
        return super.hashCode();
    }

    @Override // com.microsoft.identity.common.java.commands.ICommand
    public boolean isEligibleForEstsTelemetry() {
        return true;
    }

    public void onFinishAuthorizationSession(int i10, int i11, @NonNull PropertyBag propertyBag) {
        if (propertyBag != null) {
            getDefaultController().onFinishAuthorizationSession(i10, i11, propertyBag);
            return;
        }
        throw new NullPointerException("data is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.commands.BaseCommand, com.microsoft.identity.common.java.commands.ICommand
    public AcquireTokenResult execute() {
        Span createSpanFromParent = OTelUtility.createSpanFromParent(SpanName.AcquireTokenInteractive.name(), getParameters().getSpanContext());
        createSpanFromParent.setAttribute(AttributeName.application_name.name(), getParameters().getApplicationName());
        createSpanFromParent.setAttribute(AttributeName.public_api_id.name(), getPublicApiId());
        try {
            Scope makeCurrent = createSpanFromParent.makeCurrent();
            if (getParameters() instanceof InteractiveTokenCommandParameters) {
                Logger.info(TAG + ":execute", "Executing interactive token command...");
                BaseController defaultController = getDefaultController();
                createSpanFromParent.setAttribute(AttributeName.controller_name.name(), defaultController.getClass().getSimpleName());
                AcquireTokenResult acquireToken = defaultController.acquireToken((InteractiveTokenCommandParameters) getParameters());
                if (acquireToken == null) {
                    createSpanFromParent.setStatus(StatusCode.ERROR, "empty result");
                } else if (acquireToken.getSucceeded().booleanValue()) {
                    createSpanFromParent.setStatus(StatusCode.OK);
                } else {
                    BaseException exceptionFromAcquireTokenResult = ExceptionAdapter.exceptionFromAcquireTokenResult(acquireToken, getParameters());
                    if (exceptionFromAcquireTokenResult != null) {
                        createSpanFromParent.recordException(exceptionFromAcquireTokenResult);
                        createSpanFromParent.setStatus(StatusCode.ERROR);
                    } else {
                        createSpanFromParent.setStatus(StatusCode.ERROR, "empty exception");
                    }
                }
                if (makeCurrent != null) {
                    makeCurrent.close();
                }
                return acquireToken;
            }
            throw new IllegalArgumentException("Invalid operation parameters");
        } catch (Throwable th2) {
            try {
                createSpanFromParent.setStatus(StatusCode.ERROR);
                createSpanFromParent.recordException(th2);
                throw th2;
            } finally {
                createSpanFromParent.end();
            }
        }
    }

    public InteractiveTokenCommand(@NonNull InteractiveTokenCommandParameters interactiveTokenCommandParameters, @NonNull List<BaseController> list, @NonNull CommandCallback commandCallback, @NonNull String str) {
        super(interactiveTokenCommandParameters, list, commandCallback, str);
        if (interactiveTokenCommandParameters == null) {
            throw new NullPointerException("parameters is marked non-null but is null");
        }
        if (list == null) {
            throw new NullPointerException("controllers is marked non-null but is null");
        }
        if (commandCallback == null) {
            throw new NullPointerException("callback is marked non-null but is null");
        }
        if (str == null) {
            throw new NullPointerException("publicApiId is marked non-null but is null");
        }
    }
}

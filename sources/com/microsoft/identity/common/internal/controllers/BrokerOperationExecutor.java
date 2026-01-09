package com.microsoft.identity.common.internal.controllers;

import android.os.Bundle;
import com.microsoft.identity.common.exception.BrokerCommunicationException;
import com.microsoft.identity.common.internal.broker.ipc.BrokerOperationBundle;
import com.microsoft.identity.common.internal.broker.ipc.IIpcStrategy;
import com.microsoft.identity.common.internal.logging.Logger;
import com.microsoft.identity.common.internal.telemetry.events.ApiEndEvent;
import com.microsoft.identity.common.internal.telemetry.events.ApiStartEvent;
import com.microsoft.identity.common.java.commands.parameters.CommandParameters;
import com.microsoft.identity.common.java.exception.BaseException;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.marker.CodeMarkerManager;
import com.microsoft.identity.common.java.marker.PerfConstants;
import com.microsoft.identity.common.java.opentelemetry.AttributeName;
import com.microsoft.identity.common.java.opentelemetry.OTelUtility;
import com.microsoft.identity.common.java.opentelemetry.SpanName;
import com.microsoft.identity.common.java.telemetry.Telemetry;
import com.microsoft.identity.common.java.util.StringUtil;
import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.StatusCode;
import io.opentelemetry.context.Scope;
import java.util.ArrayList;
import java.util.List;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class BrokerOperationExecutor {
    private static final String TAG = "BrokerOperationExecutor";
    private final List<IIpcStrategy> mStrategies;

    /* loaded from: classes4.dex */
    public interface BrokerOperation<T> {
        @NonNull
        T extractResultBundle(Bundle bundle);

        @NonNull
        BrokerOperationBundle getBundle();

        @NonNull
        String getMethodName();

        String getTelemetryApiId();

        void performPrerequisites(@NonNull IIpcStrategy iIpcStrategy);

        void putValueInSuccessEvent(@NonNull ApiEndEvent apiEndEvent, @NonNull T t10);
    }

    public BrokerOperationExecutor(@NonNull List<IIpcStrategy> list) {
        if (list != null) {
            this.mStrategies = list;
            return;
        }
        throw new NullPointerException("strategies is marked non-null but is null");
    }

    private <U> void emitOperationFailureEvent(@NonNull BrokerOperation<U> brokerOperation, BaseException baseException) {
        if (brokerOperation != null) {
            String telemetryApiId = brokerOperation.getTelemetryApiId();
            if (!StringUtil.isNullOrEmpty(telemetryApiId)) {
                Telemetry.emit(new ApiEndEvent().putException(baseException).putApiId(telemetryApiId));
                return;
            }
            return;
        }
        throw new NullPointerException("operation is marked non-null but is null");
    }

    private <T extends CommandParameters, U> void emitOperationStartEvent(T t10, @NonNull BrokerOperation<U> brokerOperation) {
        if (brokerOperation != null) {
            String telemetryApiId = brokerOperation.getTelemetryApiId();
            if (!StringUtil.isNullOrEmpty(telemetryApiId)) {
                Telemetry.emit(new ApiStartEvent().putProperties(t10).putApiId(telemetryApiId));
                return;
            }
            return;
        }
        throw new NullPointerException("operation is marked non-null but is null");
    }

    private <U> void emitOperationSuccessEvent(@NonNull BrokerOperation<U> brokerOperation, U u10) {
        if (brokerOperation != null) {
            String telemetryApiId = brokerOperation.getTelemetryApiId();
            if (telemetryApiId != null) {
                ApiEndEvent apiEndEvent = (ApiEndEvent) new ApiEndEvent().putApiId(telemetryApiId).isApiCallSuccessful(Boolean.TRUE);
                brokerOperation.putValueInSuccessEvent(apiEndEvent, u10);
                Telemetry.emit(apiEndEvent);
                return;
            }
            return;
        }
        throw new NullPointerException("operation is marked non-null but is null");
    }

    private <T> T performStrategy(@NonNull IIpcStrategy iIpcStrategy, @NonNull BrokerOperation<T> brokerOperation) {
        if (iIpcStrategy != null) {
            if (brokerOperation != null) {
                Logger.info(TAG + brokerOperation.getMethodName(), "Executing with IIpcStrategy: " + iIpcStrategy.getClass().getSimpleName());
                Span createSpan = OTelUtility.createSpan(SpanName.MSAL_PerformIpcStrategy.name());
                try {
                    Scope makeCurrent = createSpan.makeCurrent();
                    createSpan.setAttribute(AttributeName.ipc_strategy.name(), iIpcStrategy.getType().name());
                    brokerOperation.performPrerequisites(iIpcStrategy);
                    Bundle communicateToBroker = iIpcStrategy.communicateToBroker(brokerOperation.getBundle());
                    createSpan.setStatus(StatusCode.OK);
                    T extractResultBundle = brokerOperation.extractResultBundle(communicateToBroker);
                    if (makeCurrent != null) {
                        makeCurrent.close();
                    }
                    return extractResultBundle;
                } finally {
                }
            } else {
                throw new NullPointerException("operation is marked non-null but is null");
            }
        } else {
            throw new NullPointerException("strategy is marked non-null but is null");
        }
    }

    public <T extends CommandParameters, U> U execute(T t10, @NonNull BrokerOperation<U> brokerOperation) {
        if (brokerOperation != null) {
            CodeMarkerManager codeMarkerManager = CodeMarkerManager.getInstance();
            codeMarkerManager.markCode(PerfConstants.CodeMarkerConstants.BROKER_OPERATION_EXECUTION_START);
            String str = TAG + ":execute";
            emitOperationStartEvent(t10, brokerOperation);
            if (this.mStrategies.size() != 0) {
                ArrayList<BrokerCommunicationException> arrayList = new ArrayList();
                for (IIpcStrategy iIpcStrategy : this.mStrategies) {
                    try {
                        codeMarkerManager.markCode(PerfConstants.CodeMarkerConstants.BROKER_PROCESS_START);
                        U u10 = (U) performStrategy(iIpcStrategy, brokerOperation);
                        codeMarkerManager.markCode(PerfConstants.CodeMarkerConstants.BROKER_PROCESS_END);
                        emitOperationSuccessEvent(brokerOperation, u10);
                        return u10;
                    } catch (BrokerCommunicationException e10) {
                        arrayList.add(e10);
                    } catch (BaseException e11) {
                        emitOperationFailureEvent(brokerOperation, e11);
                        throw e11;
                    }
                }
                ClientException clientException = new ClientException("Failed to bind the service in broker app", "Unable to connect to the broker. Please refer to MSAL/Broker logs or suppressed exception (API 19+) for more details.");
                for (BrokerCommunicationException brokerCommunicationException : arrayList) {
                    com.microsoft.identity.common.logging.Logger.error(str, brokerCommunicationException.getMessage(), brokerCommunicationException);
                    clientException.addSuppressedException(brokerCommunicationException);
                }
                emitOperationFailureEvent(brokerOperation, clientException);
                throw clientException;
            }
            ClientException clientException2 = new ClientException("Failed to bind the service in broker app", "No strategies can be used to connect to the broker.");
            emitOperationFailureEvent(brokerOperation, clientException2);
            throw clientException2;
        }
        throw new NullPointerException("operation is marked non-null but is null");
    }
}

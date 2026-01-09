package com.microsoft.identity.common.java.opentelemetry;

import com.microsoft.identity.common.java.crypto.ICryptoFactory;
import com.microsoft.identity.common.java.exception.IErrorInformation;
import com.microsoft.identity.common.java.util.ThrowableUtil;
import io.opentelemetry.api.common.AttributeKey;
import io.opentelemetry.api.common.Attributes;
import io.opentelemetry.api.metrics.LongCounter;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class CryptoFactoryTelemetryHelper {
    private static final LongCounter sFailedCryptoOperationCount = OTelUtility.createLongCounter("failed_crypto_operation_count", "Number of failed crypto operations");

    private static String getCryptoOperationEventName(@NonNull CryptoObjectName cryptoObjectName, @NonNull String str) {
        if (cryptoObjectName != null) {
            if (str != null) {
                return cryptoObjectName.name() + "_" + str;
            }
            throw new NullPointerException("algorithm is marked non-null but is null");
        }
        throw new NullPointerException("operationName is marked non-null but is null");
    }

    public static <T> T performCryptoOperationAndUploadTelemetry(@NonNull CryptoObjectName cryptoObjectName, @NonNull String str, @NonNull ICryptoFactory iCryptoFactory, @NonNull ICryptoOperation<T> iCryptoOperation) {
        String str2;
        if (cryptoObjectName != null) {
            if (str != null) {
                if (iCryptoFactory != null) {
                    if (iCryptoOperation != null) {
                        try {
                            return iCryptoOperation.perform();
                        } catch (Exception e10) {
                            AttributeKey<String> stringKey = AttributeKey.stringKey(AttributeName.crypto_controller.name());
                            String name = iCryptoFactory.getTelemetryClassName().name();
                            AttributeKey<String> stringKey2 = AttributeKey.stringKey(AttributeName.crypto_operation.name());
                            String cryptoOperationEventName = getCryptoOperationEventName(cryptoObjectName, str);
                            AttributeKey<String> stringKey3 = AttributeKey.stringKey(AttributeName.error_type.name());
                            String simpleName = e10.getClass().getSimpleName();
                            AttributeKey<String> stringKey4 = AttributeKey.stringKey(AttributeName.error_code.name());
                            if (e10 instanceof IErrorInformation) {
                                str2 = ((IErrorInformation) e10).getErrorCode();
                            } else {
                                str2 = "N/A";
                            }
                            sFailedCryptoOperationCount.add(1L, Attributes.of(stringKey, name, stringKey2, cryptoOperationEventName, stringKey3, simpleName, stringKey4, str2, AttributeKey.stringKey(AttributeName.crypto_exception_stack_trace.name()), ThrowableUtil.getStackTraceAsString(e10)));
                            throw e10;
                        }
                    }
                    throw new NullPointerException("cryptoOperation is marked non-null but is null");
                }
                throw new NullPointerException("cryptoFactory is marked non-null but is null");
            }
            throw new NullPointerException("algorithmName is marked non-null but is null");
        }
        throw new NullPointerException("operationName is marked non-null but is null");
    }
}

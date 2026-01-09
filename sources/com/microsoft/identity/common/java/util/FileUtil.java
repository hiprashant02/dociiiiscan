package com.microsoft.identity.common.java.util;

import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.logging.Logger;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class FileUtil {
    private static final String TAG = "FileUtil";

    private FileUtil() {
    }

    public static void deleteFile(@NonNull File file) {
        if (file != null) {
            if (file.exists()) {
                StringBuilder sb2 = new StringBuilder();
                String str = TAG;
                sb2.append(str);
                sb2.append(":deleteKeyFile");
                Logger.verbose(sb2.toString(), "Delete File");
                if (!file.delete()) {
                    Logger.verbose(str + ":deleteKeyFile", "Failed to delete file.");
                    return;
                }
                return;
            }
            return;
        }
        throw new NullPointerException("file is marked non-null but is null");
    }

    public static byte[] readFromFile(@NonNull File file, int i10) {
        if (file != null) {
            if (!file.exists()) {
                return null;
            }
            try {
                Logger.verbose(TAG + ":readKeyData", "Reading data from a file");
                FileInputStream fileInputStream = new FileInputStream(file);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[i10];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read != -1) {
                        byteArrayOutputStream.write(bArr, 0, read);
                    } else {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        fileInputStream.close();
                        return byteArray;
                    }
                }
            } catch (IOException e10) {
                ClientException clientException = new ClientException("io_error", e10.getMessage(), e10);
                Logger.error(TAG + ":readKeyData", clientException.getErrorCode(), e10);
                throw clientException;
            }
        } else {
            throw new NullPointerException("file is marked non-null but is null");
        }
    }

    public static void writeDataToFile(@NonNull byte[] bArr, @NonNull File file) {
        if (bArr != null) {
            if (file != null) {
                Logger.verbose(TAG + ":writeKeyData", "Writing data to a file");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    fileOutputStream.write(bArr);
                    fileOutputStream.close();
                    return;
                } catch (IOException e10) {
                    ClientException clientException = new ClientException("io_error", e10.getMessage(), e10);
                    Logger.error(TAG + ":writeKeyData", clientException.getErrorCode(), e10);
                    throw clientException;
                }
            }
            throw new NullPointerException("file is marked non-null but is null");
        }
        throw new NullPointerException("data is marked non-null but is null");
    }
}

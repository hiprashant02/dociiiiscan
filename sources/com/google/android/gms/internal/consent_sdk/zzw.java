package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.os.Handler;
import android.util.JsonReader;
import android.util.JsonWriter;
import android.util.Log;
import android.webkit.WebSettings;
import com.google.android.ump.ConsentInformation;
import com.ironsource.b9;
import com.ironsource.ge;
import com.microsoft.identity.common.java.commands.SilentTokenCommand;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;
import java.util.concurrent.Executor;
import wb.a;
import wb.c;
import zendesk.core.Constants;
/* compiled from: com.google.android.ump:user-messaging-platform@@3.2.0 */
/* loaded from: classes3.dex */
public final class zzw {
    private final Application zza;
    private final Handler zzb;
    private final Executor zzc;
    private final zzaq zzd;
    private final zzbo zze;
    private final zzn zzf;
    private final zzz zzg;
    private final zze zzh;

    public zzw(Application application, zzad zzadVar, Handler handler, Executor executor, zzaq zzaqVar, zzbo zzboVar, zzn zznVar, zzz zzzVar, zze zzeVar) {
        this.zza = application;
        this.zzb = handler;
        this.zzc = executor;
        this.zzd = zzaqVar;
        this.zze = zzboVar;
        this.zzf = zznVar;
        this.zzg = zzzVar;
        this.zzh = zzeVar;
    }

    public static /* synthetic */ void zza(zzw zzwVar, Activity activity, c cVar, ConsentInformation.b bVar, ConsentInformation.a aVar) {
        try {
            a a10 = cVar.a();
            if (a10 == null || !a10.b()) {
                String zza = zzcm.zza(zzwVar.zza);
                Log.i("UserMessagingPlatform", "Use new ConsentDebugSettings.Builder().addTestDeviceHashedId(\"" + zza + "\") to set this as a debug device.");
            }
            zzab zza2 = new zzy(zzwVar.zzg, zzwVar.zzd(zzwVar.zzf.zzc(activity, cVar))).zza();
            zzaq zzaqVar = zzwVar.zzd;
            zzaqVar.zzg(zza2.zza);
            zzaqVar.zzi(zza2.zzb);
            zzwVar.zze.zzd(zza2.zzc);
            zzwVar.zzh.zza().execute(new zzu(zzwVar, bVar, zza2));
        } catch (zzg e10) {
            zzwVar.zzb.post(new zzr(aVar, e10));
        } catch (RuntimeException e11) {
            zzwVar.zzb.post(new zzs(aVar, new zzg(1, "Caught exception when trying to request consent info update: ".concat(String.valueOf(Log.getStackTraceString(e11))))));
        }
    }

    public static /* synthetic */ void zzb(zzw zzwVar, ConsentInformation.b bVar, zzab zzabVar) {
        Objects.requireNonNull(bVar);
        zzwVar.zzb.post(new zzt(bVar));
        if (zzabVar.zzb != ConsentInformation.PrivacyOptionsRequirementStatus.NOT_REQUIRED) {
            zzwVar.zze.zzc();
        }
    }

    private final zzcl zzd(zzcj zzcjVar) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://fundingchoicesmessages.google.com/a/consent").openConnection();
            httpURLConnection.setRequestProperty(Constants.USER_AGENT_HEADER_KEY, WebSettings.getDefaultUserAgent(this.zza));
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(SilentTokenCommand.ACQUIRE_TOKEN_SILENT_DEFAULT_TIMEOUT_MILLISECONDS);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream(), "UTF-8");
            JsonWriter jsonWriter = new JsonWriter(outputStreamWriter);
            jsonWriter.beginObject();
            String str = zzcjVar.zza;
            if (str != null) {
                jsonWriter.name("admob_app_id");
                jsonWriter.value(str);
            }
            zzcf zzcfVar = zzcjVar.zzb;
            if (zzcfVar != null) {
                jsonWriter.name("device_info");
                jsonWriter.beginObject();
                int i10 = zzcfVar.zzc;
                if (i10 != 1) {
                    jsonWriter.name("os_type");
                    int i11 = i10 - 1;
                    if (i11 != 0) {
                        if (i11 == 1) {
                            jsonWriter.value("ANDROID");
                        }
                    } else {
                        jsonWriter.value("UNKNOWN");
                    }
                }
                String str2 = zzcfVar.zza;
                if (str2 != null) {
                    jsonWriter.name(ge.B);
                    jsonWriter.value(str2);
                }
                Integer num = zzcfVar.zzb;
                if (num != null) {
                    jsonWriter.name("android_api_level");
                    jsonWriter.value(num);
                }
                jsonWriter.endObject();
            }
            String str3 = zzcjVar.zzc;
            if (str3 != null) {
                jsonWriter.name("language_code");
                jsonWriter.value(str3);
            }
            Boolean bool = zzcjVar.zzd;
            if (bool != null) {
                jsonWriter.name("tag_for_under_age_of_consent");
                jsonWriter.value(bool.booleanValue());
            }
            Map map = zzcjVar.zze;
            if (!map.isEmpty()) {
                jsonWriter.name("stored_infos_map");
                jsonWriter.beginObject();
                for (Map.Entry entry : map.entrySet()) {
                    jsonWriter.name((String) entry.getKey());
                    jsonWriter.value((String) entry.getValue());
                }
                jsonWriter.endObject();
            }
            zzch zzchVar = zzcjVar.zzf;
            if (zzchVar != null) {
                jsonWriter.name("screen_info");
                jsonWriter.beginObject();
                Integer num2 = zzchVar.zza;
                if (num2 != null) {
                    jsonWriter.name("width");
                    jsonWriter.value(num2);
                }
                Integer num3 = zzchVar.zzb;
                if (num3 != null) {
                    jsonWriter.name("height");
                    jsonWriter.value(num3);
                }
                Double d10 = zzchVar.zzc;
                if (d10 != null) {
                    jsonWriter.name("density");
                    jsonWriter.value(d10);
                }
                List<zzcg> list = zzchVar.zzd;
                if (!list.isEmpty()) {
                    jsonWriter.name("screen_insets");
                    jsonWriter.beginArray();
                    for (zzcg zzcgVar : list) {
                        jsonWriter.beginObject();
                        Integer num4 = zzcgVar.zza;
                        if (num4 != null) {
                            jsonWriter.name("top");
                            jsonWriter.value(num4);
                        }
                        Integer num5 = zzcgVar.zzb;
                        if (num5 != null) {
                            jsonWriter.name("left");
                            jsonWriter.value(num5);
                        }
                        Integer num6 = zzcgVar.zzc;
                        if (num6 != null) {
                            jsonWriter.name("right");
                            jsonWriter.value(num6);
                        }
                        Integer num7 = zzcgVar.zzd;
                        if (num7 != null) {
                            jsonWriter.name("bottom");
                            jsonWriter.value(num7);
                        }
                        jsonWriter.endObject();
                    }
                    jsonWriter.endArray();
                }
                jsonWriter.endObject();
            }
            zzcd zzcdVar = zzcjVar.zzg;
            if (zzcdVar != null) {
                jsonWriter.name("app_info");
                jsonWriter.beginObject();
                String str4 = zzcdVar.zza;
                if (str4 != null) {
                    jsonWriter.name(b9.h.V);
                    jsonWriter.value(str4);
                }
                String str5 = zzcdVar.zzb;
                if (str5 != null) {
                    jsonWriter.name("publisher_display_name");
                    jsonWriter.value(str5);
                }
                String str6 = zzcdVar.zzc;
                if (str6 != null) {
                    jsonWriter.name("version");
                    jsonWriter.value(str6);
                }
                jsonWriter.endObject();
            }
            zzci zzciVar = zzcjVar.zzh;
            if (zzciVar != null) {
                jsonWriter.name("sdk_info");
                jsonWriter.beginObject();
                String str7 = zzciVar.zza;
                if (str7 != null) {
                    jsonWriter.name("version");
                    jsonWriter.value(str7);
                }
                jsonWriter.endObject();
            }
            List<zzce> list2 = zzcjVar.zzi;
            if (!list2.isEmpty()) {
                jsonWriter.name("debug_params");
                jsonWriter.beginArray();
                for (zzce zzceVar : list2) {
                    switch (zzceVar.ordinal()) {
                        case 0:
                            jsonWriter.value("DEBUG_PARAM_UNKNOWN");
                            break;
                        case 1:
                            jsonWriter.value("ALWAYS_SHOW");
                            break;
                        case 2:
                            jsonWriter.value("GEO_OVERRIDE_EEA");
                            break;
                        case 3:
                            jsonWriter.value("GEO_OVERRIDE_REGULATED_US_STATE");
                            break;
                        case 4:
                            jsonWriter.value("GEO_OVERRIDE_OTHER");
                            break;
                        case 5:
                            jsonWriter.value("GEO_OVERRIDE_NON_EEA");
                            break;
                        case 6:
                            jsonWriter.value("PREVIEWING_DEBUG_MESSAGES");
                            break;
                    }
                }
                jsonWriter.endArray();
            }
            jsonWriter.endObject();
            jsonWriter.close();
            outputStreamWriter.close();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                String headerField = httpURLConnection.getHeaderField("x-ump-using-header");
                if (headerField != null) {
                    zzcl zza = zzcl.zza(new JsonReader(new StringReader(headerField)));
                    zza.zza = new Scanner(httpURLConnection.getInputStream()).useDelimiter("\\A").next();
                    return zza;
                }
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                bufferedReader.readLine();
                JsonReader jsonReader = new JsonReader(bufferedReader);
                zzcl zza2 = zzcl.zza(jsonReader);
                jsonReader.close();
                bufferedReader.close();
                return zza2;
            }
            throw new IOException("Http error code - " + responseCode + ".\n" + new Scanner(httpURLConnection.getErrorStream()).useDelimiter("\\A").next());
        } catch (SocketTimeoutException e10) {
            throw new zzg(4, "The server timed out.", e10);
        } catch (IOException e11) {
            throw new zzg(2, "Error making request.", e11);
        }
    }

    public final void zzc(Activity activity, c cVar, ConsentInformation.b bVar, ConsentInformation.a aVar) {
        this.zzc.execute(new zzv(this, activity, cVar, bVar, aVar));
    }
}

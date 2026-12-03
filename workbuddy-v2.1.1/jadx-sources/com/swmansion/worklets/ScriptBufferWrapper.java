package com.swmansion.worklets;

import ai.workbuddy.mobile.MainApplication;
import android.content.Context;
import android.content.res.AssetManager;
import com.facebook.jni.HybridData;
import com.facebook.react.runtime.ReactHostImpl;
import defpackage.e82;
import defpackage.gy2;
import defpackage.ij;
import defpackage.k60;
import defpackage.w82;
import defpackage.yx2;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0003H\u0082 J\u0019\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0082 R\u0010\u0010\b\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/swmansion/worklets/ScriptBufferWrapper;", "", "uri", "", "context", "Landroid/content/Context;", "<init>", "(Ljava/lang/String;Landroid/content/Context;)V", "mHybridData", "Lcom/facebook/jni/HybridData;", "initHybridFromAssets", "assetManager", "Landroid/content/res/AssetManager;", "assetURL", "initHybridFromFile", "fileName", "sourceURL", "Companion", "react-native-worklets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ScriptBufferWrapper {
    private static final int CONNECT_TIMEOUT_MS = 5000;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DEV_BUNDLE_FILE_NAME = "WorkletsDevBundle.js";
    private static final int READ_TIMEOUT_MS = 60000;
    private final HybridData mHybridData;

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\nH\u0002J \u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/swmansion/worklets/ScriptBufferWrapper$Companion;", "", "<init>", "()V", "DEV_BUNDLE_FILE_NAME", "", "CONNECT_TIMEOUT_MS", "", "READ_TIMEOUT_MS", "reactNativeDownloadedBundleFile", "Ljava/io/File;", "context", "Landroid/content/Context;", "downloadScriptToFile", "", "url", "outputFile", "serverErrorMessage", "statusCode", "connection", "Ljava/net/HttpURLConnection;", "parseMetroError", "body", "react-native-worklets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void downloadScriptToFile(String url, File outputFile) {
            URLConnection openConnection = new URL(url).openConnection();
            openConnection.getClass();
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            httpURLConnection.setConnectTimeout(ScriptBufferWrapper.CONNECT_TIMEOUT_MS);
            httpURLConnection.setReadTimeout(60000);
            try {
                try {
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode != 200) {
                        throw new RuntimeException(serverErrorMessage(url, responseCode, httpURLConnection));
                    }
                    File file = new File(outputFile.getPath() + ".tmp");
                    try {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            try {
                                inputStream.getClass();
                                ij.g(inputStream, fileOutputStream, 8192);
                                fileOutputStream.close();
                                inputStream.close();
                                if (file.renameTo(outputFile)) {
                                    return;
                                }
                                throw new IOException("Couldn't rename " + file + " to " + outputFile);
                            } finally {
                            }
                        } finally {
                        }
                    } catch (SocketTimeoutException e) {
                        file.delete();
                        throw new RuntimeException("[Worklets] Timed out reading the worklets bundle from URL " + url + ".\n", e);
                    } catch (IOException e2) {
                        file.delete();
                        throw new RuntimeException("[Worklets] Failed to store worklets bundle from URL " + url + ": " + e2.getMessage(), e2);
                    }
                } catch (SocketTimeoutException e3) {
                    throw new RuntimeException("[Worklets] Timed out waiting for the development server.\n", e3);
                } catch (IOException e4) {
                    throw new RuntimeException("[Worklets] Could not connect to development server.\n", e4);
                }
            } finally {
                httpURLConnection.disconnect();
            }
        }

        private final String parseMetroError(String body) {
            if (body == null || body.length() == 0) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(body);
                String string = jSONObject.getString("filename");
                string.getClass();
                String b1 = yx2.b1(string, '/');
                return jSONObject.getString("message") + "\n  at " + b1 + ":" + jSONObject.getInt("lineNumber") + ":" + jSONObject.getInt("column");
            } catch (JSONException unused) {
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final File reactNativeDownloadedBundleFile(Context context) {
            e82 e82Var;
            k60 k60Var;
            String a;
            Context applicationContext = context.getApplicationContext();
            MainApplication mainApplication = applicationContext instanceof MainApplication ? (MainApplication) applicationContext : null;
            if (mainApplication != null && (e82Var = (e82) mainApplication.h.getValue()) != null && (k60Var = ((ReactHostImpl) e82Var).f) != null && (a = k60Var.a()) != null) {
                File file = new File(a);
                if (file.exists()) {
                    return file;
                }
            }
            return null;
        }

        private final String serverErrorMessage(String url, int statusCode, HttpURLConnection connection) {
            String str;
            try {
                InputStream errorStream = connection.getErrorStream();
                if (errorStream != null) {
                    try {
                        byte[] H = ij.H(errorStream);
                        Charset charset = StandardCharsets.UTF_8;
                        charset.getClass();
                        str = new String(H, charset);
                        errorStream.close();
                    } finally {
                    }
                } else {
                    str = null;
                }
                String parseMetroError = parseMetroError(str);
                if (parseMetroError != null) {
                    return "[Worklets] ".concat(parseMetroError);
                }
                return "[Worklets] The development server returned response error code: " + statusCode + "\n\nURL: " + url + "\n\nBody:\n" + str;
            } catch (IOException e) {
                return "[Worklets] The development server returned response error code: " + statusCode + "\n\nURL: " + url + "\n\nBody could not be read: " + e.getMessage();
            }
        }
    }

    public ScriptBufferWrapper(String str, Context context) {
        HybridData initHybridFromFile;
        context.getClass();
        if (str == null) {
            w82.r("[Worklets] No script URL provided. Make sure the packager is running or you have embedded a JS bundle in your application bundle.");
            throw null;
        }
        if (gy2.D0(str, "file://", false)) {
            String substring = str.substring(7);
            initHybridFromFile = initHybridFromFile(substring, substring);
        } else if (gy2.D0(str, "assets://", false)) {
            String substring2 = str.substring(9);
            AssetManager assets = context.getAssets();
            assets.getClass();
            initHybridFromFile = initHybridFromAssets(assets, substring2);
        } else if (gy2.D0(str, "/", false)) {
            initHybridFromFile = initHybridFromFile(str, str);
        } else {
            Companion companion = INSTANCE;
            File reactNativeDownloadedBundleFile = companion.reactNativeDownloadedBundleFile(context);
            if (reactNativeDownloadedBundleFile == null) {
                reactNativeDownloadedBundleFile = new File(context.getCacheDir(), DEV_BUNDLE_FILE_NAME);
                companion.downloadScriptToFile(str, reactNativeDownloadedBundleFile);
            }
            String absolutePath = reactNativeDownloadedBundleFile.getAbsolutePath();
            absolutePath.getClass();
            initHybridFromFile = initHybridFromFile(absolutePath, str);
        }
        this.mHybridData = initHybridFromFile;
    }

    private final native HybridData initHybridFromAssets(AssetManager assetManager, String assetURL);

    private final native HybridData initHybridFromFile(String fileName, String sourceURL);
}

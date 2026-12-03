package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.preference.PreferenceManager;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hw1 {
    public static String c;
    public final Context a;
    public final SharedPreferences b;

    static {
        new LinkedHashMap();
    }

    public hw1(Context context) {
        context.getClass();
        this.a = context;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        defaultSharedPreferences.getClass();
        this.b = defaultSharedPreferences;
        context.getPackageName().getClass();
        c = null;
    }

    public final String a() {
        String str;
        String str2 = c;
        if (str2 != null) {
            return str2;
        }
        String string = this.b.getString("debug_http_host", null);
        if (string != null && string.length() != 0) {
            return string;
        }
        is1 is1Var = is1.r;
        Context context = this.a;
        context.getClass();
        is1 is1Var2 = is1.j;
        int integer = context.getResources().getInteger(R.integer.react_native_dev_server_port);
        if (is1Var2.q().length() > 0) {
            str = is1Var2.q();
        } else {
            String str3 = Build.FINGERPRINT;
            str3.getClass();
            str = yx2.F0(str3, "vbox") ? "10.0.3.2" : (yx2.F0(str3, "generic") || gy2.D0(str3, "google/sdk_gphone", false)) ? "10.0.2.2" : "localhost";
        }
        String format = String.format(Locale.US, "%s:%d", Arrays.copyOf(new Object[]{str, Integer.valueOf(integer)}, 2));
        if (format.equals("localhost")) {
            context.getClass();
            int integer2 = context.getResources().getInteger(R.integer.react_native_dev_server_port);
            wg0.t("hw1", "You seem to be running on device. Run '" + st2.e(integer2, integer2, "adb reverse tcp:", " tcp:") + "' to forward the debug server's port to the device.");
        }
        c = format;
        return format;
    }
}

package expo.modules.constants;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import defpackage.ad0;
import defpackage.iq2;
import defpackage.tj1;
import defpackage.uj1;
import defpackage.vs;
import defpackage.wu1;
import defpackage.zo;
import expo.modules.interfaces.constants.ConstantsInterface;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@iq2(clazz = ConstantsInterface.class)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lexpo/modules/constants/ConstantsService;", "Lexpo/modules/interfaces/constants/ConstantsInterface;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "expo-constants_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public class ConstantsService implements ConstantsInterface {
    public final Context a;
    public final int b;
    public final String c;

    public ConstantsService(Context context) {
        context.getClass();
        this.a = context;
        Integer valueOf = Integer.valueOf(context.getResources().getIdentifier("status_bar_height", "dimen", "android"));
        this.b = (valueOf.intValue() <= 0 ? null : valueOf) != null ? (int) (context.getResources().getDimensionPixelSize(r0.intValue()) / (context.getResources().getDisplayMetrics().densityDpi / 160.0f)) : 0;
        String uuid = UUID.randomUUID().toString();
        uuid.getClass();
        this.c = uuid;
    }

    @Override // expo.modules.interfaces.constants.ConstantsInterface
    public final Map getConstants() {
        String str;
        Pair pair = new Pair("sessionId", this.c);
        Pair pair2 = new Pair("executionEnvironment", "bare");
        Pair pair3 = new Pair("statusBarHeight", Integer.valueOf(this.b));
        String str2 = Build.MODEL;
        str2.getClass();
        Pair pair4 = new Pair("deviceName", str2);
        Pair pair5 = new Pair("systemFonts", vs.P("normal", "notoserif", "sans-serif", "sans-serif-light", "sans-serif-thin", "sans-serif-condensed", "sans-serif-medium", "serif", "Roboto", "monospace"));
        String str3 = Build.VERSION.RELEASE;
        str3.getClass();
        Pair pair6 = new Pair("systemVersion", str3);
        try {
            InputStream open = this.a.getAssets().open("app.config");
            try {
                open.getClass();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(open, zo.a), 8192);
                try {
                    str = wu1.J(bufferedReader);
                    bufferedReader.close();
                    open.close();
                } finally {
                }
            } finally {
            }
        } catch (FileNotFoundException unused) {
            str = null;
            return tj1.n0(pair, pair2, pair3, pair4, pair5, pair6, new Pair("manifest", str), new Pair("platform", uj1.k0(new Pair("android", ad0.h))));
        } catch (Exception e) {
            Log.e("ConstantsService", "Error reading embedded app config", e);
            str = null;
            return tj1.n0(pair, pair2, pair3, pair4, pair5, pair6, new Pair("manifest", str), new Pair("platform", uj1.k0(new Pair("android", ad0.h))));
        }
        return tj1.n0(pair, pair2, pair3, pair4, pair5, pair6, new Pair("manifest", str), new Pair("platform", uj1.k0(new Pair("android", ad0.h))));
    }
}

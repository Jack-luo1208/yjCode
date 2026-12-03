package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class g3 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ Activity i;

    public /* synthetic */ g3(Activity activity, int i) {
        this.h = i;
        this.i = activity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.app.Activity, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.reflect.Field] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.reflect.Field] */
    @Override // java.lang.Runnable
    public final void run() {
        Activity activity;
        Object obj;
        Application application;
        boolean z;
        h3 h3Var;
        int i = this.h;
        ?? r3 = this.i;
        switch (i) {
            case 0:
                if (!r3.isFinishing()) {
                    Handler handler = i3.g;
                    Method method = i3.f;
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 < 28) {
                        ?? r5 = 26;
                        if (((i2 != 26 && i2 != 27) || method != null) && (i3.e != null || i3.d != null)) {
                            try {
                                Object obj2 = i3.c.get(r3);
                                if (obj2 != null && (obj = i3.b.get(r3)) != null) {
                                    Application application2 = r3.getApplication();
                                    h3 h3Var2 = new h3(r3);
                                    application2.registerActivityLifecycleCallbacks(h3Var2);
                                    handler.post(new u(h3Var2, obj2, 2, false));
                                    ?? r2 = (i2 == 26 || i2 == 27) ? 1 : 0;
                                    try {
                                        if (r2 != 0) {
                                            try {
                                                Boolean bool = Boolean.FALSE;
                                                r5 = application2;
                                                r3 = 0;
                                                r2 = h3Var2;
                                                activity = r3;
                                                method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                            } catch (Throwable th) {
                                                th = th;
                                                activity = r3;
                                                application = application2;
                                                h3Var = h3Var2;
                                                z = false;
                                                handler.post(new u(application, h3Var, 3, z));
                                                throw th;
                                            }
                                        } else {
                                            activity = r3;
                                            r5 = application2;
                                            r2 = h3Var2;
                                            r3 = 0;
                                            activity.recreate();
                                        }
                                        try {
                                            handler.post(new u(r5, r2, 3, r3));
                                            break;
                                        } catch (Throwable unused) {
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        h3Var = r2;
                                        z = r3;
                                        application = r5;
                                    }
                                }
                            } catch (Throwable unused2) {
                            }
                        }
                        activity = r3;
                        activity.recreate();
                        break;
                    } else {
                        r3.recreate();
                        break;
                    }
                }
                break;
            case 1:
                r3.getWindow().clearFlags(128);
                break;
            default:
                r3.getWindow().addFlags(128);
                break;
        }
    }
}

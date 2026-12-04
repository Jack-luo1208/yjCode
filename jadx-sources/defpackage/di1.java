package defpackage;

import android.os.Bundle;
import android.util.Log;
import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.ref.WeakReference;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class di1 {
    public final List a;

    public di1(List list) {
        this.a = list;
    }

    public static void b(di1 di1Var, String str) {
        di1Var.getClass();
        di1Var.a(bi1.Warn, str, null);
    }

    public final void a(bi1 bi1Var, String str, Throwable th) {
        char c;
        String str2;
        h10 h10Var = bi1.i;
        h10Var.getClass();
        switch (bi1Var.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
                break;
            case 4:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
                for (s21 s21Var : this.a) {
                    switch (s21Var.a) {
                        case 0:
                            String k = th != null ? st2.k(str, ". ", th.getMessage()) : str;
                            t21 t21Var = (t21) ((WeakReference) s21Var.b).get();
                            if (t21Var != null) {
                                switch (bi1Var.ordinal()) {
                                    case 0:
                                    case 2:
                                        str2 = "ExpoModulesCoreJSLogger.onNewTrace";
                                        break;
                                    case 1:
                                    case 3:
                                        str2 = "ExpoModulesCoreJSLogger.onNewDebug";
                                        break;
                                    case 4:
                                        str2 = "ExpoModulesCoreJSLogger.onNewInfo";
                                        break;
                                    case BinaryTag.DOUBLE /* 5 */:
                                        str2 = "ExpoModulesCoreJSLogger.onNewWarning";
                                        break;
                                    case BinaryTag.LIST /* 6 */:
                                    case BinaryTag.MAP /* 7 */:
                                        str2 = "ExpoModulesCoreJSLogger.onNewError";
                                        break;
                                    default:
                                        ka1.a();
                                        continue;
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString("message", k);
                                t21Var.c(str2, bundle);
                                break;
                            } else {
                                break;
                            }
                        default:
                            String str3 = (String) s21Var.b;
                            if (kt1.a) {
                                h10Var.getClass();
                                switch (bi1Var.ordinal()) {
                                    case 0:
                                    case 1:
                                    case 2:
                                    case 3:
                                        c = 3;
                                        break;
                                    case 4:
                                        c = 4;
                                        break;
                                    case BinaryTag.DOUBLE /* 5 */:
                                        c = 5;
                                        break;
                                    case BinaryTag.LIST /* 6 */:
                                        c = 6;
                                        break;
                                    case BinaryTag.MAP /* 7 */:
                                        c = 7;
                                        break;
                                    default:
                                        ka1.a();
                                        continue;
                                }
                                if (c != 3) {
                                    if (c != 4) {
                                        if (c != 5) {
                                            if (c != 6) {
                                                if (c != 7) {
                                                    break;
                                                } else {
                                                    Log.e(str3, str, th);
                                                    break;
                                                }
                                            } else {
                                                Log.e(str3, str, th);
                                                break;
                                            }
                                        } else {
                                            Log.w(str3, str, th);
                                            break;
                                        }
                                    } else {
                                        Log.i(str3, str, th);
                                        break;
                                    }
                                } else {
                                    Log.d(str3, str, th);
                                    break;
                                }
                            } else {
                                StringBuilder h = jv1.h("[", bi1Var.h, "] ", str3, "\t");
                                h.append(str);
                                System.out.println((Object) h.toString());
                                if (th != null) {
                                    System.out.println((Object) st2.k(zk2.x(th), "\n", f73.Z(th)));
                                    break;
                                } else {
                                    break;
                                }
                            }
                    }
                }
                break;
            default:
                ka1.a();
                break;
        }
    }
}

package defpackage;

import android.os.Trace;
import expo.modules.kotlin.jni.JavaScriptObject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lnx;", "Lqn1;", "<init>", "()V", "Lun1;", "a", "()Lun1;", "expo-modules-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class nx extends qn1 {
    @Override // defpackage.qn1
    public final un1 a() {
        tn1 tn1Var;
        fj2 fj2Var;
        Object cj2Var;
        Object cj2Var2;
        Object cj2Var3;
        Object cj2Var4;
        Object cj2Var5;
        String str;
        gd gdVar;
        ji jiVar;
        Object cj2Var6;
        Trace.beginSection(f00.p0("[ExpoModulesCore] ".concat(nx.class + ".ModuleDefinition")));
        try {
            tn1 tn1Var2 = new tn1(this, false);
            LinkedHashMap linkedHashMap = tn1Var2.d;
            LinkedHashMap linkedHashMap2 = tn1Var2.h;
            p63 p63Var = tn1Var2.a;
            p02 p02Var = new p02("expoModulesCoreVersion");
            d7[] d7VarArr = new d7[0];
            LinkedHashMap linkedHashMap3 = hj2.a;
            fj2 fj2Var2 = (fj2) linkedHashMap3.get(Map.class);
            if (fj2Var2 != null) {
                tn1Var = tn1Var2;
                fj2Var = fj2Var2;
            } else {
                a31 u = m83.u(Map.class);
                if (u == null) {
                    u = m83.z(Map.class, null);
                }
                a31 a31Var = u;
                tn1Var = tn1Var2;
                fj2Var = new fj2(a31Var);
                linkedHashMap3.put(Map.class, fj2Var);
            }
            p02Var.b = new pz2("get", d7VarArr, fj2Var, new y63(12));
            linkedHashMap2.put("expoModulesCoreVersion", p02Var);
            p02 p02Var2 = new p02("cacheDir");
            d7[] d7VarArr2 = new d7[0];
            fj2 fj2Var3 = (fj2) linkedHashMap3.get(String.class);
            if (fj2Var3 == null) {
                a31 u2 = m83.u(String.class);
                if (u2 == null) {
                    u2 = m83.z(String.class, null);
                }
                fj2 fj2Var4 = new fj2(u2);
                linkedHashMap3.put(String.class, fj2Var4);
                fj2Var3 = fj2Var4;
            }
            p02Var2.b = new pz2("get", d7VarArr2, fj2Var3, new lx(this, 3));
            linkedHashMap2.put("cacheDir", p02Var2);
            p02 p02Var3 = new p02("documentsDir");
            d7[] d7VarArr3 = new d7[0];
            fj2 fj2Var5 = (fj2) linkedHashMap3.get(String.class);
            if (fj2Var5 == null) {
                a31 u3 = m83.u(String.class);
                if (u3 == null) {
                    u3 = m83.z(String.class, null);
                }
                fj2 fj2Var6 = new fj2(u3);
                linkedHashMap3.put(String.class, fj2Var6);
                fj2Var5 = fj2Var6;
            }
            p02Var3.b = new pz2("get", d7VarArr3, fj2Var5, new lx(this, 4));
            linkedHashMap2.put("documentsDir", p02Var3);
            p02 p02Var4 = new p02("isRunningOnQuest");
            d7[] d7VarArr4 = new d7[0];
            fj2 fj2Var7 = (fj2) linkedHashMap3.get(Boolean.class);
            if (fj2Var7 == null) {
                a31 u4 = m83.u(Boolean.class);
                if (u4 == null) {
                    u4 = m83.z(Boolean.class, null);
                }
                fj2 fj2Var8 = new fj2(u4);
                linkedHashMap3.put(Boolean.class, fj2Var8);
                fj2Var7 = fj2Var8;
            }
            p02Var4.b = new pz2("get", d7VarArr4, fj2Var7, new y63(13));
            linkedHashMap2.put("isRunningOnQuest", p02Var4);
            d7[] d7VarArr5 = new d7[0];
            fj2 fj2Var9 = (fj2) linkedHashMap3.get(Object.class);
            if (fj2Var9 == null) {
                a31 u5 = m83.u(Object.class);
                if (u5 == null) {
                    u5 = m83.z(Object.class, null);
                }
                fj2 fj2Var10 = new fj2(u5);
                linkedHashMap3.put(Object.class, fj2Var10);
                fj2Var9 = fj2Var10;
            }
            linkedHashMap.put("uuidv4", new pz2("uuidv4", d7VarArr5, fj2Var9, new y63(11)));
            Map map = h7.a;
            d7 d7Var = (d7) h7.a.get(new Pair(ah2.a.b(String.class), Boolean.FALSE));
            if (d7Var == null) {
                try {
                    cj2Var = new r63(wu1.P(wv1.i), g7.K);
                } catch (Throwable th) {
                    cj2Var = new cj2(th);
                }
                if (cj2Var instanceof cj2) {
                    cj2Var = null;
                }
                r63 r63Var = (r63) cj2Var;
                if (r63Var == null) {
                    r63Var = bq1.Q(ah2.d(String.class));
                }
                d7Var = new d7(null, r63Var);
            }
            d7 d7Var2 = d7Var;
            Map map2 = h7.a;
            d7 d7Var3 = (d7) h7.a.get(new Pair(ah2.a.b(String.class), Boolean.FALSE));
            if (d7Var3 == null) {
                try {
                    cj2Var2 = new r63(wu1.P(wv1.i), g7.L);
                } catch (Throwable th2) {
                    cj2Var2 = new cj2(th2);
                }
                if (cj2Var2 instanceof cj2) {
                    cj2Var2 = null;
                }
                r63 r63Var2 = (r63) cj2Var2;
                if (r63Var2 == null) {
                    r63Var2 = bq1.Q(ah2.d(String.class));
                }
                d7Var3 = new d7(null, r63Var2);
            }
            d7[] d7VarArr6 = {d7Var2, d7Var3};
            LinkedHashMap linkedHashMap4 = hj2.a;
            fj2 fj2Var11 = (fj2) linkedHashMap4.get(String.class);
            if (fj2Var11 == null) {
                a31 u6 = m83.u(String.class);
                if (u6 == null) {
                    u6 = m83.z(String.class, null);
                }
                fj2 fj2Var12 = new fj2(u6);
                linkedHashMap4.put(String.class, fj2Var12);
                fj2Var11 = fj2Var12;
            }
            linkedHashMap.put("uuidv5", new pz2("uuidv5", d7VarArr6, fj2Var11, new y63(10)));
            Map map3 = h7.a;
            d7 d7Var4 = (d7) h7.a.get(new Pair(ah2.a.b(String.class), Boolean.FALSE));
            if (d7Var4 == null) {
                try {
                    cj2Var3 = new r63(wu1.P(wv1.i), mx.i);
                } catch (Throwable th3) {
                    cj2Var3 = new cj2(th3);
                }
                if (cj2Var3 instanceof cj2) {
                    cj2Var3 = null;
                }
                r63 r63Var3 = (r63) cj2Var3;
                if (r63Var3 == null) {
                    r63Var3 = bq1.Q(ah2.d(String.class));
                }
                d7Var4 = new d7(p63Var, r63Var3);
            }
            d7 d7Var5 = d7Var4;
            Map map4 = h7.a;
            d7 d7Var6 = (d7) h7.a.get(new Pair(ah2.a.b(String.class), Boolean.TRUE));
            if (d7Var6 == null) {
                try {
                    cj2Var4 = new r63(wu1.P(wv1.j), mx.j);
                } catch (Throwable th4) {
                    cj2Var4 = new cj2(th4);
                }
                if (cj2Var4 instanceof cj2) {
                    cj2Var4 = null;
                }
                r63 r63Var4 = (r63) cj2Var4;
                if (r63Var4 == null) {
                    r63Var4 = bq1.Q(ah2.b(String.class));
                }
                d7Var6 = new d7(p63Var, r63Var4);
            }
            d7[] d7VarArr7 = {d7Var5, d7Var6};
            LinkedHashMap linkedHashMap5 = hj2.a;
            fj2 fj2Var13 = (fj2) linkedHashMap5.get(Map.class);
            if (fj2Var13 == null) {
                a31 u7 = m83.u(Map.class);
                if (u7 == null) {
                    u7 = m83.z(Map.class, null);
                }
                fj2 fj2Var14 = new fj2(u7);
                linkedHashMap5.put(Map.class, fj2Var14);
                fj2Var13 = fj2Var14;
            }
            int i = 1;
            linkedHashMap.put("getViewConfig", new pz2("getViewConfig", d7VarArr7, fj2Var13, new lx(this, i)));
            String str2 = "reloadAppAsync";
            if (String.class.equals(h02.class)) {
                gdVar = new gd(str2, new d7[0], new vr(this, i), 0);
            } else {
                Map map5 = h7.a;
                d7 d7Var7 = (d7) h7.a.get(new Pair(ah2.a.b(String.class), Boolean.FALSE));
                if (d7Var7 == null) {
                    try {
                        cj2Var5 = new r63(wu1.P(wv1.i), g7.J);
                    } catch (Throwable th5) {
                        cj2Var5 = new cj2(th5);
                    }
                    if (cj2Var5 instanceof cj2) {
                        cj2Var5 = null;
                    }
                    r63 r63Var5 = (r63) cj2Var5;
                    if (r63Var5 == null) {
                        r63Var5 = bq1.Q(ah2.d(String.class));
                    }
                    d7Var7 = new d7(p63Var, r63Var5);
                }
                d7[] d7VarArr8 = {d7Var7};
                lx lxVar = new lx(this, 0);
                if (Unit.class.equals(Integer.TYPE)) {
                    str = "reloadAppAsync";
                    jiVar = new ji(str, d7VarArr8, lxVar, false, 3);
                } else {
                    str = "reloadAppAsync";
                    if (Unit.class.equals(Boolean.TYPE)) {
                        jiVar = new ji(str, d7VarArr8, lxVar, false, 0);
                    } else if (Unit.class.equals(Double.TYPE)) {
                        jiVar = new ji(str, d7VarArr8, lxVar, false, 1);
                    } else if (Unit.class.equals(Float.TYPE)) {
                        jiVar = new ji(str, d7VarArr8, lxVar, false, 2);
                    } else if (Unit.class.equals(String.class)) {
                        str2 = str;
                        gdVar = new ji(str, d7VarArr8, lxVar, false, 4);
                    } else {
                        str2 = str;
                        gdVar = new gd(str2, d7VarArr8, lxVar, i);
                    }
                }
                gdVar = jiVar;
                str2 = str;
            }
            tn1 tn1Var3 = tn1Var;
            tn1Var3.f.put(str2, gdVar);
            Map map6 = h7.a;
            d7 d7Var8 = (d7) h7.a.get(new Pair(ah2.a.b(JavaScriptObject.class), Boolean.FALSE));
            if (d7Var8 == null) {
                try {
                    cj2Var6 = new r63(wu1.P(wv1.a(JavaScriptObject.class, false, null)), mx.k);
                } catch (Throwable th6) {
                    cj2Var6 = new cj2(th6);
                }
                if (cj2Var6 instanceof cj2) {
                    cj2Var6 = null;
                }
                r63 r63Var6 = (r63) cj2Var6;
                if (r63Var6 == null) {
                    r63Var6 = bq1.Q(ah2.d(JavaScriptObject.class));
                }
                d7Var8 = new d7(p63Var, r63Var6);
            }
            d7[] d7VarArr9 = {d7Var8};
            LinkedHashMap linkedHashMap6 = hj2.a;
            fj2 fj2Var15 = (fj2) linkedHashMap6.get(Unit.class);
            if (fj2Var15 == null) {
                a31 u8 = m83.u(Unit.class);
                if (u8 == null) {
                    u8 = m83.z(Unit.class, null);
                }
                fj2 fj2Var16 = new fj2(u8);
                linkedHashMap6.put(Unit.class, fj2Var16);
                fj2Var15 = fj2Var16;
            }
            linkedHashMap.put("installOnUIRuntime", new pz2("installOnUIRuntime", d7VarArr9, fj2Var15, new lx(this, 2)));
            return tn1Var3.j();
        } finally {
            Trace.endSection();
        }
    }
}

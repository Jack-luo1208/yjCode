package defpackage;

import ai.workbuddy.mobile.R;
import android.graphics.Color;
import android.os.Trace;
import android.util.TypedValue;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.modules.appstate.AppStateModule;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lkg0;", "Lqn1;", "<init>", "()V", "Lun1;", "a", "()Lun1;", "expo-router_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class kg0 extends qn1 {
    public static final Map c = tj1.n0(new Pair("primary", Integer.valueOf(R.attr.colorPrimary)), new Pair("onprimary", Integer.valueOf(R.attr.colorOnPrimary)), new Pair("primarycontainer", Integer.valueOf(R.attr.colorPrimaryContainer)), new Pair("onprimarycontainer", Integer.valueOf(R.attr.colorOnPrimaryContainer)), new Pair("primaryinverse", Integer.valueOf(R.attr.colorPrimaryInverse)), new Pair("primaryfixed", Integer.valueOf(R.attr.colorPrimaryFixed)), new Pair("primaryfixeddim", Integer.valueOf(R.attr.colorPrimaryFixedDim)), new Pair("onprimaryfixed", Integer.valueOf(R.attr.colorOnPrimaryFixed)), new Pair("onprimaryfixedvariant", Integer.valueOf(R.attr.colorOnPrimaryFixedVariant)), new Pair("secondary", Integer.valueOf(R.attr.colorSecondary)), new Pair("onsecondary", Integer.valueOf(R.attr.colorOnSecondary)), new Pair("secondarycontainer", Integer.valueOf(R.attr.colorSecondaryContainer)), new Pair("onsecondarycontainer", Integer.valueOf(R.attr.colorOnSecondaryContainer)), new Pair("secondaryfixed", Integer.valueOf(R.attr.colorSecondaryFixed)), new Pair("secondaryfixeddim", Integer.valueOf(R.attr.colorSecondaryFixedDim)), new Pair("onsecondaryfixed", Integer.valueOf(R.attr.colorOnSecondaryFixed)), new Pair("onsecondaryfixedvariant", Integer.valueOf(R.attr.colorOnSecondaryFixedVariant)), new Pair("tertiary", Integer.valueOf(R.attr.colorTertiary)), new Pair("ontertiary", Integer.valueOf(R.attr.colorOnTertiary)), new Pair("tertiarycontainer", Integer.valueOf(R.attr.colorTertiaryContainer)), new Pair("ontertiarycontainer", Integer.valueOf(R.attr.colorOnTertiaryContainer)), new Pair("tertiaryfixed", Integer.valueOf(R.attr.colorTertiaryFixed)), new Pair("tertiaryfixeddim", Integer.valueOf(R.attr.colorTertiaryFixedDim)), new Pair("ontertiaryfixed", Integer.valueOf(R.attr.colorOnTertiaryFixed)), new Pair("ontertiaryfixedvariant", Integer.valueOf(R.attr.colorOnTertiaryFixedVariant)), new Pair("error", Integer.valueOf(R.attr.colorError)), new Pair("onerror", Integer.valueOf(R.attr.colorOnError)), new Pair("errorcontainer", Integer.valueOf(R.attr.colorErrorContainer)), new Pair("onerrorcontainer", Integer.valueOf(R.attr.colorOnErrorContainer)), new Pair("outline", Integer.valueOf(R.attr.colorOutline)), new Pair("outlinevariant", Integer.valueOf(R.attr.colorOutlineVariant)), new Pair(AppStateModule.APP_STATE_BACKGROUND, Integer.valueOf(android.R.attr.colorBackground)), new Pair("onbackground", Integer.valueOf(R.attr.colorOnBackground)), new Pair("surface", Integer.valueOf(R.attr.colorSurface)), new Pair("onsurface", Integer.valueOf(R.attr.colorOnSurface)), new Pair("surfacevariant", Integer.valueOf(R.attr.colorSurfaceVariant)), new Pair("onsurfacevariant", Integer.valueOf(R.attr.colorOnSurfaceVariant)), new Pair("surfaceinverse", Integer.valueOf(R.attr.colorSurfaceInverse)), new Pair("onsurfaceinverse", Integer.valueOf(R.attr.colorOnSurfaceInverse)), new Pair("surfacebright", Integer.valueOf(R.attr.colorSurfaceBright)), new Pair("surfacedim", Integer.valueOf(R.attr.colorSurfaceDim)), new Pair("surfacecontainer", Integer.valueOf(R.attr.colorSurfaceContainer)), new Pair("surfacecontainerlow", Integer.valueOf(R.attr.colorSurfaceContainerLow)), new Pair("surfacecontainerlowest", Integer.valueOf(R.attr.colorSurfaceContainerLowest)), new Pair("surfacecontainerhigh", Integer.valueOf(R.attr.colorSurfaceContainerHigh)), new Pair("surfacecontainerhighest", Integer.valueOf(R.attr.colorSurfaceContainerHighest)));

    @Override // defpackage.qn1
    public final un1 a() {
        Object cj2Var;
        Object cj2Var2;
        Object cj2Var3;
        Object cj2Var4;
        Trace.beginSection(f00.p0("[ExpoModulesCore] ".concat(kg0.class + ".ModuleDefinition")));
        try {
            tn1 tn1Var = new tn1(this, false);
            LinkedHashMap linkedHashMap = tn1Var.d;
            tn1Var.l = "ExpoRouter";
            Map map = h7.a;
            d7 d7Var = (d7) h7.a.get(new Pair(ah2.a.b(String.class), Boolean.FALSE));
            if (d7Var == null) {
                try {
                    cj2Var = new r63(wu1.P(wv1.i), vf0.q);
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
            Map map2 = h7.a;
            d7 d7Var2 = (d7) h7.a.get(new Pair(ah2.a.b(String.class), Boolean.FALSE));
            if (d7Var2 == null) {
                try {
                    cj2Var2 = new r63(wu1.P(wv1.i), vf0.r);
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
                d7Var2 = new d7(null, r63Var2);
            }
            d7[] d7VarArr = {d7Var, d7Var2};
            LinkedHashMap linkedHashMap2 = hj2.a;
            fj2 fj2Var = (fj2) linkedHashMap2.get(String.class);
            if (fj2Var == null) {
                a31 u = m83.u(String.class);
                if (u == null) {
                    u = m83.z(String.class, null);
                }
                fj2 fj2Var2 = new fj2(u);
                linkedHashMap2.put(String.class, fj2Var2);
                fj2Var = fj2Var2;
            }
            linkedHashMap.put("Material3Color", new pz2("Material3Color", d7VarArr, fj2Var, new jg0(this, 0)));
            Map map3 = h7.a;
            d7 d7Var3 = (d7) h7.a.get(new Pair(ah2.a.b(String.class), Boolean.FALSE));
            if (d7Var3 == null) {
                try {
                    cj2Var3 = new r63(wu1.P(wv1.i), vf0.s);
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
                d7Var3 = new d7(null, r63Var3);
            }
            Map map4 = h7.a;
            d7 d7Var4 = (d7) h7.a.get(new Pair(ah2.a.b(String.class), Boolean.FALSE));
            if (d7Var4 == null) {
                try {
                    cj2Var4 = new r63(wu1.P(wv1.i), vf0.t);
                } catch (Throwable th4) {
                    cj2Var4 = new cj2(th4);
                }
                if (cj2Var4 instanceof cj2) {
                    cj2Var4 = null;
                }
                r63 r63Var4 = (r63) cj2Var4;
                if (r63Var4 == null) {
                    r63Var4 = bq1.Q(ah2.d(String.class));
                }
                d7Var4 = new d7(null, r63Var4);
            }
            d7[] d7VarArr2 = {d7Var3, d7Var4};
            LinkedHashMap linkedHashMap3 = hj2.a;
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
            linkedHashMap.put("Material3DynamicColor", new pz2("Material3DynamicColor", d7VarArr2, fj2Var3, new jg0(this, 1)));
            return tn1Var.j();
        } finally {
            Trace.endSection();
        }
    }

    public final String d(int i, String str) {
        Integer num;
        ReactApplicationContext f = b().b.f();
        if (f == null) {
            throw new bs(16);
        }
        nw nwVar = new nw(f, i);
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        Integer num2 = (Integer) c.get(lowerCase);
        if (num2 != null) {
            TypedValue j0 = pa3.j0(nwVar, num2.intValue());
            if (j0 != null) {
                int i2 = j0.resourceId;
                num = Integer.valueOf(i2 != 0 ? nwVar.getColor(i2) : j0.data);
            } else {
                num = null;
            }
            if (num != null) {
                int intValue = num.intValue();
                return String.format("#%02x%02x%02x", Arrays.copyOf(new Object[]{Integer.valueOf(Color.red(intValue)), Integer.valueOf(Color.green(intValue)), Integer.valueOf(Color.blue(intValue))}, 3));
            }
        }
        return null;
    }

    public final String e() {
        ReactApplicationContext f = b().b.f();
        if (f == null) {
            throw new bs(16);
        }
        int i = f.getResources().getConfiguration().uiMode & 48;
        return (i == 16 || i != 32) ? "light" : "dark";
    }
}

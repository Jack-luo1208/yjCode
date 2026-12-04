package defpackage;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Trace;
import android.view.View;
import android.view.Window;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lyz2;", "Lqn1;", "<init>", "()V", "Lun1;", "a", "()Lun1;", "expo-system-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class yz2 extends qn1 {
    public static final SharedPreferences d(yz2 yz2Var) {
        ReactApplicationContext f = yz2Var.b().b.f();
        if (f == null) {
            throw new bs(16);
        }
        SharedPreferences sharedPreferences = f.getSharedPreferences("expo_ui_preferences", 0);
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        throw new bs(16);
    }

    public static final void e(yz2 yz2Var, int i) {
        Window window = yz2Var.b().d().getWindow();
        View decorView = window != null ? window.getDecorView() : null;
        int parseColor = Color.parseColor(String.format("#%02x%02x%02x", Arrays.copyOf(new Object[]{Integer.valueOf(Color.red(i)), Integer.valueOf(Color.green(i)), Integer.valueOf(Color.blue(i))}, 3)));
        if (decorView != null) {
            decorView.setBackgroundColor(parseColor);
        }
    }

    @Override // defpackage.qn1
    public final un1 a() {
        Object cj2Var;
        gd gdVar;
        ji jiVar;
        Trace.beginSection(f00.p0("[ExpoModulesCore] ".concat(yz2.class + ".ModuleDefinition")));
        try {
            tn1 tn1Var = new tn1(this, false);
            LinkedHashMap linkedHashMap = tn1Var.f;
            tn1Var.l = "ExpoSystemUI";
            if (Integer.class.equals(h02.class)) {
                gdVar = new gd("setBackgroundColorAsync", new d7[0], new vr(this, 4), 0);
            } else {
                Map map = h7.a;
                d7 d7Var = (d7) h7.a.get(new Pair(ah2.a.b(Integer.class), Boolean.TRUE));
                if (d7Var == null) {
                    try {
                        cj2Var = new r63(wu1.P(wv1.b), gp2.t);
                    } catch (Throwable th) {
                        cj2Var = new cj2(th);
                    }
                    if (cj2Var instanceof cj2) {
                        cj2Var = null;
                    }
                    r63 r63Var = (r63) cj2Var;
                    if (r63Var == null) {
                        r63Var = bq1.Q(ah2.b(Integer.class));
                    }
                    d7Var = new d7(null, r63Var);
                }
                d7[] d7VarArr = {d7Var};
                xz2 xz2Var = new xz2(this, 0);
                if (Unit.class.equals(Integer.TYPE)) {
                    jiVar = new ji("setBackgroundColorAsync", d7VarArr, xz2Var, false, 3);
                } else if (Unit.class.equals(Boolean.TYPE)) {
                    jiVar = new ji("setBackgroundColorAsync", d7VarArr, xz2Var, false, 0);
                } else if (Unit.class.equals(Double.TYPE)) {
                    jiVar = new ji("setBackgroundColorAsync", d7VarArr, xz2Var, false, 1);
                } else if (Unit.class.equals(Float.TYPE)) {
                    jiVar = new ji("setBackgroundColorAsync", d7VarArr, xz2Var, false, 2);
                } else if (Unit.class.equals(String.class)) {
                    jiVar = new ji("setBackgroundColorAsync", d7VarArr, xz2Var, false, 4);
                } else {
                    gdVar = new gd("setBackgroundColorAsync", d7VarArr, xz2Var, 1);
                }
                gdVar = jiVar;
            }
            linkedHashMap.put("setBackgroundColorAsync", gdVar);
            gdVar.g = r32.h;
            linkedHashMap.put("getBackgroundColorAsync", new gd("getBackgroundColorAsync", new d7[0], new xz2(this, 1), 1));
            return tn1Var.j();
        } finally {
            Trace.endSection();
        }
    }
}

package defpackage;

import android.os.Trace;
import expo.modules.font.RenderToImageOptions;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lgn0;", "Lqn1;", "<init>", "()V", "Lun1;", "a", "()Lun1;", "expo-font_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public class gn0 extends qn1 {
    @Override // defpackage.qn1
    public final un1 a() {
        Object cj2Var;
        Object cj2Var2;
        Trace.beginSection(f00.p0("[ExpoModulesCore] ".concat(getClass() + ".ModuleDefinition")));
        try {
            tn1 tn1Var = new tn1(this, false);
            tn1Var.l = "ExpoFontUtils";
            Map map = h7.a;
            d7 d7Var = (d7) h7.a.get(new Pair(ah2.a.b(String.class), Boolean.FALSE));
            if (d7Var == null) {
                try {
                    cj2Var = new r63(wu1.P(wv1.i), vj0.A);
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
            d7 d7Var2 = (d7) h7.a.get(new Pair(ah2.a.b(RenderToImageOptions.class), Boolean.FALSE));
            if (d7Var2 == null) {
                try {
                    cj2Var2 = new r63(wu1.P(wv1.a(RenderToImageOptions.class, false, oh2.a)), vj0.B);
                } catch (Throwable th2) {
                    cj2Var2 = new cj2(th2);
                }
                if (cj2Var2 instanceof cj2) {
                    cj2Var2 = null;
                }
                r63 r63Var2 = (r63) cj2Var2;
                if (r63Var2 == null) {
                    r63Var2 = bq1.Q(ah2.d(RenderToImageOptions.class));
                }
                d7Var2 = new d7(null, r63Var2);
            }
            tn1Var.f.put("renderToImageAsync", new gd("renderToImageAsync", new d7[]{d7Var, d7Var2}, new vr(this, 2), 0));
            return tn1Var.j();
        } finally {
            Trace.endSection();
        }
    }
}

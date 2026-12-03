package defpackage;

import expo.modules.webview.DomWebView;
import expo.modules.webview.DomWebViewSource;
import expo.modules.webview.ScrollToParam;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lb90;", "Lqn1;", "<init>", "()V", "Lun1;", "a", "()Lun1;", "expo-dom-webview_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class b90 extends qn1 {
    @Override // defpackage.qn1
    public final un1 a() {
        Object q;
        Object q2;
        Object q3;
        Object q4;
        Object q5;
        Object q6;
        Object q7;
        Object q8;
        Object q9;
        Object q10;
        Object q11;
        Object q12;
        Object q13;
        Object q14;
        d7 d7Var;
        Object q15;
        Object q16;
        d7 d7Var2;
        Object q17;
        Object q18;
        f00.j("[ExpoModulesCore] ".concat(b90.class + ".ModuleDefinition"));
        try {
            tn1 tn1Var = new tn1(this);
            tn1Var.l = "ExpoDomWebViewModule";
            LinkedHashMap l = tn1Var.l();
            af0 af0Var = af0.i;
            l.put(af0Var, new hg(af0Var, new gp2(12)));
            p63 f = tn1Var.f();
            Map map = h7.a;
            d7 d7Var3 = (d7) h7.a().get(new Pair(ah2.a(Integer.class), Boolean.FALSE));
            Class cls = Integer.TYPE;
            if (d7Var3 == null) {
                try {
                    q = new r63(wu1.P(wv1.a), mx.n);
                } catch (Throwable th) {
                    q = f73.q(th);
                }
                if (dj2.b(q)) {
                    q = null;
                }
                r63 r63Var = (r63) q;
                if (r63Var == null) {
                    r63Var = bq1.Q(ah2.d(cls));
                }
                d7Var3 = new d7(f, r63Var);
            }
            d7 d7Var4 = d7Var3;
            Map map2 = h7.a;
            d7 d7Var5 = (d7) h7.a().get(new Pair(ah2.a(String.class), Boolean.FALSE));
            if (d7Var5 == null) {
                try {
                    q2 = new r63(wu1.P(wv1.i), mx.o);
                } catch (Throwable th2) {
                    q2 = f73.q(th2);
                }
                if (dj2.b(q2)) {
                    q2 = null;
                }
                r63 r63Var2 = (r63) q2;
                if (r63Var2 == null) {
                    r63Var2 = bq1.Q(ah2.d(String.class));
                }
                d7Var5 = new d7(f, r63Var2);
            }
            tn1Var.d().put("evalJsForWebViewAsync", new gd("evalJsForWebViewAsync", new d7[]{d7Var4, d7Var5}, new y63(16), 1));
            p71 a = ah2.a(DomWebView.class);
            try {
                q3 = new r63(wu1.P(wv1.a(DomWebView.class, false, null)), mx.p);
            } catch (Throwable th3) {
                q3 = f73.q(th3);
            }
            if (dj2.b(q3)) {
                q3 = null;
            }
            r63 r63Var3 = (r63) q3;
            if (r63Var3 == null) {
                r63Var3 = bq1.Q(ah2.d(DomWebView.class));
            }
            vc3 vc3Var = new vc3(a, r63Var3, tn1Var.f());
            LinkedHashMap linkedHashMap = vc3Var.i;
            p63 p63Var = vc3Var.c;
            f00.d(vc3Var);
            vc3Var.a("onMessage", "onRenderProcessGone");
            k kVar = k.m;
            Map map3 = h7.a;
            d7 d7Var6 = (d7) h7.a().get(new Pair(ah2.a(DomWebViewSource.class), Boolean.FALSE));
            if (d7Var6 == null) {
                try {
                    q4 = new r63(wu1.P(wv1.a(DomWebViewSource.class, false, d90.a)), mx.w);
                } catch (Throwable th4) {
                    q4 = f73.q(th4);
                }
                if (dj2.b(q4)) {
                    q4 = null;
                }
                r63 r63Var4 = (r63) q4;
                if (r63Var4 == null) {
                    r63Var4 = bq1.Q(ah2.d(DomWebViewSource.class));
                }
                d7Var6 = new d7(null, r63Var4);
            }
            vc3Var.c().put("source", new ju("source", d7Var6, kVar));
            k kVar2 = k.n;
            Map map4 = h7.a;
            d7 d7Var7 = (d7) h7.a().get(new Pair(ah2.a(String.class), Boolean.FALSE));
            if (d7Var7 == null) {
                try {
                    q5 = new r63(wu1.P(wv1.i), mx.x);
                } catch (Throwable th5) {
                    q5 = f73.q(th5);
                }
                if (dj2.b(q5)) {
                    q5 = null;
                }
                r63 r63Var5 = (r63) q5;
                if (r63Var5 == null) {
                    r63Var5 = bq1.Q(ah2.d(String.class));
                }
                d7Var7 = new d7(null, r63Var5);
            }
            vc3Var.c().put("injectedJavaScript", new ju("injectedJavaScript", d7Var7, kVar2));
            k kVar3 = k.o;
            Map map5 = h7.a;
            d7 d7Var8 = (d7) h7.a().get(new Pair(ah2.a(String.class), Boolean.FALSE));
            if (d7Var8 == null) {
                try {
                    q6 = new r63(wu1.P(wv1.i), mx.y);
                } catch (Throwable th6) {
                    q6 = f73.q(th6);
                }
                if (dj2.b(q6)) {
                    q6 = null;
                }
                r63 r63Var6 = (r63) q6;
                if (r63Var6 == null) {
                    r63Var6 = bq1.Q(ah2.d(String.class));
                }
                d7Var8 = new d7(null, r63Var6);
            }
            vc3Var.c().put("injectedJavaScriptBeforeContentLoaded", new ju("injectedJavaScriptBeforeContentLoaded", d7Var8, kVar3));
            k kVar4 = k.p;
            Map map6 = h7.a;
            d7 d7Var9 = (d7) h7.a().get(new Pair(ah2.a(String.class), Boolean.FALSE));
            if (d7Var9 == null) {
                try {
                    q7 = new r63(wu1.P(wv1.i), mx.z);
                } catch (Throwable th7) {
                    q7 = f73.q(th7);
                }
                if (dj2.b(q7)) {
                    q7 = null;
                }
                r63 r63Var7 = (r63) q7;
                if (r63Var7 == null) {
                    r63Var7 = bq1.Q(ah2.d(String.class));
                }
                d7Var9 = new d7(null, r63Var7);
            }
            vc3Var.c().put("injectedJavaScriptObject", new ju("injectedJavaScriptObject", d7Var9, kVar4));
            k kVar5 = k.q;
            Map map7 = h7.a;
            d7 d7Var10 = (d7) h7.a().get(new Pair(ah2.a(Boolean.class), Boolean.FALSE));
            Class cls2 = Boolean.TYPE;
            if (d7Var10 == null) {
                try {
                    q8 = new r63(wu1.P(wv1.k), mx.A);
                } catch (Throwable th8) {
                    q8 = f73.q(th8);
                }
                if (dj2.b(q8)) {
                    q8 = null;
                }
                r63 r63Var8 = (r63) q8;
                if (r63Var8 == null) {
                    r63Var8 = bq1.Q(ah2.d(cls2));
                }
                d7Var10 = new d7(null, r63Var8);
            }
            vc3Var.c().put("webviewDebuggingEnabled", new ju("webviewDebuggingEnabled", d7Var10, kVar5));
            k kVar6 = k.r;
            Map map8 = h7.a;
            d7 d7Var11 = (d7) h7.a().get(new Pair(ah2.a(Boolean.class), Boolean.FALSE));
            if (d7Var11 == null) {
                try {
                    q9 = new r63(wu1.P(wv1.k), mx.B);
                } catch (Throwable th9) {
                    q9 = f73.q(th9);
                }
                if (dj2.b(q9)) {
                    q9 = null;
                }
                r63 r63Var9 = (r63) q9;
                if (r63Var9 == null) {
                    r63Var9 = bq1.Q(ah2.d(cls2));
                }
                d7Var11 = new d7(null, r63Var9);
            }
            vc3Var.c().put("useExpoModulesBridge", new ju("useExpoModulesBridge", d7Var11, kVar6));
            k kVar7 = k.s;
            Map map9 = h7.a;
            d7 d7Var12 = (d7) h7.a().get(new Pair(ah2.a(Boolean.class), Boolean.FALSE));
            if (d7Var12 == null) {
                try {
                    q10 = new r63(wu1.P(wv1.k), mx.C);
                } catch (Throwable th10) {
                    q10 = f73.q(th10);
                }
                if (dj2.b(q10)) {
                    q10 = null;
                }
                r63 r63Var10 = (r63) q10;
                if (r63Var10 == null) {
                    r63Var10 = bq1.Q(ah2.d(cls2));
                }
                d7Var12 = new d7(null, r63Var10);
            }
            vc3Var.c().put("mediaPlaybackRequiresUserAction", new ju("mediaPlaybackRequiresUserAction", d7Var12, kVar7));
            k kVar8 = k.t;
            Map map10 = h7.a;
            d7 d7Var13 = (d7) h7.a().get(new Pair(ah2.a(Boolean.class), Boolean.FALSE));
            if (d7Var13 == null) {
                try {
                    q11 = new r63(wu1.P(wv1.k), mx.D);
                } catch (Throwable th11) {
                    q11 = f73.q(th11);
                }
                if (dj2.b(q11)) {
                    q11 = null;
                }
                r63 r63Var11 = (r63) q11;
                if (r63Var11 == null) {
                    r63Var11 = bq1.Q(ah2.d(cls2));
                }
                d7Var13 = new d7(null, r63Var11);
            }
            vc3Var.c().put("showsHorizontalScrollIndicator", new ju("showsHorizontalScrollIndicator", d7Var13, kVar8));
            k kVar9 = k.u;
            Map map11 = h7.a;
            d7 d7Var14 = (d7) h7.a().get(new Pair(ah2.a(Boolean.class), Boolean.FALSE));
            if (d7Var14 == null) {
                try {
                    q12 = new r63(wu1.P(wv1.k), mx.E);
                } catch (Throwable th12) {
                    q12 = f73.q(th12);
                }
                if (dj2.b(q12)) {
                    q12 = null;
                }
                r63 r63Var12 = (r63) q12;
                if (r63Var12 == null) {
                    r63Var12 = bq1.Q(ah2.d(cls2));
                }
                d7Var14 = new d7(null, r63Var12);
            }
            vc3Var.c().put("showsVerticalScrollIndicator", new ju("showsVerticalScrollIndicator", d7Var14, kVar9));
            k kVar10 = k.l;
            Map map12 = h7.a;
            d7 d7Var15 = (d7) h7.a().get(new Pair(ah2.a(Boolean.class), Boolean.FALSE));
            if (d7Var15 == null) {
                try {
                    q13 = new r63(wu1.P(wv1.k), mx.v);
                } catch (Throwable th13) {
                    q13 = f73.q(th13);
                }
                if (dj2.b(q13)) {
                    q13 = null;
                }
                r63 r63Var13 = (r63) q13;
                if (r63Var13 == null) {
                    r63Var13 = bq1.Q(ah2.d(cls2));
                }
                d7Var15 = new d7(null, r63Var13);
            }
            vc3Var.c().put("nestedScrollEnabled", new ju("nestedScrollEnabled", d7Var15, kVar10));
            Map map13 = h7.a;
            d7 d7Var16 = (d7) h7.a().get(new Pair(ah2.a(DomWebView.class), Boolean.FALSE));
            if (d7Var16 != null) {
                d7Var = d7Var16;
            } else {
                try {
                    q14 = new r63(wu1.P(wv1.a(DomWebView.class, false, null)), mx.q);
                } catch (Throwable th14) {
                    q14 = f73.q(th14);
                }
                if (dj2.b(q14)) {
                    q14 = null;
                }
                r63 r63Var14 = (r63) q14;
                if (r63Var14 == null) {
                    r63Var14 = bq1.Q(ah2.d(DomWebView.class));
                }
                d7Var = new d7(p63Var, r63Var14);
            }
            Map map14 = h7.a;
            d7 d7Var17 = (d7) h7.a().get(new Pair(ah2.a(ScrollToParam.class), Boolean.FALSE));
            if (d7Var17 == null) {
                try {
                    q15 = new r63(wu1.P(wv1.a(ScrollToParam.class, false, go2.a)), mx.r);
                } catch (Throwable th15) {
                    q15 = f73.q(th15);
                }
                if (dj2.b(q15)) {
                    q15 = null;
                }
                r63 r63Var15 = (r63) q15;
                if (r63Var15 == null) {
                    r63Var15 = bq1.Q(ah2.d(ScrollToParam.class));
                }
                d7Var17 = new d7(p63Var, r63Var15);
            }
            d7[] d7VarArr = {d7Var, d7Var17};
            y63 y63Var = new y63(17);
            boolean h = a21.h(Unit.class, cls);
            Class cls3 = Float.TYPE;
            Class cls4 = Double.TYPE;
            linkedHashMap.put("scrollTo", h ? new ji("scrollTo", d7VarArr, y63Var, 3) : a21.h(Unit.class, cls2) ? new ji("scrollTo", d7VarArr, y63Var, 0) : a21.h(Unit.class, cls4) ? new ji("scrollTo", d7VarArr, y63Var, 1) : a21.h(Unit.class, cls3) ? new ji("scrollTo", d7VarArr, y63Var, 2) : a21.h(Unit.class, String.class) ? new ji("scrollTo", d7VarArr, y63Var, 4) : new gd("scrollTo", d7VarArr, y63Var, 1));
            Map map15 = h7.a;
            d7 d7Var18 = (d7) h7.a().get(new Pair(ah2.a(DomWebView.class), Boolean.FALSE));
            if (d7Var18 != null) {
                d7Var2 = d7Var18;
            } else {
                try {
                    q16 = new r63(wu1.P(wv1.a(DomWebView.class, false, null)), mx.s);
                } catch (Throwable th16) {
                    q16 = f73.q(th16);
                }
                if (dj2.b(q16)) {
                    q16 = null;
                }
                r63 r63Var16 = (r63) q16;
                if (r63Var16 == null) {
                    r63Var16 = bq1.Q(ah2.d(DomWebView.class));
                }
                d7Var2 = new d7(p63Var, r63Var16);
            }
            Map map16 = h7.a;
            d7 d7Var19 = (d7) h7.a().get(new Pair(ah2.a(String.class), Boolean.FALSE));
            if (d7Var19 == null) {
                try {
                    q17 = new r63(wu1.P(wv1.i), mx.t);
                } catch (Throwable th17) {
                    q17 = f73.q(th17);
                }
                if (dj2.b(q17)) {
                    q17 = null;
                }
                r63 r63Var17 = (r63) q17;
                if (r63Var17 == null) {
                    r63Var17 = bq1.Q(ah2.d(String.class));
                }
                d7Var19 = new d7(p63Var, r63Var17);
            }
            d7[] d7VarArr2 = {d7Var2, d7Var19};
            y63 y63Var2 = new y63(18);
            linkedHashMap.put("injectJavaScript", a21.h(Unit.class, cls) ? new ji("injectJavaScript", d7VarArr2, y63Var2, 3) : a21.h(Unit.class, cls2) ? new ji("injectJavaScript", d7VarArr2, y63Var2, 0) : a21.h(Unit.class, cls4) ? new ji("injectJavaScript", d7VarArr2, y63Var2, 1) : a21.h(Unit.class, cls3) ? new ji("injectJavaScript", d7VarArr2, y63Var2, 2) : a21.h(Unit.class, String.class) ? new ji("injectJavaScript", d7VarArr2, y63Var2, 4) : new gd("injectJavaScript", d7VarArr2, y63Var2, 1));
            Map map17 = h7.a;
            d7 d7Var20 = (d7) h7.a().get(new Pair(ah2.a(DomWebView.class), Boolean.FALSE));
            if (d7Var20 == null) {
                try {
                    q18 = new r63(wu1.P(wv1.a(DomWebView.class, false, null)), mx.u);
                } catch (Throwable th18) {
                    q18 = f73.q(th18);
                }
                if (dj2.b(q18)) {
                    q18 = null;
                }
                r63 r63Var18 = (r63) q18;
                if (r63Var18 == null) {
                    r63Var18 = bq1.Q(ah2.d(DomWebView.class));
                }
                d7Var20 = new d7(null, r63Var18);
            }
            d7[] d7VarArr3 = {d7Var20};
            y63 y63Var3 = new y63(19);
            linkedHashMap.put("reload", a21.h(Unit.class, cls) ? new ji("reload", d7VarArr3, y63Var3, 3) : a21.h(Unit.class, cls2) ? new ji("reload", d7VarArr3, y63Var3, 0) : a21.h(Unit.class, cls4) ? new ji("reload", d7VarArr3, y63Var3, 1) : a21.h(Unit.class, cls3) ? new ji("reload", d7VarArr3, y63Var3, 2) : a21.h(Unit.class, String.class) ? new ji("reload", d7VarArr3, y63Var3, 4) : new gd("reload", d7VarArr3, y63Var3, 1));
            vc3Var.f(new y63(21));
            vc3Var.e(new y63(20));
            tn1Var.n(vc3Var.b());
            return tn1Var.j();
        } finally {
            f00.t();
        }
    }
}

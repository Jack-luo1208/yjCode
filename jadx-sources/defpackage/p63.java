package defpackage;

import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.jni.ArrayBuffer;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JavaScriptArrayBuffer;
import expo.modules.kotlin.jni.JavaScriptFunction;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.JavaScriptValue;
import expo.modules.kotlin.jni.NativeArrayBuffer;
import expo.modules.kotlin.jni.worklets.Serializable;
import expo.modules.kotlin.jni.worklets.Worklet;
import expo.modules.kotlin.records.Record;
import expo.modules.kotlin.sharedobjects.SharedObject;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.kotlin.types.Either;
import expo.modules.kotlin.types.EitherOfFour;
import expo.modules.kotlin.types.EitherOfThree;
import expo.modules.kotlin.types.ValueOrUndefined;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class p63 {
    public static final p63 a = new p63();
    public static final Map b;
    public static final Map c;
    public static final LinkedHashMap d;

    static {
        qy qyVar = qy.l;
        o63 o63Var = new o63(new ExpectedType(qyVar), 0);
        qy qyVar2 = qy.m;
        int i = 1;
        o63 o63Var2 = new o63(new ExpectedType(qyVar2), i);
        qy qyVar3 = qy.k;
        o63 o63Var3 = new o63(new ExpectedType(qyVar3), 2);
        qy qyVar4 = qy.n;
        o63 o63Var4 = new o63(new ExpectedType(qyVar4), 3);
        qy qyVar5 = qy.o;
        o63 o63Var5 = new o63(new ExpectedType(qyVar5), 4);
        ll llVar = new ll(i);
        Map n0 = tj1.n0(new Pair(Integer.TYPE, o63Var), new Pair(Integer.class, o63Var), new Pair(Long.TYPE, o63Var2), new Pair(Long.class, o63Var2), new Pair(Double.TYPE, o63Var3), new Pair(Double.class, o63Var3), new Pair(Float.TYPE, o63Var4), new Pair(Float.class, o63Var4), new Pair(Boolean.TYPE, o63Var5), new Pair(Boolean.class, o63Var5), new Pair(String.class, new o63(new ExpectedType(qy.p), 5)), new Pair(ReadableArray.class, new o63(new ExpectedType(qy.s), 6)), new Pair(ReadableMap.class, new o63(new ExpectedType(qy.t), 7)), new Pair(byte[].class, new ll(0)), new Pair(JavaScriptValue.class, new o63(new ExpectedType(qy.r), 9)), new Pair(JavaScriptObject.class, new o63(new ExpectedType(qy.q), 10)), new Pair(JavaScriptArrayBuffer.class, new o63(new ExpectedType(qy.G), 11)), new Pair(ArrayBuffer.class, new o63(new ExpectedType(qy.J), 12)), new Pair(NativeArrayBuffer.class, new o63(new ExpectedType(qy.H), 13)), new Pair(Serializable.class, llVar), new Pair(Worklet.class, new x31(llVar)), new Pair(v01.class, new pg(w01.h)), new Pair(r01.class, new pg(s01.h)), new Pair(t01.class, new pg(u01.h)), new Pair(d93.class, new pg(e93.h)), new Pair(f93.class, new pg(g93.h)), new Pair(z83.class, new pg(a93.h)), new Pair(b93.class, new pg(c93.h)), new Pair(dm0.class, new pg(em0.h)), new Pair(fm0.class, new pg(gm0.h)), new Pair(ng.class, new pg(og.h)), new Pair(qg.class, new pg(rg.h)), new Pair(y73.class, new z73(new kr2(4))), new Pair(URL.class, new j7(8)), new Pair(Uri.class, new j7(9)), new Pair(URI.class, new j7(5)), new Pair(File.class, new j7(4)), new Pair(ab0.class, new j7(3)), new Pair(Object.class, new j7(0)), new Pair(Color.class, new j7(1)), new Pair(Unit.class, new ll(3)), new Pair(jj1.class, new j7(7)), new Pair(Dynamic.class, new o63(new ExpectedType(qy.j), 8)));
        if (Build.VERSION.SDK_INT >= 26) {
            n0 = tj1.p0(n0, tj1.n0(new Pair(oc2.c(), new j7(6)), new Pair(oc2.s(), new j7(2))));
        }
        b = n0;
        c = tj1.n0(new Pair(int[].class, new o63(pa3.y(qyVar), 14)), new Pair(long[].class, new o63(pa3.y(qyVar2), 15)), new Pair(double[].class, new o63(pa3.y(qyVar3), 16)), new Pair(float[].class, new o63(pa3.y(qyVar4), 17)), new Pair(boolean[].class, new o63(pa3.y(qyVar5), 18)));
        d = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [zc0] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.ArrayList] */
    public final n63 a(r63 r63Var) {
        boolean isEmpty;
        r63Var.getClass();
        t52 t52Var = r63Var.a;
        n63 n63Var = (n63) b.get(t52Var.a());
        if (n63Var == null) {
            Class a2 = t52Var.a();
            int i = 1;
            if (a2.isArray() || Object[].class.isAssignableFrom(a2)) {
                Class a3 = t52Var.a();
                if (a21.h(a3, boolean[].class) || a21.h(a3, byte[].class) || a21.h(a3, char[].class) || a21.h(a3, short[].class) || a21.h(a3, int[].class) || a21.h(a3, long[].class) || a21.h(a3, float[].class) || a21.h(a3, double[].class)) {
                    boolean z = t52Var instanceof r52;
                    ?? r2 = zc0.h;
                    if (!z) {
                        if (t52Var instanceof q52) {
                            ArrayList arrayList = ((q52) t52Var).d;
                            r2 = new ArrayList(ws.T(arrayList));
                            Iterator it = arrayList.iterator();
                            int i2 = 0;
                            while (it.hasNext()) {
                                Object next = it.next();
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    vs.S();
                                    throw null;
                                }
                                r2.add(new r63((t52) next, new n71(i2, i, r63Var)));
                                i2 = i3;
                            }
                        } else if (!t52Var.equals(s52.a)) {
                            ka1.a();
                            return null;
                        }
                    }
                    isEmpty = r2.isEmpty();
                } else {
                    isEmpty = false;
                }
                if (isEmpty) {
                    n63Var = (n63) c.get(t52Var.a());
                    if (n63Var == null) {
                        throw new hi0(r63Var);
                    }
                } else {
                    n63Var = new kc(this, r63Var, 0);
                }
            } else if (List.class.isAssignableFrom(a2)) {
                n63Var = new kc(this, r63Var, 1);
            } else {
                int i4 = 2;
                if (Map.class.isAssignableFrom(a2)) {
                    n63Var = new kc(this, r63Var, 2);
                } else if (Pair.class.isAssignableFrom(a2)) {
                    n63Var = new kw1(this, r63Var, 0);
                } else if (Set.class.isAssignableFrom(a2)) {
                    n63Var = new kc(this, r63Var, 3);
                } else if (a2.isEnum()) {
                    n63Var = new rd0(a2);
                } else {
                    LinkedHashMap linkedHashMap = d;
                    n63 n63Var2 = (n63) linkedHashMap.get(a2);
                    if (n63Var2 != null) {
                        n63Var = n63Var2;
                    } else if (Record.class.isAssignableFrom(a2)) {
                        kw1 kw1Var = new kw1(this, r63Var, 1);
                        linkedHashMap.put(a2, kw1Var);
                        n63Var = kw1Var;
                    } else if (View.class.isAssignableFrom(a2)) {
                        n63Var = new x31(r63Var, 1);
                    } else if (SharedRef.class.isAssignableFrom(a2)) {
                        n63Var = new lr2(r63Var);
                    } else if (SharedObject.class.isAssignableFrom(a2)) {
                        n63Var = new ll(i4);
                    } else if (JavaScriptFunction.class.isAssignableFrom(a2)) {
                        n63Var = new x31(r63Var, 0);
                    } else if (ValueOrUndefined.class.isAssignableFrom(a2)) {
                        n63Var = new ht1(this, r63Var);
                    } else {
                        Class a4 = t52Var.a();
                        n63Var = Either.class.isAssignableFrom(a4) ? EitherOfFour.class.isAssignableFrom(a4) ? new pb0(this, r63Var) : EitherOfThree.class.isAssignableFrom(a4) ? new qb0(this, r63Var) : new rb0(this, r63Var) : null;
                        if (n63Var == null) {
                            throw new hi0(r63Var);
                        }
                    }
                }
            }
        }
        return t52Var.isNullable() ? new ht1(n63Var) : n63Var;
    }
}

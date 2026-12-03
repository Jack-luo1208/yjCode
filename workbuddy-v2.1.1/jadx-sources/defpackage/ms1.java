package defpackage;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import expo.modules.kotlin.records.Record;
import expo.modules.kotlin.types.folly.FollyDynamicExtensionConverter;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ms1 implements hy1, pj, oz, xl0, a31, j73, xm1, fd1, ri2 {
    public static ms1 i;
    public static final ms1 j = new ms1(1);
    public static final ms1 k = new ms1(2);
    public static final ms1 l = new ms1(3);
    public static final ms1 m = new ms1(4);
    public static final ms1 n = new ms1(5);
    public static final ms1 o = new ms1(6);
    public static final ms1 p = new ms1(7);
    public static final ms1 q = new ms1(8);
    public static final /* synthetic */ ms1 r = new ms1(9);
    public static final kc0 s = new kc0("PackageViewDescriptorFactory", 1);
    public static final ms1 t = new ms1(10);
    public static final ms1 u = new ms1(11);
    public static ms1 v;
    public final /* synthetic */ int h;

    public ms1() {
        this.h = 13;
        new LinkedHashSet(20);
    }

    public /* synthetic */ ms1(int i2) {
        this.h = i2;
    }

    public static /* synthetic */ void e(int i2) {
        Object[] objArr = new Object[3];
        if (i2 != 1) {
            objArr[0] = "a";
        } else {
            objArr[0] = "b";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
        objArr[2] = "equals";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static final void f(uz1 uz1Var, ow owVar, g13 g13Var, Executor executor) {
        g13 g13Var2 = g13.g;
        try {
            executor.execute(new f13(owVar, g13Var, uz1Var, 0));
        } catch (Exception e) {
            uz1Var.o(new qf(e));
        }
    }

    public static final pp g(ms1 ms1Var, String str) {
        pp ppVar = new pp(str);
        pp.c.put(str, ppVar);
        return ppVar;
    }

    public static final boolean i(ut0 ut0Var, ut0 ut0Var2) {
        PointF pointF = wt0.q;
        ut0Var.getClass();
        ut0Var2.getClass();
        int[] iArr = ut0Var.a;
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (iArr[i2] != -1 && ut0Var2.a[i2] != -1) {
                if (ut0Var == ut0Var2 || ut0Var.I(ut0Var2) || ut0Var2.I(ut0Var)) {
                    return false;
                }
                if (ut0Var == ut0Var2) {
                    return true;
                }
                if (ut0Var.M || ut0Var.h == 4) {
                    return ut0Var.G(ut0Var2);
                }
                return true;
            }
        }
        return false;
    }

    public static final boolean j(ut0 ut0Var, ut0 ut0Var2) {
        w42 w42Var;
        int[] iArr;
        PointF pointF = wt0.q;
        if (ut0Var != ut0Var2) {
            ut0Var.getClass();
            ut0Var2.getClass();
            if (ut0Var2 != ut0Var && (w42Var = ut0Var.H) != null && (iArr = (int[]) w42Var.a.get(ut0Var.d)) != null) {
                for (int i2 : iArr) {
                    if (i2 == ut0Var2.d) {
                        return true;
                    }
                }
            }
            if (ut0Var2.J(ut0Var)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean k(View view, float[] fArr) {
        PointF pointF = wt0.q;
        return (!(view instanceof ViewGroup) || (view.getBackground() != null) || (view.getParent() instanceof r42)) && w(view, fArr[0], fArr[1]);
    }

    public static g13 l(Callable callable, Executor executor) {
        executor.getClass();
        uz1 uz1Var = new uz1(20);
        try {
            executor.execute(new z7(callable, 17, uz1Var));
        } catch (Exception e) {
            uz1Var.o(new qf(e));
        }
        return (g13) uz1Var.i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01fc  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.yt2 m(defpackage.ks2 r18, defpackage.w0 r19, int r20, defpackage.j63 r21, boolean r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ms1.m(ks2, w0, int, j63, boolean, boolean):yt2");
    }

    public static f4 n(ea3 ea3Var, w0 w0Var, int i2, boolean z) {
        ed1 ed1Var;
        int i3 = 6;
        Object obj = null;
        if (pa3.S(ea3Var)) {
            return new f4(1, i3, obj);
        }
        if (!(ea3Var instanceof wl0)) {
            if (!(ea3Var instanceof ks2)) {
                ka1.a();
                return null;
            }
            yt2 m2 = m((ks2) ea3Var, w0Var, i2, j63.j, false, z);
            boolean z2 = m2.a;
            ed1 ed1Var2 = (ks2) m2.c;
            if (z2) {
                ed1Var2 = f00.r0(ea3Var, ed1Var2);
            }
            return new f4(m2.b, i3, ed1Var2);
        }
        boolean z3 = ea3Var instanceof u52;
        wl0 wl0Var = (wl0) ea3Var;
        ks2 ks2Var = wl0Var.j;
        ks2 ks2Var2 = wl0Var.i;
        yt2 m3 = m(ks2Var2, w0Var, i2, j63.h, z3, z);
        yt2 m4 = m(wl0Var.j, w0Var, i2, j63.i, z3, z);
        ks2 ks2Var3 = (ks2) m4.c;
        ks2 ks2Var4 = (ks2) m3.c;
        if (ks2Var4 != null || ks2Var3 != null) {
            if (!m3.a) {
                ks2 ks2Var5 = ks2Var4;
                if (!m4.a) {
                    if (z3) {
                        ks2 ks2Var6 = ks2Var4;
                        if (ks2Var4 == null) {
                            ks2Var6 = ks2Var2;
                        }
                        if (ks2Var3 != null) {
                            ks2Var = ks2Var3;
                        }
                        obj = new u52(ks2Var6, ks2Var);
                    } else {
                        if (ks2Var4 == null) {
                            ks2Var5 = ks2Var2;
                        }
                        if (ks2Var3 != null) {
                            ks2Var = ks2Var3;
                        }
                        obj = m83.r(ks2Var5, ks2Var);
                    }
                }
            }
            if (ks2Var3 != null) {
                if (ks2Var4 == null) {
                    ks2Var4 = ks2Var3;
                }
                ed1Var = m83.r(ks2Var4, ks2Var3);
            } else {
                ks2Var4.getClass();
                ed1Var = ks2Var4;
            }
            obj = f00.r0(ea3Var, ed1Var);
        }
        return new f4(m3.b, i3, obj);
    }

    public static g13 o(Exception exc) {
        g13 g13Var = new g13();
        synchronized (g13Var.a) {
            if (g13Var.b) {
                w82.r("Cannot set the error on a completed task.");
                return null;
            }
            g13Var.b = true;
            g13Var.e = exc;
            g13Var.a.notifyAll();
            g13Var.h();
            return g13Var;
        }
    }

    public static g13 t(Object obj) {
        if (obj == null) {
            g13 g13Var = g13.g;
            g13Var.getClass();
            return g13Var;
        }
        if (obj instanceof Boolean) {
            g13 g13Var2 = ((Boolean) obj).booleanValue() ? g13.h : g13.i;
            g13Var2.getClass();
            return g13Var2;
        }
        g13 g13Var3 = new g13();
        if (g13Var3.j(obj)) {
            return g13Var3;
        }
        w82.r("Cannot set the result of a completed task.");
        return null;
    }

    public static synchronized ms1 u() {
        ms1 ms1Var;
        synchronized (ms1.class) {
            try {
                if (i == null) {
                    i = new ms1(0);
                }
                ms1Var = i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ms1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static by1 v(View view) {
        boolean z = view instanceof oa2;
        ay1 ay1Var = ay1.l;
        ay1 pointerEvents = z ? ((oa2) view).getPointerEvents() : ay1Var;
        boolean isEnabled = view.isEnabled();
        by1 by1Var = by1.h;
        by1 by1Var2 = by1.i;
        if (!isEnabled) {
            if (pointerEvents == ay1Var) {
                return by1Var2;
            }
            if (pointerEvents == ay1.k) {
                return by1Var;
            }
        }
        int ordinal = pointerEvents.ordinal();
        if (ordinal == 0) {
            return by1Var;
        }
        if (ordinal == 1) {
            return by1Var2;
        }
        if (ordinal == 2) {
            return by1.j;
        }
        if (ordinal == 3) {
            return by1.k;
        }
        ka1.a();
        return null;
    }

    public static boolean w(View view, float f, float f2) {
        return 0.0f <= f && f <= ((float) view.getWidth()) && 0.0f <= f2 && f2 <= ((float) view.getHeight());
    }

    public static void x(float f, float f2, ViewGroup viewGroup, View view, PointF pointF) {
        pointF.getClass();
        float scrollX = (f + viewGroup.getScrollX()) - view.getLeft();
        float scrollY = (f2 + viewGroup.getScrollY()) - view.getTop();
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            float[] fArr = wt0.r;
            fArr[0] = scrollX;
            fArr[1] = scrollY;
            Matrix matrix2 = wt0.s;
            matrix.invert(matrix2);
            matrix2.mapPoints(fArr);
            float f3 = fArr[0];
            scrollY = fArr[1];
            scrollX = f3;
        }
        pointF.set(scrollX, scrollY);
    }

    @Override // defpackage.ri2
    public void a(Object obj) {
        ((Bitmap) obj).recycle();
    }

    @Override // defpackage.xm1
    public void b(hm1 hm1Var, boolean z) {
    }

    @Override // defpackage.fd1
    public boolean c(k63 k63Var, k63 k63Var2) {
        if (k63Var == null) {
            e(0);
            throw null;
        }
        if (k63Var2 != null) {
            return k63Var.equals(k63Var2);
        }
        e(1);
        throw null;
    }

    @Override // defpackage.j73
    public h73 d(tg2 tg2Var) {
        tg2Var.getClass();
        return null;
    }

    @Override // defpackage.a31
    public gj2 getReturnType() {
        switch (this.h) {
            case 4:
                return gj2.STRING;
            case BinaryTag.DOUBLE /* 5 */:
                return gj2.INT_ARRAY;
            default:
                return gj2.MAP;
        }
    }

    @Override // defpackage.xl0
    public ed1 h(q22 q22Var, String str, ks2 ks2Var, ks2 ks2Var2) {
        q22Var.getClass();
        str.getClass();
        ks2Var.getClass();
        ks2Var2.getClass();
        throw new IllegalArgumentException("This method should not be used.");
    }

    @Override // defpackage.oz
    public Iterable p(Object obj) {
        switch (this.h) {
            case 2:
                int i2 = t40.a;
                Collection j2 = ((eb3) obj).j();
                ArrayList arrayList = new ArrayList(ws.T(j2));
                Iterator it = ((ArrayList) j2).iterator();
                while (it.hasNext()) {
                    arrayList.add(((eb3) it.next()).a());
                }
                return arrayList;
            default:
                int i3 = me1.p;
                Collection d = ((rn1) obj).s().d();
                d.getClass();
                return new oc(2, bq2.T(new pc(1, d), cb1.n));
        }
    }

    public synchronized pp q(String str) {
        pp ppVar;
        try {
            str.getClass();
            LinkedHashMap linkedHashMap = pp.c;
            ppVar = (pp) linkedHashMap.get(str);
            if (ppVar == null) {
                ppVar = (pp) linkedHashMap.get(gy2.D0(str, "TLS_", false) ? "SSL_".concat(str.substring(4)) : gy2.D0(str, "SSL_", false) ? "TLS_".concat(str.substring(4)) : str);
                if (ppVar == null) {
                    ppVar = new pp(str);
                }
                linkedHashMap.put(str, ppVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return ppVar;
    }

    @Override // defpackage.xm1
    public boolean r(hm1 hm1Var) {
        return false;
    }

    @Override // defpackage.a31
    public Object s(Object obj) {
        WritableArray writableArray = null;
        switch (this.h) {
            case 4:
                byte[] bArr = (byte[]) obj;
                if (bArr != null) {
                    return FollyDynamicExtensionConverter.a.put(bArr);
                }
                return null;
            case BinaryTag.DOUBLE /* 5 */:
                int[] iArr = (int[]) obj;
                if (iArr != null) {
                    writableArray = Arguments.createArray();
                    for (int i2 : iArr) {
                        writableArray.pushInt(i2);
                    }
                }
                return writableArray;
            default:
                Record record = (Record) obj;
                if (record != null) {
                    return aq1.x0(record, null);
                }
                return null;
        }
    }

    @Override // defpackage.pj
    public Rect z(Activity activity) {
        Rect rect = new Rect();
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        defaultDisplay.getRectSize(rect);
        if (!activity.isInMultiWindowMode()) {
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            Resources resources = activity.getResources();
            int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
            int i2 = rect.bottom + dimensionPixelSize;
            if (i2 == point.y) {
                rect.bottom = i2;
                return rect;
            }
            int i3 = rect.right + dimensionPixelSize;
            if (i3 == point.x) {
                rect.right = i3;
            }
        }
        return rect;
    }
}

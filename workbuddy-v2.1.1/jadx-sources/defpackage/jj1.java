package defpackage;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.facebook.react.bridge.Dynamic;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jj1 implements op, js2, a31, tz2, l60, he2, qh, vz1 {
    public static final jj1 i = new jj1(1);
    public static final jj1 j = new jj1(3);
    public static final jj1 k = new jj1(4);
    public static final jj1 l = new jj1(5);
    public static final jj1 m = new jj1(6);
    public static final jj1 n = new jj1(7);
    public static final jj1 o = new jj1(9);
    public static final jj1 p = new jj1(12);
    public final /* synthetic */ int h;

    public /* synthetic */ jj1(int i2) {
        this.h = i2;
    }

    public static final void e(VelocityTracker velocityTracker, MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        motionEvent.offsetLocation(rawX, rawY);
        velocityTracker.getClass();
        velocityTracker.addMovement(motionEvent);
        motionEvent.offsetLocation(-rawX, -rawY);
    }

    public static final void j(kd kdVar, long j2, boolean z) {
        f4 f4Var = kd.h;
        if (kd.i == null) {
            kd.i = new kd();
            hd hdVar = new hd("Okio Watchdog");
            hdVar.setDaemon(true);
            hdVar.start();
        }
        long nanoTime = System.nanoTime();
        if (j2 != 0 && z) {
            kdVar.g = Math.min(j2, kdVar.c() - nanoTime) + nanoTime;
        } else if (j2 != 0) {
            kdVar.g = nanoTime + j2;
        } else {
            if (!z) {
                throw new AssertionError();
            }
            kdVar.g = kdVar.c();
        }
        f4 f4Var2 = kd.h;
        int i2 = f4Var2.i + 1;
        f4Var2.i = i2;
        kd[] kdVarArr = (kd[]) f4Var2.j;
        if (i2 == kdVarArr.length) {
            kd[] kdVarArr2 = new kd[i2 * 2];
            mc.i0(kdVarArr, kdVarArr2, 0, 0, 14);
            f4Var2.j = kdVarArr2;
        }
        f4Var2.l(i2, kdVar);
        if (kdVar.f == 1) {
            kd.k.signal();
        }
    }

    public static final String k(int i2) {
        qz2 qz2Var = ql.c;
        return i2 == Integer.MAX_VALUE ? "" : String.valueOf(i2);
    }

    public static kd l() {
        f4 f4Var = kd.h;
        kd kdVar = ((kd[]) f4Var.j)[1];
        if (kdVar == null) {
            long nanoTime = System.nanoTime();
            kd.k.await(kd.l, TimeUnit.MILLISECONDS);
            if (((kd[]) f4Var.j)[1] != null || System.nanoTime() - nanoTime < kd.m) {
                return null;
            }
            return kd.i;
        }
        long nanoTime2 = kdVar.g - System.nanoTime();
        if (nanoTime2 > 0) {
            kd.k.await(nanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        f4Var.o(kdVar);
        kdVar.e = 2;
        return kdVar;
    }

    public static m73 m(h73 h73Var, h41 h41Var, qs2 qs2Var, ed1 ed1Var) {
        h41Var.getClass();
        qs2Var.getClass();
        if (!h41Var.c) {
            h41Var = h41.a(h41Var, i41.h, false, null, null, 61);
        }
        int ordinal = h41Var.b.ordinal();
        ib3 ib3Var = ib3.j;
        if (ordinal != 0 && ordinal != 1) {
            if (ordinal == 2) {
                return new cx2(ed1Var, ib3Var);
            }
            ka1.a();
            return null;
        }
        if (!h73Var.R().i) {
            return new cx2(t40.e(h73Var).n(), ib3Var);
        }
        List parameters = ed1Var.h0().getParameters();
        parameters.getClass();
        return !parameters.isEmpty() ? new cx2(ed1Var, ib3.l) : u73.k(h73Var, h41Var);
    }

    public static rn1 n(rn1 rn1Var) {
        yo0 g = r40.g(rn1Var);
        String str = g41.a;
        xo0 xo0Var = (xo0) g41.k.get(g);
        if (xo0Var != null) {
            return t40.e(rn1Var).j(xo0Var);
        }
        wc3.a(rn1Var, " is not a read-only collection", "Given class ");
        return null;
    }

    public static lc o(List list, vn1 vn1Var, gz1 gz1Var) {
        List G0 = us.G0(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = G0.iterator();
        while (it.hasNext()) {
            bv p2 = p(it.next(), null);
            if (p2 != null) {
                arrayList.add(p2);
            }
        }
        return vn1Var != null ? new a83(arrayList, vn1Var.h().q(gz1Var)) : new lc(arrayList, new j(9, gz1Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [zc0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.ArrayList] */
    public static bv p(Object obj, wn1 wn1Var) {
        if (obj instanceof Byte) {
            return new pl(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new wr2(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new b11(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new ui1(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            return new xo((Character) obj);
        }
        if (obj instanceof Float) {
            return new ki(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new ki(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            return new ki((Boolean) obj);
        }
        if (obj instanceof String) {
            return new xx2((String) obj);
        }
        boolean z = obj instanceof byte[];
        ?? r1 = zc0.h;
        int i2 = 0;
        if (z) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length;
            if (length != 0) {
                if (length != 1) {
                    r1 = new ArrayList(bArr.length);
                    int length2 = bArr.length;
                    while (i2 < length2) {
                        r1.add(Byte.valueOf(bArr[i2]));
                        i2++;
                    }
                } else {
                    r1 = zk2.w(Byte.valueOf(bArr[0]));
                }
            }
            return o(r1, wn1Var, gz1.BYTE);
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length3 = sArr.length;
            if (length3 != 0) {
                if (length3 != 1) {
                    r1 = new ArrayList(sArr.length);
                    int length4 = sArr.length;
                    while (i2 < length4) {
                        r1.add(Short.valueOf(sArr[i2]));
                        i2++;
                    }
                } else {
                    r1 = zk2.w(Short.valueOf(sArr[0]));
                }
            }
            return o(r1, wn1Var, gz1.SHORT);
        }
        if (obj instanceof int[]) {
            return o(mc.A0((int[]) obj), wn1Var, gz1.INT);
        }
        if (obj instanceof long[]) {
            return o(mc.B0((long[]) obj), wn1Var, gz1.LONG);
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            int length5 = cArr.length;
            if (length5 != 0) {
                if (length5 != 1) {
                    r1 = new ArrayList(cArr.length);
                    int length6 = cArr.length;
                    while (i2 < length6) {
                        r1.add(Character.valueOf(cArr[i2]));
                        i2++;
                    }
                } else {
                    r1 = zk2.w(Character.valueOf(cArr[0]));
                }
            }
            return o(r1, wn1Var, gz1.CHAR);
        }
        if (obj instanceof float[]) {
            return o(mc.z0((float[]) obj), wn1Var, gz1.FLOAT);
        }
        if (obj instanceof double[]) {
            return o(mc.y0((double[]) obj), wn1Var, gz1.DOUBLE);
        }
        if (!(obj instanceof boolean[])) {
            if (obj == null) {
                return new ct1(null);
            }
            return null;
        }
        boolean[] zArr = (boolean[]) obj;
        int length7 = zArr.length;
        if (length7 != 0) {
            if (length7 != 1) {
                r1 = new ArrayList(zArr.length);
                int length8 = zArr.length;
                while (i2 < length8) {
                    r1.add(Boolean.valueOf(zArr[i2]));
                    i2++;
                }
            } else {
                r1 = zk2.w(Boolean.valueOf(zArr[0]));
            }
        }
        return o(r1, wn1Var, gz1.BOOLEAN);
    }

    public static mv2 q(Object obj) {
        return obj != null ? new lv2(obj) : kv2.a;
    }

    public static ql r(String str) {
        if (str == null) {
            return null;
        }
        try {
            Object value = ql.c.getValue();
            value.getClass();
            String[] split = ((Pattern) value).split(str);
            aq1.l(Boolean.valueOf(split.length == 4));
            aq1.l(Boolean.valueOf(a21.h(split[0], "bytes")));
            String str2 = split[1];
            str2.getClass();
            int parseInt = Integer.parseInt(str2);
            String str3 = split[2];
            str3.getClass();
            int parseInt2 = Integer.parseInt(str3);
            String str4 = split[3];
            str4.getClass();
            int parseInt3 = Integer.parseInt(str4);
            aq1.l(Boolean.valueOf(parseInt2 > parseInt));
            aq1.l(Boolean.valueOf(parseInt3 > parseInt2));
            return parseInt2 < parseInt3 - 1 ? new ql(parseInt, parseInt2) : new ql(parseInt, Integer.MAX_VALUE);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(String.format(null, "Invalid Content-Range header value: \"%s\"", Arrays.copyOf(new Object[]{str}, 1)), e);
        }
    }

    public static pn1 t(a22 a22Var) {
        int i2 = a22Var == null ? -1 : i32.a[a22Var.ordinal()];
        pn1 pn1Var = pn1.i;
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? pn1Var : pn1.j : pn1.l : pn1.k : pn1Var;
    }

    public static df1 u(Dynamic dynamic, boolean z) {
        dynamic.getClass();
        int i2 = cf1.a[dynamic.getType().ordinal()];
        if (i2 == 1) {
            double asDouble = dynamic.asDouble();
            if (asDouble >= 0.0d || z) {
                return new df1((float) asDouble, ef1.h);
            }
        } else {
            if (i2 != 2) {
                wg0.t("ReactNative", "Unsupported type for radius property: " + dynamic.getType());
                return null;
            }
            String asString = dynamic.asString();
            if (asString == null || !asString.endsWith("%")) {
                wg0.t("ReactNative", "Invalid string value: " + asString);
                return null;
            }
            try {
                float parseFloat = Float.parseFloat(asString.substring(0, asString.length() - 1));
                if (parseFloat >= 0.0f || z) {
                    return new df1(parseFloat, ef1.i);
                }
            } catch (NumberFormatException unused) {
                wg0.t("ReactNative", "Invalid percentage format: ".concat(asString));
                return null;
            }
        }
        return null;
    }

    @Override // defpackage.qh
    public boolean a(int i2) {
        return false;
    }

    @Override // defpackage.qh
    public j10 b() {
        return null;
    }

    @Override // defpackage.qh
    public void c(int i2, j10 j10Var) {
        j10Var.getClass();
    }

    @Override // defpackage.qh
    public void clear() {
    }

    @Override // defpackage.qh
    public void d(int i2, j10 j10Var) {
        j10Var.getClass();
    }

    @Override // defpackage.qh
    public j10 f() {
        return null;
    }

    @Override // defpackage.qh
    public j10 g(int i2) {
        return null;
    }

    @Override // defpackage.a31
    public gj2 getReturnType() {
        switch (this.h) {
            case 4:
                return gj2.UNKNOWN;
            case BinaryTag.DOUBLE /* 5 */:
                return gj2.DOUBLE;
            default:
                return gj2.MAP;
        }
    }

    @Override // defpackage.he2, defpackage.wa3
    public ed1 getType() {
        throw new IllegalStateException("This method should not be called");
    }

    @Override // defpackage.vz1
    public void h() {
    }

    @Override // defpackage.vz1
    public void i(int i2, Object obj) {
    }

    @Override // defpackage.js2
    public void lock() {
    }

    @Override // defpackage.a31
    public Object s(Object obj) {
        switch (this.h) {
            case 4:
                return is1.f(2, obj);
            case BinaryTag.DOUBLE /* 5 */:
                ab0 ab0Var = (ab0) obj;
                if (ab0Var != null) {
                    return Double.valueOf(ab0.g(ab0Var.h));
                }
                return null;
            default:
                Map map = (Map) obj;
                if (map != null) {
                    return aq1.y0(map);
                }
                return null;
        }
    }

    @Override // defpackage.js2
    public void unlock() {
    }
}

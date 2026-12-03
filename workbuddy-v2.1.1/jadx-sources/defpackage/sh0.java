package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sh0 {
    public static final sh0 c = new sh0(0);
    public final xs2 a = new xs2(16);
    public boolean b;

    public sh0() {
    }

    public sh0(int i) {
        f();
    }

    public static int c(li3 li3Var, Object obj) {
        switch (li3Var.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                return 8;
            case 1:
                ((Float) obj).getClass();
                return 4;
            case 2:
                return ms.g(((Long) obj).longValue());
            case 3:
                return ms.g(((Long) obj).longValue());
            case 4:
                return ms.c(((Integer) obj).intValue());
            case BinaryTag.DOUBLE /* 5 */:
                ((Long) obj).getClass();
                return 8;
            case BinaryTag.LIST /* 6 */:
                ((Integer) obj).getClass();
                return 4;
            case BinaryTag.MAP /* 7 */:
                ((Boolean) obj).getClass();
                return 1;
            case 8:
                try {
                    byte[] bytes = ((String) obj).getBytes("UTF-8");
                    return ms.f(bytes.length) + bytes.length;
                } catch (UnsupportedEncodingException e) {
                    w82.l("UTF-8 not supported.", e);
                    return 0;
                }
            case 9:
                return ((j0) obj).c();
            case 10:
                return ms.e((j0) obj);
            case 11:
                if (obj instanceof ol) {
                    ol olVar = (ol) obj;
                    return olVar.size() + ms.f(olVar.size());
                }
                byte[] bArr = (byte[]) obj;
                return ms.f(bArr.length) + bArr.length;
            case 12:
                return ms.f(((Integer) obj).intValue());
            case 13:
                return obj instanceof j11 ? ms.c(((j11) obj).a()) : ms.c(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                return 4;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                ((Long) obj).getClass();
                return 8;
            case 16:
                int intValue = ((Integer) obj).intValue();
                return ms.f((intValue >> 31) ^ (intValue << 1));
            case 17:
                long longValue = ((Long) obj).longValue();
                return ms.g((longValue >> 63) ^ (longValue << 1));
            default:
                ka1.d("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
    }

    public static int d(ht0 ht0Var, Object obj) {
        li3 li3Var = ht0Var.i;
        int i = ht0Var.h;
        if (!ht0Var.j) {
            int h = ms.h(i);
            if (li3Var == li3.l) {
                h *= 2;
            }
            return c(li3Var, obj) + h;
        }
        int i2 = 0;
        for (Object obj2 : (List) obj) {
            int h2 = ms.h(i);
            if (li3Var == li3.l) {
                h2 *= 2;
            }
            i2 += c(li3Var, obj2) + h2;
        }
        return i2;
    }

    public static boolean e(Map.Entry entry) {
        ht0 ht0Var = (ht0) entry.getKey();
        if (ht0Var.i.h != mi3.q) {
            return true;
        }
        if (ht0Var.j) {
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                if (!((j0) it.next()).b()) {
                }
            }
            return true;
        }
        Object value = entry.getValue();
        if (!(value instanceof j0)) {
            ya.i("Wrong object type used with protocol message reflection.");
            return false;
        }
        if (((j0) value).b()) {
            return true;
        }
        return false;
    }

    public static Object h(ls lsVar, li3 li3Var) {
        switch (li3Var.ordinal()) {
            case 0:
                return Double.valueOf(Double.longBitsToDouble(lsVar.j()));
            case 1:
                return Float.valueOf(Float.intBitsToFloat(lsVar.i()));
            case 2:
                return Long.valueOf(lsVar.l());
            case 3:
                return Long.valueOf(lsVar.l());
            case 4:
                return Integer.valueOf(lsVar.k());
            case BinaryTag.DOUBLE /* 5 */:
                return Long.valueOf(lsVar.j());
            case BinaryTag.LIST /* 6 */:
                return Integer.valueOf(lsVar.i());
            case BinaryTag.MAP /* 7 */:
                return Boolean.valueOf(lsVar.l() != 0);
            case 8:
                int k = lsVar.k();
                int i = lsVar.b;
                int i2 = lsVar.d;
                if (k > i - i2 || k <= 0) {
                    return k == 0 ? "" : new String(lsVar.h(k), "UTF-8");
                }
                String str = new String(lsVar.a, i2, k, "UTF-8");
                lsVar.d += k;
                return str;
            case 9:
                ya.i("readPrimitiveField() cannot handle nested groups.");
                return null;
            case 10:
                ya.i("readPrimitiveField() cannot handle embedded messages.");
                return null;
            case 11:
                return lsVar.e();
            case 12:
                return Integer.valueOf(lsVar.k());
            case 13:
                ya.i("readPrimitiveField() cannot handle enums.");
                return null;
            case 14:
                return Integer.valueOf(lsVar.i());
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                return Long.valueOf(lsVar.j());
            case 16:
                int k2 = lsVar.k();
                return Integer.valueOf((-(k2 & 1)) ^ (k2 >>> 1));
            case 17:
                long l = lsVar.l();
                return Long.valueOf((-(l & 1)) ^ (l >>> 1));
            default:
                ka1.d("There is no way to get here, but the compiler thinks otherwise.");
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
    
        if ((r3 instanceof byte[]) == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
    
        if ((r3 instanceof defpackage.j11) == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        r0 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void j(defpackage.li3 r2, java.lang.Object r3) {
        /*
            r3.getClass()
            mi3 r2 = r2.h
            int r2 = r2.ordinal()
            r0 = 1
            r1 = 0
            switch(r2) {
                case 0: goto L36;
                case 1: goto L33;
                case 2: goto L30;
                case 3: goto L2d;
                case 4: goto L2a;
                case 5: goto L27;
                case 6: goto L1e;
                case 7: goto L12;
                case 8: goto Lf;
                default: goto Le;
            }
        Le:
            goto L38
        Lf:
            boolean r1 = r3 instanceof defpackage.j0
            goto L38
        L12:
            boolean r2 = r3 instanceof java.lang.Integer
            if (r2 != 0) goto L1c
            boolean r2 = r3 instanceof defpackage.j11
            if (r2 == 0) goto L1b
            goto L1c
        L1b:
            r0 = r1
        L1c:
            r1 = r0
            goto L38
        L1e:
            boolean r2 = r3 instanceof defpackage.ol
            if (r2 != 0) goto L1c
            boolean r2 = r3 instanceof byte[]
            if (r2 == 0) goto L1b
            goto L1c
        L27:
            boolean r1 = r3 instanceof java.lang.String
            goto L38
        L2a:
            boolean r1 = r3 instanceof java.lang.Boolean
            goto L38
        L2d:
            boolean r1 = r3 instanceof java.lang.Double
            goto L38
        L30:
            boolean r1 = r3 instanceof java.lang.Float
            goto L38
        L33:
            boolean r1 = r3 instanceof java.lang.Long
            goto L38
        L36:
            boolean r1 = r3 instanceof java.lang.Integer
        L38:
            if (r1 == 0) goto L3b
            return
        L3b:
            java.lang.String r2 = "Wrong object type used with protocol message reflection."
            defpackage.ya.i(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sh0.j(li3, java.lang.Object):void");
    }

    public static void k(ms msVar, li3 li3Var, Object obj) {
        switch (li3Var.ordinal()) {
            case 0:
                double doubleValue = ((Double) obj).doubleValue();
                msVar.getClass();
                msVar.u(Double.doubleToRawLongBits(doubleValue));
                break;
            case 1:
                float floatValue = ((Float) obj).floatValue();
                msVar.getClass();
                msVar.t(Float.floatToRawIntBits(floatValue));
                break;
            case 2:
                msVar.w(((Long) obj).longValue());
                break;
            case 3:
                msVar.w(((Long) obj).longValue());
                break;
            case 4:
                msVar.n(((Integer) obj).intValue());
                break;
            case BinaryTag.DOUBLE /* 5 */:
                msVar.u(((Long) obj).longValue());
                break;
            case BinaryTag.LIST /* 6 */:
                msVar.t(((Integer) obj).intValue());
                break;
            case BinaryTag.MAP /* 7 */:
                msVar.q(((Boolean) obj).booleanValue() ? 1 : 0);
                break;
            case 8:
                msVar.getClass();
                byte[] bytes = ((String) obj).getBytes("UTF-8");
                msVar.v(bytes.length);
                msVar.s(bytes);
                break;
            case 9:
                msVar.getClass();
                ((j0) obj).f(msVar);
                break;
            case 10:
                msVar.p((j0) obj);
                break;
            case 11:
                if (!(obj instanceof ol)) {
                    byte[] bArr = (byte[]) obj;
                    msVar.getClass();
                    msVar.v(bArr.length);
                    msVar.s(bArr);
                    break;
                } else {
                    ol olVar = (ol) obj;
                    msVar.getClass();
                    msVar.v(olVar.size());
                    msVar.r(olVar);
                    break;
                }
            case 12:
                msVar.v(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof j11)) {
                    msVar.n(((Integer) obj).intValue());
                    break;
                } else {
                    msVar.n(((j11) obj).a());
                    break;
                }
            case 14:
                msVar.t(((Integer) obj).intValue());
                break;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                msVar.u(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                msVar.v((intValue >> 31) ^ (intValue << 1));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                msVar.w((longValue >> 63) ^ (longValue << 1));
                break;
        }
    }

    public final void a(ht0 ht0Var, Object obj) {
        List list;
        if (!ht0Var.j) {
            ya.i("addRepeatedField() can only be called on repeated fields.");
            return;
        }
        j(ht0Var.i, obj);
        xs2 xs2Var = this.a;
        Object obj2 = xs2Var.get(ht0Var);
        if (obj2 == null) {
            list = new ArrayList();
            xs2Var.put(ht0Var, list);
        } else {
            list = (List) obj2;
        }
        list.add(obj);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final sh0 clone() {
        xs2 xs2Var;
        sh0 sh0Var = new sh0();
        int i = 0;
        while (true) {
            xs2Var = this.a;
            if (i >= xs2Var.i.size()) {
                break;
            }
            Map.Entry entry = (Map.Entry) xs2Var.i.get(i);
            sh0Var.i((ht0) entry.getKey(), entry.getValue());
            i++;
        }
        for (Map.Entry entry2 : xs2Var.c()) {
            sh0Var.i((ht0) entry2.getKey(), entry2.getValue());
        }
        return sh0Var;
    }

    public final void f() {
        if (this.b) {
            return;
        }
        xs2 xs2Var = this.a;
        if (!xs2Var.k) {
            for (int i = 0; i < xs2Var.i.size(); i++) {
                Map.Entry entry = (Map.Entry) xs2Var.i.get(i);
                if (((ht0) entry.getKey()).j) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
            for (Map.Entry entry2 : xs2Var.c()) {
                if (((ht0) entry2.getKey()).j) {
                    entry2.setValue(Collections.unmodifiableList((List) entry2.getValue()));
                }
            }
        }
        if (!xs2Var.k) {
            xs2Var.j = xs2Var.j.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(xs2Var.j);
            xs2Var.k = true;
        }
        this.b = true;
    }

    public final void g(Map.Entry entry) {
        ht0 ht0Var = (ht0) entry.getKey();
        Object value = entry.getValue();
        boolean z = ht0Var.j;
        xs2 xs2Var = this.a;
        if (z) {
            Object obj = xs2Var.get(ht0Var);
            if (obj == null) {
                obj = new ArrayList();
            }
            for (Object obj2 : (List) value) {
                List list = (List) obj;
                if (obj2 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj2;
                    byte[] bArr2 = new byte[bArr.length];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    obj2 = bArr2;
                }
                list.add(obj2);
            }
            xs2Var.put(ht0Var, obj);
            return;
        }
        if (ht0Var.i.h != mi3.q) {
            if (value instanceof byte[]) {
                byte[] bArr3 = (byte[]) value;
                byte[] bArr4 = new byte[bArr3.length];
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                value = bArr4;
            }
            xs2Var.put(ht0Var, value);
            return;
        }
        Object obj3 = xs2Var.get(ht0Var);
        if (obj3 != null) {
            xs2Var.put(ht0Var, ((j0) obj3).e().e((jt0) ((j0) value)).c());
            return;
        }
        if (value instanceof byte[]) {
            byte[] bArr5 = (byte[]) value;
            byte[] bArr6 = new byte[bArr5.length];
            System.arraycopy(bArr5, 0, bArr6, 0, bArr5.length);
            value = bArr6;
        }
        xs2Var.put(ht0Var, value);
    }

    public final void i(ht0 ht0Var, Object obj) {
        boolean z = ht0Var.j;
        li3 li3Var = ht0Var.i;
        if (!z) {
            j(li3Var, obj);
        } else {
            if (!(obj instanceof List)) {
                ya.i("Wrong object type used with protocol message reflection.");
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                j(li3Var, it.next());
            }
            obj = arrayList;
        }
        this.a.put(ht0Var, obj);
    }
}

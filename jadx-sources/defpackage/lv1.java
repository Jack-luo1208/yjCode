package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lv1 {
    public static final List b = us.G0(ServiceLoader.load(sg0.class, sg0.class.getClassLoader()));
    public static final lv1 c;
    public static final ms1 d;
    public final fd1 a;

    static {
        ms1 ms1Var = new ms1(23);
        d = ms1Var;
        c = new lv1(ms1Var);
    }

    public lv1(fd1 fd1Var) {
        if (fd1Var != null) {
            this.a = fd1Var;
        } else {
            a(5);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0058 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0035 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0171 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0253 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0266  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void a(int r25) {
        /*
            Method dump skipped, instructions count: 1296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv1.a(int):void");
    }

    public static boolean b(ed1 ed1Var, ed1 ed1Var2, i63 i63Var) {
        if (ed1Var == null) {
            a(44);
            throw null;
        }
        if (ed1Var2 == null) {
            a(45);
            throw null;
        }
        if (pa3.S(ed1Var) && pa3.S(ed1Var2)) {
            return true;
        }
        return h10.D0(i63Var, ed1Var.m0(), ed1Var2.m0());
    }

    public static void c(om omVar, LinkedHashSet linkedHashSet) {
        if (omVar == null) {
            a(17);
            throw null;
        }
        if (omVar.B() != 2) {
            linkedHashSet.add(omVar);
        } else {
            if (omVar.j().isEmpty()) {
                ya.l("No overridden descriptors found for (fake override) ", omVar);
                return;
            }
            Iterator it = omVar.j().iterator();
            while (it.hasNext()) {
                c((om) it.next(), linkedHashSet);
            }
        }
    }

    public static ArrayList d(mm mmVar) {
        pd1 z = mmVar.z();
        ArrayList arrayList = new ArrayList();
        if (z != null) {
            arrayList.add(z.getType());
        }
        Iterator it = mmVar.f0().iterator();
        while (it.hasNext()) {
            arrayList.add(((eb3) it.next()).getType());
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if ((defpackage.v40.c(defpackage.v40.l, r8, r12) == null) != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void e(java.util.Collection r11, defpackage.rn1 r12, defpackage.bq1 r13) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv1.e(java.util.Collection, rn1, bq1):void");
    }

    public static ArrayList g(Object obj, LinkedList linkedList, Function1 function1, Function1 function12) {
        if (obj == null) {
            a(97);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        mm mmVar = (mm) function1.invoke(obj);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            mm mmVar2 = (mm) function1.invoke(next);
            if (obj == next) {
                it.remove();
            } else {
                int j = j(mmVar, mmVar2);
                if (j == 1) {
                    arrayList.add(next);
                    it.remove();
                } else if (j == 3) {
                    function12.invoke(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    public static kv1 i(mm mmVar, mm mmVar2) {
        boolean z;
        if (mmVar == null) {
            a(38);
            throw null;
        }
        if (mmVar2 == null) {
            a(39);
            throw null;
        }
        boolean z2 = mmVar instanceof ms0;
        if ((z2 && !(mmVar2 instanceof ms0)) || (((z = mmVar instanceof r02)) && !(mmVar2 instanceof r02))) {
            return kv1.c("Member kind mismatch");
        }
        if (!z2 && !z) {
            w82.o("This type of CallableDescriptor cannot be checked for overridability: ", mmVar);
            return null;
        }
        if (!mmVar.getName().equals(mmVar2.getName())) {
            return kv1.c("Name mismatch");
        }
        kv1 c2 = (mmVar.z() == null) != (mmVar2.z() == null) ? kv1.c("Receiver presence mismatch") : mmVar.f0().size() != mmVar2.f0().size() ? kv1.c("Value parameter number mismatch") : null;
        if (c2 != null) {
            return c2;
        }
        return null;
    }

    public static int j(mm mmVar, mm mmVar2) {
        lv1 lv1Var = c;
        int b2 = lv1Var.l(mmVar2, mmVar, null).b();
        int b3 = lv1Var.m(mmVar, mmVar2, null, false).b();
        if (b2 == 1 && b3 == 1) {
            return 1;
        }
        return (b2 == 3 || b3 == 3) ? 3 : 2;
    }

    public static boolean k(mm mmVar, mm mmVar2) {
        if (mmVar == null) {
            a(65);
            throw null;
        }
        if (mmVar2 == null) {
            a(66);
            throw null;
        }
        ed1 returnType = mmVar.getReturnType();
        ed1 returnType2 = mmVar2.getReturnType();
        if (p(mmVar, mmVar2)) {
            i63 f = c.f(mmVar.getTypeParameters(), mmVar2.getTypeParameters());
            if (mmVar instanceof ms0) {
                return o(mmVar, returnType, mmVar2, returnType2, f);
            }
            if (!(mmVar instanceof r02)) {
                ya.r("Unexpected callable: ", mmVar.getClass());
                return false;
            }
            r02 r02Var = (r02) mmVar;
            r02 r02Var2 = (r02) mmVar2;
            x02 e = r02Var.e();
            x02 e2 = r02Var2.e();
            if ((e == null || e2 == null) ? true : p(e, e2)) {
                if (r02Var.w() && r02Var2.w()) {
                    return h10.D0(f, returnType.m0(), returnType2.m0());
                }
                if ((r02Var.w() || !r02Var2.w()) && o(mmVar, returnType, mmVar2, returnType2, f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean o(mm mmVar, ed1 ed1Var, mm mmVar2, ed1 ed1Var2, i63 i63Var) {
        if (mmVar == null) {
            a(71);
            throw null;
        }
        if (ed1Var == null) {
            a(72);
            throw null;
        }
        if (mmVar2 == null) {
            a(73);
            throw null;
        }
        if (ed1Var2 != null) {
            return h10.K0(h10.j, i63Var, ed1Var.m0(), ed1Var2.m0());
        }
        a(74);
        throw null;
    }

    public static boolean p(mm mmVar, mm mmVar2) {
        if (mmVar == null) {
            a(67);
            throw null;
        }
        if (mmVar2 != null) {
            Integer b2 = v40.b(mmVar.getVisibility(), mmVar2.getVisibility());
            return b2 == null || b2.intValue() >= 0;
        }
        a(68);
        throw null;
    }

    public static boolean q(mm mmVar, mm mmVar2) {
        ls1 ls1Var = ls1.k;
        if (mmVar == null) {
            a(13);
            throw null;
        }
        if (mmVar2 == null) {
            a(14);
            throw null;
        }
        if (!mmVar.equals(mmVar2) && ls1Var.o(mmVar.a(), mmVar2.a(), false)) {
            return true;
        }
        mm a = mmVar2.a();
        int i = r40.a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        r40.b(mmVar.a(), linkedHashSet);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            if (ls1Var.o(a, (mm) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void r(defpackage.om r6, kotlin.jvm.functions.Function1 r7) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv1.r(om, kotlin.jvm.functions.Function1):void");
    }

    public static Object s(Collection collection, Function1 function1) {
        Object obj;
        if (collection.size() == 1) {
            Object h0 = us.h0(collection);
            if (h0 != null) {
                return h0;
            }
            a(78);
            throw null;
        }
        ArrayList arrayList = new ArrayList(2);
        ArrayList arrayList2 = new ArrayList(ws.T(collection));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList2.add(function1.invoke(it.next()));
        }
        Object h02 = us.h0(collection);
        mm mmVar = (mm) function1.invoke(h02);
        for (Object obj2 : collection) {
            mm mmVar2 = (mm) function1.invoke(obj2);
            if (mmVar2 == null) {
                a(69);
                throw null;
            }
            Iterator it2 = arrayList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    arrayList.add(obj2);
                    break;
                }
                if (!k(mmVar2, (mm) it2.next())) {
                    break;
                }
            }
            if (k(mmVar2, mmVar) && !k(mmVar, mmVar2)) {
                h02 = obj2;
            }
        }
        if (arrayList.isEmpty()) {
            if (h02 != null) {
                return h02;
            }
            a(79);
            throw null;
        }
        if (arrayList.size() == 1) {
            Object h03 = us.h0(arrayList);
            if (h03 != null) {
                return h03;
            }
            a(80);
            throw null;
        }
        Iterator it3 = arrayList.iterator();
        while (true) {
            if (!it3.hasNext()) {
                obj = null;
                break;
            }
            obj = it3.next();
            ed1 returnType = ((mm) function1.invoke(obj)).getReturnType();
            returnType.getClass();
            if (!(returnType.m0() instanceof wl0)) {
                break;
            }
        }
        if (obj != null) {
            return obj;
        }
        Object h04 = us.h0(arrayList);
        if (h04 != null) {
            return h04;
        }
        a(82);
        throw null;
    }

    public final i63 f(List list, List list2) {
        if (list == null) {
            a(40);
            throw null;
        }
        if (list2 == null) {
            a(41);
            throw null;
        }
        boolean isEmpty = list.isEmpty();
        fd1 fd1Var = this.a;
        if (isEmpty) {
            return new jp0((HashMap) null, fd1Var).S0();
        }
        HashMap hashMap = new HashMap();
        for (int i = 0; i < list.size(); i++) {
            hashMap.put(((h73) list.get(i)).s(), ((h73) list2.get(i)).s());
        }
        return new jp0(hashMap, fd1Var).S0();
    }

    public final void h(gp1 gp1Var, Collection collection, Collection collection2, rn1 rn1Var, bq1 bq1Var) {
        Integer b2;
        if (gp1Var == null) {
            a(50);
            throw null;
        }
        if (collection == null) {
            a(51);
            throw null;
        }
        if (collection2 == null) {
            a(52);
            throw null;
        }
        if (rn1Var == null) {
            a(53);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            om omVar = (om) it.next();
            if (omVar == null) {
                a(57);
                throw null;
            }
            ArrayList arrayList = new ArrayList(collection.size());
            int i = ft2.j;
            ft2 f = jo0.f();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                om omVar2 = (om) it2.next();
                int b3 = l(omVar2, omVar, rn1Var).b();
                boolean z = !v40.e(omVar2.getVisibility()) && v40.c(v40.l, omVar2, omVar) == null;
                int x = st2.x(b3);
                if (x == 0) {
                    if (z) {
                        f.add(omVar2);
                    }
                    arrayList.add(omVar2);
                } else if (x == 2) {
                    if (z) {
                        bq1Var.j(omVar2, omVar);
                    }
                    arrayList.add(omVar2);
                }
            }
            bq1Var.P(omVar, f);
            linkedHashSet.removeAll(arrayList);
        }
        if (linkedHashSet.size() >= 2) {
            k00 i2 = ((om) linkedHashSet.iterator().next()).i();
            if (!linkedHashSet.isEmpty()) {
                Iterator it3 = linkedHashSet.iterator();
                while (it3.hasNext()) {
                    if (((om) it3.next()).i() != i2) {
                        LinkedList<om> linkedList = new LinkedList(linkedHashSet);
                        while (!linkedList.isEmpty()) {
                            linkedList.isEmpty();
                            om omVar3 = null;
                            for (om omVar4 : linkedList) {
                                if (omVar3 == null || ((b2 = v40.b(omVar3.getVisibility(), omVar4.getVisibility())) != null && b2.intValue() < 0)) {
                                    omVar3 = omVar4;
                                }
                            }
                            omVar3.getClass();
                            e(g(omVar3, linkedList, new tj0(27), new w0(bq1Var, 10, omVar3)), rn1Var, bq1Var);
                        }
                        return;
                    }
                }
            }
        }
        Iterator it4 = linkedHashSet.iterator();
        while (it4.hasNext()) {
            e(Collections.singleton((om) it4.next()), rn1Var, bq1Var);
        }
    }

    public final kv1 l(mm mmVar, mm mmVar2, rn1 rn1Var) {
        if (mmVar == null) {
            a(19);
            throw null;
        }
        if (mmVar2 != null) {
            return m(mmVar, mmVar2, rn1Var, false);
        }
        a(20);
        throw null;
    }

    public final kv1 m(mm mmVar, mm mmVar2, rn1 rn1Var, boolean z) {
        if (mmVar == null) {
            a(22);
            throw null;
        }
        if (mmVar2 == null) {
            a(23);
            throw null;
        }
        kv1 n = n(mmVar, mmVar2, z);
        boolean z2 = n.b() == 1;
        List<sg0> list = b;
        for (sg0 sg0Var : list) {
            if (sg0Var.a() != 1 && (!z2 || sg0Var.a() != 2)) {
                int x = st2.x(sg0Var.b(mmVar, mmVar2, rn1Var));
                if (x == 0) {
                    z2 = true;
                } else if (x == 1) {
                    return kv1.c("External condition");
                }
            }
        }
        if (!z2) {
            return n;
        }
        for (sg0 sg0Var2 : list) {
            if (sg0Var2.a() == 1) {
                int x2 = st2.x(sg0Var2.b(mmVar, mmVar2, rn1Var));
                if (x2 == 0) {
                    w82.m(sg0Var2.getClass().getName(), " condition. It's not supposed to end with success", "Contract violation in ");
                    return null;
                }
                if (x2 == 1) {
                    return kv1.c("External condition");
                }
            }
        }
        kv1 kv1Var = kv1.c;
        if (kv1Var != null) {
            return kv1Var;
        }
        kv1.a(0);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b1, code lost:
    
        r14.remove();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.kv1 n(defpackage.mm r17, defpackage.mm r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv1.n(mm, mm, boolean):kv1");
    }
}

package defpackage;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ua3 implements um {
    public final boolean a;
    public final um b;
    public final Member c;
    public final z53 d;
    public final z01[] e;
    public final boolean f;

    /* JADX WARN: Code restructure failed: missing block: B:165:0x0117, code lost:
    
        if ((r12 instanceof defpackage.mj) != false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c6, code lost:
    
        if (defpackage.vc1.F(r4) == true) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02f5 A[EDGE_INSN: B:78:0x02f5->B:62:0x02f5 BREAK  A[LOOP:3: B:66:0x02d8->B:76:0x02d8], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ua3(defpackage.om r11, defpackage.um r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 828
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ua3.<init>(om, um, boolean):void");
    }

    @Override // defpackage.um
    public final List a() {
        return this.b.a();
    }

    @Override // defpackage.um
    public final Member b() {
        return this.c;
    }

    @Override // defpackage.um
    public final boolean c() {
        return this.b instanceof fn;
    }

    @Override // defpackage.um
    public final Object call(Object[] objArr) {
        Object invoke;
        Object obj;
        Object e;
        objArr.getClass();
        z53 z53Var = this.d;
        z01 z01Var = (z01) z53Var.a;
        List[] listArr = (List[]) z53Var.b;
        Method method = (Method) z53Var.c;
        boolean isEmpty = z01Var.isEmpty();
        int i = z01Var.i;
        int i2 = z01Var.h;
        if (!isEmpty) {
            if (this.f) {
                hg1 hg1Var = new hg1(objArr.length);
                for (int i3 = 0; i3 < i2; i3++) {
                    hg1Var.add(objArr[i3]);
                }
                if (i2 <= i) {
                    while (true) {
                        List<Method> list = listArr[i2];
                        Object obj2 = objArr[i2];
                        if (list != null) {
                            for (Method method2 : list) {
                                if (obj2 != null) {
                                    e = method2.invoke(obj2, null);
                                } else {
                                    Class<?> returnType = method2.getReturnType();
                                    returnType.getClass();
                                    e = ma3.e(returnType);
                                }
                                hg1Var.add(e);
                            }
                        } else {
                            hg1Var.add(obj2);
                        }
                        if (i2 == i) {
                            break;
                        }
                        i2++;
                    }
                }
                int i4 = i + 1;
                int length = objArr.length - 1;
                if (i4 <= length) {
                    while (true) {
                        hg1Var.add(objArr[i4]);
                        if (i4 == length) {
                            break;
                        }
                        i4++;
                    }
                }
                objArr = zk2.b(hg1Var).toArray(new Object[0]);
            } else {
                int length2 = objArr.length;
                Object[] objArr2 = new Object[length2];
                for (int i5 = 0; i5 < length2; i5++) {
                    if (i5 > i || i2 > i5) {
                        obj = objArr[i5];
                    } else {
                        List list2 = listArr[i5];
                        Method method3 = list2 != null ? (Method) us.x0(list2) : null;
                        obj = objArr[i5];
                        if (method3 != null) {
                            if (obj != null) {
                                obj = method3.invoke(obj, null);
                            } else {
                                Class<?> returnType2 = method3.getReturnType();
                                returnType2.getClass();
                                obj = ma3.e(returnType2);
                            }
                        }
                    }
                    objArr2[i5] = obj;
                }
                objArr = objArr2;
            }
        }
        Object call = this.b.call(objArr);
        return (call == fy.h || method == null || (invoke = method.invoke(null, call)) == null) ? call : invoke;
    }

    public final z01 d(int i) {
        z01[] z01VarArr = this.e;
        if (i >= 0 && i < z01VarArr.length) {
            return z01VarArr[i];
        }
        if (z01VarArr.length == 0) {
            return new z01(i, i, 1);
        }
        int length = ((z01) mc.v0(z01VarArr)).i + 1 + (i - z01VarArr.length);
        return new z01(length, length, 1);
    }

    @Override // defpackage.um
    public final Type getReturnType() {
        return this.b.getReturnType();
    }
}

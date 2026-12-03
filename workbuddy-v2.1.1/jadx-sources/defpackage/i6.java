package defpackage;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class i6 implements um {
    public final Class a;
    public final ArrayList b;
    public final g6 c;
    public final List d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ i6(java.lang.Class r7, java.util.ArrayList r8, defpackage.g6 r9) {
        /*
            r6 = this;
            java.util.ArrayList r5 = new java.util.ArrayList
            int r0 = defpackage.ws.T(r8)
            r5.<init>(r0)
            java.util.Iterator r0 = r8.iterator()
        Ld:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L22
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            r2 = 0
            java.lang.reflect.Method r1 = r7.getDeclaredMethod(r1, r2)
            r5.add(r1)
            goto Ld
        L22:
            h6 r4 = defpackage.h6.i
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i6.<init>(java.lang.Class, java.util.ArrayList, g6):void");
    }

    public i6(Class cls, ArrayList arrayList, g6 g6Var, h6 h6Var, List list) {
        cls.getClass();
        list.getClass();
        this.a = cls;
        this.b = arrayList;
        this.c = g6Var;
        this.d = list;
        ArrayList arrayList2 = new ArrayList(ws.T(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Method) it.next()).getGenericReturnType());
        }
        this.e = arrayList2;
        List list2 = this.d;
        ArrayList arrayList3 = new ArrayList(ws.T(list2));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            Class<?> returnType = ((Method) it2.next()).getReturnType();
            returnType.getClass();
            Class<?> cls2 = (Class) tf2.c.get(returnType);
            if (cls2 != null) {
                returnType = cls2;
            }
            arrayList3.add(returnType);
        }
        this.f = arrayList3;
        List list3 = this.d;
        ArrayList arrayList4 = new ArrayList(ws.T(list3));
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((Method) it3.next()).getDefaultValue());
        }
        this.g = arrayList4;
        if (this.c == g6.i && h6Var == h6.h) {
            ArrayList arrayList5 = this.b;
            arrayList5.getClass();
            ArrayList arrayList6 = new ArrayList(ws.T(arrayList5));
            Iterator it4 = arrayList5.iterator();
            boolean z = false;
            while (it4.hasNext()) {
                Object next = it4.next();
                boolean z2 = true;
                if (!z && a21.h(next, "value")) {
                    z = true;
                    z2 = false;
                }
                if (z2) {
                    arrayList6.add(next);
                }
            }
            if (arrayList6.isEmpty()) {
                return;
            }
            w82.t("Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.");
            throw null;
        }
    }

    @Override // defpackage.um
    public final List a() {
        return this.e;
    }

    @Override // defpackage.um
    public final /* bridge */ /* synthetic */ Member b() {
        return null;
    }

    @Override // defpackage.um
    public final boolean c() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x008a, code lost:
    
        if (r12.isInstance(r9) == false) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x013c A[LOOP:0: B:4:0x001a->B:13:0x013c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0091 A[SYNTHETIC] */
    @Override // defpackage.um
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object call(java.lang.Object[] r19) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i6.call(java.lang.Object[]):java.lang.Object");
    }

    @Override // defpackage.um
    public final Type getReturnType() {
        return this.a;
    }
}

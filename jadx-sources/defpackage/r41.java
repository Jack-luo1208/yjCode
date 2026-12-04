package defpackage;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class r41 implements InvocationHandler {
    public boolean a;
    public String b;
    public final ArrayList c;

    public r41(ArrayList arrayList) {
        this.c = arrayList;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        obj.getClass();
        method.getClass();
        if (objArr == null) {
            objArr = new Object[0];
        }
        String name = method.getName();
        Class<?> returnType = method.getReturnType();
        if (a21.h(name, "supports") && a21.h(Boolean.TYPE, returnType)) {
            return Boolean.TRUE;
        }
        if (a21.h(name, "unsupported") && a21.h(Void.TYPE, returnType)) {
            this.a = true;
            return null;
        }
        boolean h = a21.h(name, "protocols");
        ArrayList arrayList = this.c;
        if (h && objArr.length == 0) {
            return arrayList;
        }
        if ((a21.h(name, "selectProtocol") || a21.h(name, "select")) && String.class.equals(returnType) && objArr.length == 1) {
            Object obj2 = objArr[0];
            if (obj2 instanceof List) {
                List list = (List) obj2;
                int size = list.size();
                if (size >= 0) {
                    int i = 0;
                    while (true) {
                        Object obj3 = list.get(i);
                        if (obj3 == null) {
                            ya.v("null cannot be cast to non-null type kotlin.String");
                            return null;
                        }
                        String str = (String) obj3;
                        if (!arrayList.contains(str)) {
                            if (i == size) {
                                break;
                            }
                            i++;
                        } else {
                            this.b = str;
                            return str;
                        }
                    }
                }
                String str2 = (String) arrayList.get(0);
                this.b = str2;
                return str2;
            }
        }
        if ((!a21.h(name, "protocolSelected") && !a21.h(name, "selected")) || objArr.length != 1) {
            return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
        }
        Object obj4 = objArr[0];
        if (obj4 != null) {
            this.b = (String) obj4;
            return null;
        }
        ya.v("null cannot be cast to non-null type kotlin.String");
        return null;
    }
}

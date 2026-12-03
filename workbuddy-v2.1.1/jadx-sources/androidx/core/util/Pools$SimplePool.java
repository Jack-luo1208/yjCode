package androidx.core.util;

import defpackage.ly1;
import defpackage.w82;
import defpackage.ya;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class Pools$SimplePool implements ly1 {
    public final Object[] a;
    public int b;

    public Pools$SimplePool(int i) {
        if (i > 0) {
            this.a = new Object[i];
        } else {
            ya.i("The max pool size must be > 0");
            throw null;
        }
    }

    @Override // defpackage.ly1
    public boolean a(Object obj) {
        obj.getClass();
        int i = this.b;
        int i2 = 0;
        while (true) {
            Object[] objArr = this.a;
            if (i2 >= i) {
                int i3 = this.b;
                if (i3 >= objArr.length) {
                    return false;
                }
                objArr[i3] = obj;
                this.b = i3 + 1;
                return true;
            }
            if (objArr[i2] == obj) {
                w82.r("Already in the pool!");
                return false;
            }
            i2++;
        }
    }

    @Override // defpackage.ly1
    public Object b() {
        int i = this.b;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.a;
        Object obj = objArr[i2];
        obj.getClass();
        objArr[i2] = null;
        this.b--;
        return obj;
    }
}

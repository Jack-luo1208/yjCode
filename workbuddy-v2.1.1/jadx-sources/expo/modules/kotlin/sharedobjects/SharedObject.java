package expo.modules.kotlin.sharedobjects;

import defpackage.bi1;
import defpackage.di1;
import defpackage.i9;
import defpackage.ir2;
import defpackage.is1;
import defpackage.ix;
import defpackage.pk2;
import defpackage.xa;
import expo.modules.kotlin.jni.JNIUtils;
import expo.modules.kotlin.jni.JSIContext;
import expo.modules.kotlin.jni.JavaScriptWeakObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lexpo/modules/kotlin/sharedobjects/SharedObject;", "", "", "getSharedObjectId", "()I", "expo-modules-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public class SharedObject {
    public int h = 0;
    public WeakReference i;

    public SharedObject(pk2 pk2Var) {
        this.i = new WeakReference(pk2Var);
    }

    /* renamed from: getSharedObjectId, reason: from getter */
    private final int getH() {
        return this.h;
    }

    public void b() {
    }

    public final void j(String str, Object[] objArr) {
        pk2 pk2Var;
        SharedObject l;
        int i = this.h;
        pk2 pk2Var2 = (pk2) this.i.get();
        if (pk2Var2 != null && (l = pk2Var2.e().l(i)) != null) {
            i9 e = pk2Var2.e();
            e.getClass();
            synchronized (e) {
                Pair pair = (Pair) ((LinkedHashMap) e.d).get(new ir2(l.h));
                r2 = pair != null ? (JavaScriptWeakObject) pair.i : null;
            }
        }
        if (r2 == null || (pk2Var = (pk2) this.i.get()) == null) {
            return;
        }
        JSIContext d = pk2Var.d();
        try {
            ArrayList arrayList = new ArrayList(objArr.length);
            for (Object obj : objArr) {
                arrayList.add(is1.f(2, obj));
            }
            JNIUtils.emitEvent(r2, d, str, arrayList.toArray(new Object[0]));
        } catch (Throwable th) {
            di1 di1Var = ix.a;
            String str2 = "Unable to send event '" + str + "' by shared object of type " + getClass().getSimpleName();
            di1Var.getClass();
            di1Var.a(bi1.Error, str2, th);
        }
    }

    public final xa m() {
        pk2 pk2Var = (pk2) this.i.get();
        if (pk2Var != null) {
            return pk2Var.a();
        }
        return null;
    }

    public void n() {
        b();
    }
}

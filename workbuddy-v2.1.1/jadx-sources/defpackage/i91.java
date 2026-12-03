package defpackage;

import com.facebook.react.bridge.Promise;
import expo.modules.kotlin.exception.CodedException;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class i91 implements h02 {
    public final Promise a;

    public i91(Promise promise) {
        promise.getClass();
        this.a = promise;
    }

    @Override // defpackage.h02
    public final void a() {
        resolve((Object) null);
    }

    @Override // defpackage.h02
    public final void b(boolean z) {
        resolve(Boolean.valueOf(z));
    }

    @Override // defpackage.h02
    public final void c(int i) {
        resolve(Integer.valueOf(i));
    }

    @Override // defpackage.h02
    public final void d(double d) {
        resolve(Double.valueOf(d));
    }

    @Override // defpackage.h02
    public final void e(float f) {
        resolve(Float.valueOf(f));
    }

    @Override // defpackage.h02
    public final void f(CodedException codedException) {
        reject(codedException.getCode(), codedException.getLocalizedMessage(), codedException.getCause());
    }

    @Override // defpackage.h02
    public final void g(Map map) {
        resolve(map);
    }

    @Override // defpackage.h02
    public final void reject(String str, String str2, Throwable th) {
        this.a.reject(str, str2, th);
    }

    @Override // defpackage.h02
    public final void resolve(Object obj) {
        this.a.resolve(is1.f(6, obj));
    }

    @Override // defpackage.h02
    public final void resolve(String str) {
        str.getClass();
        resolve((Object) str);
    }
}

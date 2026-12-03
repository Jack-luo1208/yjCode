package defpackage;

import com.facebook.react.bridge.Promise;
import com.facebook.react.modules.image.ImageLoaderModule;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class oy0 extends of {
    public final /* synthetic */ ImageLoaderModule a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Promise c;

    public oy0(ImageLoaderModule imageLoaderModule, int i, Promise promise) {
        this.a = imageLoaderModule;
        this.b = i;
        this.c = promise;
    }

    @Override // defpackage.of
    public final void e(sz szVar) {
        try {
            this.a.removeRequest(this.b);
            this.c.reject("E_PREFETCH_FAILURE", ((v) szVar).d());
        } finally {
            szVar.close();
        }
    }

    @Override // defpackage.of
    public final void f(v vVar) {
        Promise promise = this.c;
        if (vVar.g()) {
            try {
                this.a.removeRequest(this.b);
                promise.resolve(Boolean.TRUE);
            } catch (Exception e) {
                promise.reject("E_PREFETCH_FAILURE", e);
            } finally {
                vVar.close();
            }
        }
    }
}

package defpackage;

import android.graphics.drawable.Animatable;
import com.facebook.react.uimanager.events.EventDispatcher;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class d92 extends oo0 implements tw {
    public final /* synthetic */ EventDispatcher k;
    public final /* synthetic */ e92 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d92(EventDispatcher eventDispatcher, e92 e92Var) {
        super(new y82());
        this.k = eventDispatcher;
        this.l = e92Var;
    }

    @Override // defpackage.tw
    public final void b(String str) {
        str.getClass();
    }

    @Override // defpackage.tw
    public final void d(String str, Object obj) {
        str.getClass();
    }

    @Override // defpackage.tw
    public final void i(String str, Object obj) {
        str.getClass();
        e92 e92Var = this.l;
        this.k.a(new ky0(a21.D(e92Var), e92Var.getId(), 4));
    }

    @Override // defpackage.tw
    public final void j(String str, Object obj, Animatable animatable) {
        iy0 iy0Var = (iy0) obj;
        str.getClass();
        if (iy0Var != null) {
            e92 e92Var = this.l;
            if (e92Var.getImageSource$ReactAndroid() != null) {
                int D = a21.D(e92Var);
                int id = e92Var.getId();
                bz0 imageSource$ReactAndroid = e92Var.getImageSource$ReactAndroid();
                ky0 ky0Var = new ky0(D, id, 2, null, imageSource$ReactAndroid != null ? imageSource$ReactAndroid.a : null, iy0Var.d(), iy0Var.a(), 0, 0);
                EventDispatcher eventDispatcher = this.k;
                eventDispatcher.a(ky0Var);
                eventDispatcher.a(new ky0(a21.D(e92Var), e92Var.getId(), 3));
            }
        }
    }

    @Override // defpackage.tw
    public final void k(String str, Throwable th) {
        str.getClass();
        th.getClass();
    }

    @Override // defpackage.oo0, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        int i2;
        e92 e92Var = this.l;
        if (e92Var.getImageSource$ReactAndroid() == null) {
            i2 = i;
        } else {
            int D = a21.D(e92Var);
            int id = e92Var.getId();
            bz0 imageSource$ReactAndroid = e92Var.getImageSource$ReactAndroid();
            i2 = i;
            this.k.a(new ky0(D, id, 5, null, imageSource$ReactAndroid != null ? imageSource$ReactAndroid.a : null, 0, 0, i2, 10000));
        }
        return super.onLevelChange(i2);
    }

    @Override // defpackage.tw
    public final void r(String str, Throwable th) {
        str.getClass();
        th.getClass();
        e92 e92Var = this.l;
        this.k.a(new ky0(a21.D(e92Var), e92Var.getId(), 1, th.getMessage(), null, 0, 0, 0, 0));
    }
}

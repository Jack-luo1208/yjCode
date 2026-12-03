package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class cp1 extends w02 implements s81, x81 {
    public cp1(Class cls, String str, String str2, int i) {
        super(qm.NO_RECEIVER, cls, str, str2, i);
    }

    @Override // defpackage.v91, defpackage.o91
    public final q91 b() {
        return ((s81) getReflected()).b();
    }

    @Override // defpackage.qm
    public final k71 computeReflected() {
        return ah2.a.d(this);
    }

    @Override // defpackage.x81
    public final t81 e() {
        return ((s81) getReflected()).e();
    }

    @Override // defpackage.o91
    public Object get(Object obj) {
        return b().call(obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return get(obj);
    }
}

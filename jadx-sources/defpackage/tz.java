package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tz implements sy2 {
    public final /* synthetic */ int a;

    @Override // defpackage.sy2
    public final Object get() {
        switch (this.a) {
            case 0:
                return m83.G(b0.h);
            case 1:
                int min = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
                int i = min < 16777216 ? 1048576 : min < 33554432 ? 2097152 : 4194304;
                return new wl1(i, Integer.MAX_VALUE, i, i / 8);
            case 2:
                return Boolean.TRUE;
            default:
                return Boolean.FALSE;
        }
    }
}

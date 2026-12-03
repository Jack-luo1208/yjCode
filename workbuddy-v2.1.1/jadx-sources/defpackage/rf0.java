package defpackage;

import expo.modules.fetch.NativeResponse;
import expo.modules.kotlin.jni.NativeArrayBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rf0 implements Function1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ NativeResponse i;
    public final /* synthetic */ h02 j;

    public /* synthetic */ rf0(NativeResponse nativeResponse, h02 h02Var, int i) {
        this.h = i;
        this.i = nativeResponse;
        this.j = h02Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.h;
        h02 h02Var = this.j;
        NativeResponse nativeResponse = this.i;
        switch (i) {
            case 0:
                ((aj2) obj).getClass();
                h02Var.resolve(new NativeArrayBuffer(nativeResponse.k.b(true)));
                break;
            default:
                ((aj2) obj).getClass();
                byte[] array = nativeResponse.k.b(false).array();
                array.getClass();
                h02Var.resolve(new String(array, zo.a));
                break;
        }
        return Unit.INSTANCE;
    }
}

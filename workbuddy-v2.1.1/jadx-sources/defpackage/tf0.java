package defpackage;

import com.facebook.react.modules.blob.BlobModule;
import expo.modules.fetch.NativeRequest;
import expo.modules.fetch.NativeResponse;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tf0 implements Function1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ xf0 i;

    public /* synthetic */ tf0(xf0 xf0Var, int i) {
        this.h = i;
        this.i = xf0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.h;
        xf0 xf0Var = this.i;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                byte[] bArr = (byte[]) objArr[0];
                BlobModule blobModule = (BlobModule) xf0Var.d().getNativeModule(BlobModule.class);
                if (blobModule != null) {
                    return blobModule.store(bArr);
                }
                throw new bs(21);
            case 1:
                ((Object[]) obj).getClass();
                return new NativeResponse(xf0Var.b(), (ey) xf0Var.f.getValue());
            default:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                return new NativeRequest(xf0Var.b(), (NativeResponse) objArr2[0]);
        }
    }
}

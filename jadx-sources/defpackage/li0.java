package defpackage;

import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class li0 extends ez2 implements Function2 {
    public final /* synthetic */ InputStream h;
    public final /* synthetic */ FileOutputStream i;
    public final /* synthetic */ jr0 j;
    public final /* synthetic */ xr0 k;
    public final /* synthetic */ String l;
    public final /* synthetic */ long m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li0(InputStream inputStream, FileOutputStream fileOutputStream, jr0 jr0Var, xr0 xr0Var, String str, long j, pw pwVar) {
        super(2, pwVar);
        this.h = inputStream;
        this.i = fileOutputStream;
        this.j = jr0Var;
        this.k = xr0Var;
        this.l = str;
        this.m = j;
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        return new li0(this.h, this.i, this.j, this.k, this.l, this.m, pwVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((li0) create((ey) obj, (pw) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        f73.f0(obj);
        byte[] bArr = new byte[8192];
        long j = 0;
        long j2 = 0;
        while (true) {
            int read = this.h.read(bArr);
            long j3 = this.m;
            String str = this.l;
            xr0 xr0Var = this.k;
            if (read == -1) {
                xr0Var.f(str, new Long(j), new Long(j3));
                return Unit.INSTANCE;
            }
            f73.v(getContext());
            this.i.write(bArr, 0, read);
            j += read;
            long longValue = ((Number) this.j.invoke()).longValue();
            if (longValue - j2 >= 100) {
                xr0Var.f(str, new Long(j), new Long(j3));
                j2 = longValue;
            }
        }
    }
}

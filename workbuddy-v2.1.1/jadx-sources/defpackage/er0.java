package defpackage;

import com.facebook.react.devsupport.inspector.FrameTimingSequence;
import com.facebook.react.devsupport.inspector.FrameTimingsObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class er0 extends ez2 implements Function2 {
    public final /* synthetic */ FrameTimingsObserver h;
    public final /* synthetic */ int i;
    public final /* synthetic */ int j;
    public final /* synthetic */ long k;
    public final /* synthetic */ long l;
    public final /* synthetic */ byte[] m;
    public final /* synthetic */ long n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public er0(FrameTimingsObserver frameTimingsObserver, int i, int i2, long j, long j2, byte[] bArr, long j3, pw pwVar) {
        super(2, pwVar);
        this.h = frameTimingsObserver;
        this.i = i;
        this.j = i2;
        this.k = j;
        this.l = j2;
        this.m = bArr;
        this.n = j3;
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        return new er0(this.h, this.i, this.j, this.k, this.l, this.m, this.n, pwVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((er0) create((ey) obj, (pw) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        Function1 function1;
        f73.f0(obj);
        function1 = this.h.onFrameTimingSequence;
        function1.invoke(new FrameTimingSequence(this.i, this.j, this.k, this.l, this.m, this.n));
        return Unit.INSTANCE;
    }
}

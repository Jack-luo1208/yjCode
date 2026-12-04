package defpackage;

import expo.modules.webview.DomWebView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class x80 extends ez2 implements Function2 {
    public int h;
    public final /* synthetic */ DomWebView i;
    public final /* synthetic */ int j;
    public final /* synthetic */ String k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x80(DomWebView domWebView, int i, String str, pw pwVar) {
        super(2, pwVar);
        this.i = domWebView;
        this.j = i;
        this.k = str;
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        return new x80(this.i, this.j, this.k, pwVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((x80) create((ey) obj, (pw) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        Object nativeJsiEvalSync;
        int i = this.h;
        if (i != 0) {
            if (i == 1) {
                f73.f0(obj);
                return obj;
            }
            w82.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        f73.f0(obj);
        String str = this.k;
        str.getClass();
        this.h = 1;
        nativeJsiEvalSync = this.i.nativeJsiEvalSync(this.j, str, this);
        fy fyVar = fy.h;
        return nativeJsiEvalSync == fyVar ? fyVar : nativeJsiEvalSync;
    }
}

package io.github.expo.modules.v2.async;

import defpackage.e00;
import defpackage.ey;
import defpackage.ez2;
import defpackage.f73;
import defpackage.fy;
import defpackage.pw;
import defpackage.w82;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ley;", "", "<anonymous>", "(Ley;)V"}, k = 3, mv = {2, 2, 0})
@e00(c = "io.github.expo.modules.v2.async.PromiseHandle$launch$1$1", f = "PromiseHandle.kt", l = {61}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class PromiseHandle$launch$1$1 extends ez2 implements Function2 {
    final /* synthetic */ Function1 $block;
    final /* synthetic */ boolean $buffered;
    final /* synthetic */ TypeDescriptor $type;
    Object L$0;
    int label;
    final /* synthetic */ PromiseHandle this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromiseHandle$launch$1$1(PromiseHandle promiseHandle, Function1 function1, TypeDescriptor typeDescriptor, boolean z, pw pwVar) {
        super(2, pwVar);
        this.this$0 = promiseHandle;
        this.$block = function1;
        this.$type = typeDescriptor;
        this.$buffered = z;
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        return new PromiseHandle$launch$1$1(this.this$0, this.$block, this.$type, this.$buffered, pwVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ey eyVar, pw pwVar) {
        return ((PromiseHandle$launch$1$1) create(eyVar, pwVar)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        PromiseHandle promiseHandle;
        int i = this.label;
        try {
            if (i == 0) {
                f73.f0(obj);
                promiseHandle = this.this$0;
                Function1 function1 = this.$block;
                this.L$0 = promiseHandle;
                this.label = 1;
                obj = function1.invoke(this);
                fy fyVar = fy.h;
                if (obj == fyVar) {
                    return fyVar;
                }
            } else {
                if (i != 1) {
                    w82.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                promiseHandle = (PromiseHandle) this.L$0;
                f73.f0(obj);
            }
            promiseHandle.resolve(obj, this.$type, this.$buffered);
        } catch (CancellationException e) {
            this.this$0.reject(e);
            throw e;
        } catch (Throwable th) {
            this.this$0.reject(th);
        }
        return Unit.INSTANCE;
    }
}

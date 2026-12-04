package io.github.expo.modules.v2.async;

import defpackage.vx;
import defpackage.xx;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010¨\u0006\u0011"}, d2 = {"Lio/github/expo/modules/v2/async/JSDispatcher;", "Lxx;", "Lio/github/expo/modules/v2/async/JSScheduler;", "scheduler", "<init>", "(Lio/github/expo/modules/v2/async/JSScheduler;)V", "Lvx;", "context", "Ljava/lang/Runnable;", "block", "", "dispatch", "(Lvx;Ljava/lang/Runnable;)V", "", "toString", "()Ljava/lang/String;", "Lio/github/expo/modules/v2/async/JSScheduler;", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class JSDispatcher extends xx {
    private final JSScheduler scheduler;

    public JSDispatcher(JSScheduler jSScheduler) {
        jSScheduler.getClass();
        this.scheduler = jSScheduler;
    }

    @Override // defpackage.xx
    public void dispatch(vx context, Runnable block) {
        context.getClass();
        block.getClass();
        this.scheduler.post(block);
    }

    @Override // defpackage.xx
    public String toString() {
        return "JSDispatcher";
    }
}

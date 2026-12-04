package io.github.expo.modules.v2.errors;

import defpackage.f73;
import io.github.expo.modules.v2.JavaScriptThrowable;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lio/github/expo/modules/v2/errors/ThrowableHelper;", "", "<init>", "()V", "codeOf", "", "throwable", "", "messageOf", "describe", "", "(Ljava/lang/Throwable;)[Ljava/lang/String;", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ThrowableHelper {
    public static final ThrowableHelper INSTANCE = new ThrowableHelper();

    private ThrowableHelper() {
    }

    public static final String[] describe(Throwable throwable) {
        throwable.getClass();
        ThrowableHelper throwableHelper = INSTANCE;
        return new String[]{throwableHelper.codeOf(throwable), throwableHelper.messageOf(throwable), f73.Z(throwable)};
    }

    public final String codeOf(Throwable throwable) {
        throwable.getClass();
        return throwable instanceof JavaScriptThrowable ? ((JavaScriptThrowable) throwable).getCode() : throwable.getClass().getName();
    }

    public final String messageOf(Throwable throwable) {
        throwable.getClass();
        String message = throwable.getMessage();
        return message == null ? throwable.toString() : message;
    }
}

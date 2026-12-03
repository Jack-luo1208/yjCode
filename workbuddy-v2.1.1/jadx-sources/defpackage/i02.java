package defpackage;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class i02 implements Promise {
    public final /* synthetic */ Function1 a;
    public final /* synthetic */ h02 b;

    public i02(Function1 function1, h02 h02Var) {
        this.a = function1;
        this.b = h02Var;
    }

    @Override // com.facebook.react.bridge.Promise
    public final void reject(String str) {
        str.getClass();
        this.b.reject("UnknownCode", str, null);
    }

    @Override // com.facebook.react.bridge.Promise
    public final void reject(String str, WritableMap writableMap) {
        writableMap.getClass();
        this.b.reject(str, null, null);
    }

    @Override // com.facebook.react.bridge.Promise
    public final void reject(String str, String str2) {
        this.b.reject(str, str2, null);
    }

    @Override // com.facebook.react.bridge.Promise
    public final void reject(String str, String str2, WritableMap writableMap) {
        writableMap.getClass();
        this.b.reject(str, str2, null);
    }

    @Override // com.facebook.react.bridge.Promise
    public final void reject(String str, String str2, Throwable th) {
        this.b.reject(str, str2, th);
    }

    @Override // com.facebook.react.bridge.Promise
    public final void reject(String str, String str2, Throwable th, WritableMap writableMap) {
        if (str == null) {
            str = "UnknownCode";
        }
        this.b.reject(str, str2, th);
    }

    @Override // com.facebook.react.bridge.Promise
    public final void reject(String str, Throwable th) {
        this.b.reject(str, null, th);
    }

    @Override // com.facebook.react.bridge.Promise
    public final void reject(String str, Throwable th, WritableMap writableMap) {
        writableMap.getClass();
        this.b.reject(str, null, th);
    }

    @Override // com.facebook.react.bridge.Promise
    public final void reject(Throwable th) {
        th.getClass();
        this.b.reject("UnknownCode", null, th);
    }

    @Override // com.facebook.react.bridge.Promise
    public final void reject(Throwable th, WritableMap writableMap) {
        th.getClass();
        writableMap.getClass();
        this.b.reject("UnknownCode", null, th);
    }

    @Override // com.facebook.react.bridge.Promise
    public final void resolve(Object obj) {
        this.a.invoke(obj);
    }
}

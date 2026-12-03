package defpackage;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.modules.permissions.PermissionsModule;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dx1 implements Callback {
    public final /* synthetic */ Promise h;
    public final /* synthetic */ PermissionsModule i;
    public final /* synthetic */ String j;

    public dx1(Promise promise, PermissionsModule permissionsModule, String str) {
        this.h = promise;
        this.i = permissionsModule;
        this.j = str;
    }

    @Override // com.facebook.react.bridge.Callback
    public final void invoke(Object... objArr) {
        String str;
        String str2;
        String str3;
        objArr.getClass();
        Object obj = objArr[0];
        obj.getClass();
        int[] iArr = (int[]) obj;
        int length = iArr.length;
        Promise promise = this.h;
        PermissionsModule permissionsModule = this.i;
        if (length != 0 && iArr[0] == 0) {
            str3 = permissionsModule.GRANTED;
            promise.resolve(str3);
            return;
        }
        Object obj2 = objArr[1];
        obj2.getClass();
        if (((zw1) obj2).shouldShowRequestPermissionRationale(this.j)) {
            str2 = permissionsModule.DENIED;
            promise.resolve(str2);
        } else {
            str = permissionsModule.NEVER_ASK_AGAIN;
            promise.resolve(str);
        }
    }
}

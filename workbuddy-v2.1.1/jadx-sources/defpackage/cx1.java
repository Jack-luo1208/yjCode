package defpackage;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.modules.permissions.PermissionsModule;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cx1 implements Callback {
    public final /* synthetic */ ArrayList h;
    public final /* synthetic */ WritableNativeMap i;
    public final /* synthetic */ PermissionsModule j;
    public final /* synthetic */ Promise k;

    public cx1(ArrayList arrayList, WritableNativeMap writableNativeMap, PermissionsModule permissionsModule, Promise promise) {
        this.h = arrayList;
        this.i = writableNativeMap;
        this.j = permissionsModule;
        this.k = promise;
    }

    @Override // com.facebook.react.bridge.Callback
    public final void invoke(Object... objArr) {
        String str;
        String str2;
        String str3;
        objArr.getClass();
        int i = 0;
        Object obj = objArr[0];
        obj.getClass();
        int[] iArr = (int[]) obj;
        Object obj2 = objArr[1];
        obj2.getClass();
        zw1 zw1Var = (zw1) obj2;
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        while (true) {
            WritableNativeMap writableNativeMap = this.i;
            if (i >= size) {
                this.k.resolve(writableNativeMap);
                return;
            }
            Object obj3 = arrayList.get(i);
            obj3.getClass();
            String str4 = (String) obj3;
            int length = iArr.length;
            PermissionsModule permissionsModule = this.j;
            if (length > i && iArr[i] == 0) {
                str3 = permissionsModule.GRANTED;
                writableNativeMap.putString(str4, str3);
            } else if (zw1Var.shouldShowRequestPermissionRationale(str4)) {
                str2 = permissionsModule.DENIED;
                writableNativeMap.putString(str4, str2);
            } else {
                str = permissionsModule.NEVER_ASK_AGAIN;
                writableNativeMap.putString(str4, str);
            }
            i++;
        }
    }
}

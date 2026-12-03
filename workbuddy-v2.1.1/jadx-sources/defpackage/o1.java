package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.modules.accessibilityinfo.AccessibilityInfoModule;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o1 extends ContentObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o1(AccessibilityInfoModule accessibilityInfoModule, Handler handler, int i) {
        super(handler);
        this.a = i;
        this.b = accessibilityInfoModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(py2 py2Var) {
        super(new Handler());
        this.a = 2;
        this.b = py2Var;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.a) {
            case 2:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        Cursor cursor;
        switch (this.a) {
            case 0:
                onChange(z, null);
                break;
            case 1:
                onChange(z, null);
                break;
            default:
                py2 py2Var = (py2) this.b;
                if (py2Var.i && (cursor = py2Var.j) != null && !cursor.isClosed()) {
                    py2Var.h = py2Var.j.requery();
                    break;
                }
                break;
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        ReactApplicationContext reactApplicationContext;
        ReactApplicationContext reactApplicationContext2;
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                AccessibilityInfoModule accessibilityInfoModule = (AccessibilityInfoModule) obj;
                reactApplicationContext = accessibilityInfoModule.getReactApplicationContext();
                if (reactApplicationContext.hasActiveReactInstance()) {
                    accessibilityInfoModule.updateAndSendReduceMotionChangeEvent();
                    break;
                }
                break;
            case 1:
                AccessibilityInfoModule accessibilityInfoModule2 = (AccessibilityInfoModule) obj;
                reactApplicationContext2 = accessibilityInfoModule2.getReactApplicationContext();
                if (reactApplicationContext2.hasActiveReactInstance()) {
                    accessibilityInfoModule2.updateAndSendHighTextContrastChangeEvent();
                    break;
                }
                break;
            default:
                super.onChange(z, uri);
                break;
        }
    }
}

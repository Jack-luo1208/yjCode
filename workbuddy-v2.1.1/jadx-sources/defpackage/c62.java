package defpackage;

import ai.workbuddy.mobile.MainActivity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class c62 extends x7 implements v10, zw1 {
    public final f62 F;
    public final ez G;

    public c62() {
        MainActivity mainActivity = (MainActivity) this;
        ((g8) this.l.k).k("androidx:appcompat", new v7(mainActivity));
        k(new w7(mainActivity));
        this.G = new ez(2, mainActivity);
        this.F = new o62(mainActivity, new yi1(mainActivity, "main"));
    }

    public void c() {
        ez ezVar = this.G;
        ezVar.h(false);
        super.onBackPressed();
        ezVar.h(true);
    }

    @Override // defpackage.x7, androidx.activity.a, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        this.F.onActivityResult(i, i2, intent);
    }

    @Override // androidx.activity.a, android.app.Activity
    public final void onBackPressed() {
        if (this.F.onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // defpackage.x7, androidx.activity.a, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.F.onConfigurationChanged(configuration);
    }

    @Override // defpackage.x7, androidx.activity.a, defpackage.cu, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.F.onCreate(bundle);
        if (Build.VERSION.SDK_INT < 36 || getApplicationInfo().targetSdkVersion < 36) {
            return;
        }
        a().a(this, this.G);
    }

    @Override // defpackage.x7, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.F.onDestroy();
    }

    @Override // defpackage.x7, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        return this.F.onKeyDown(i, keyEvent) || super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        return this.F.onKeyLongPress(i, keyEvent) || super.onKeyLongPress(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        return this.F.onKeyUp(i, keyEvent) || super.onKeyUp(i, keyEvent);
    }

    @Override // androidx.activity.a, android.app.Activity
    public final void onNewIntent(Intent intent) {
        if (this.F.onNewIntent(intent)) {
            return;
        }
        super.onNewIntent(intent);
    }

    @Override // defpackage.x7, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.F.onPause();
    }

    @Override // defpackage.x7, androidx.activity.a, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        this.F.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // defpackage.x7, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.F.onResume();
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        this.F.onUserLeaveHint();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.F.onWindowFocusChanged(z);
    }
}

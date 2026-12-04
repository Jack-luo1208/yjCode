package com.facebook.react.fabric.mounting.mountitems;

import android.os.Trace;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.fabric.mounting.MountingManager;
import com.facebook.react.fabric.mounting.SurfaceMountingManager;
import defpackage.f00;
import defpackage.ir0;
import defpackage.mx2;
import defpackage.st2;
import defpackage.wg0;
import defpackage.ya;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0010H\u0002J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;", "Lcom/facebook/react/fabric/mounting/mountitems/BatchMountItem;", "surfaceId", "", "intBuffer", "", "objBuffer", "", "", "commitNumber", "<init>", "(I[I[Ljava/lang/Object;I)V", "[Ljava/lang/Object;", "intBufferLen", "objBufferLen", "beginMarkers", "", "reason", "", "endMarkers", "execute", "mountingManager", "Lcom/facebook/react/fabric/mounting/MountingManager;", "getSurfaceId", "isBatchEmpty", "", "toString", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class IntBufferBatchMountItem implements BatchMountItem {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int INSTRUCTION_CREATE = 2;
    public static final int INSTRUCTION_DELETE = 4;
    public static final int INSTRUCTION_FLAG_MULTIPLE = 1;
    public static final int INSTRUCTION_INSERT = 8;
    public static final int INSTRUCTION_REMOVE = 16;
    public static final int INSTRUCTION_UPDATE_EVENT_EMITTER = 256;
    public static final int INSTRUCTION_UPDATE_LAYOUT = 128;
    public static final int INSTRUCTION_UPDATE_OVERFLOW_INSET = 1024;
    public static final int INSTRUCTION_UPDATE_PADDING = 512;
    public static final int INSTRUCTION_UPDATE_PROPS = 32;
    public static final int INSTRUCTION_UPDATE_STATE = 64;
    private final int commitNumber;
    private final int[] intBuffer;
    private final int intBufferLen;
    private final Object[] objBuffer;
    private final int objBufferLen;
    private final int surfaceId;

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem$Companion;", "", "<init>", "()V", "INSTRUCTION_FLAG_MULTIPLE", "", "INSTRUCTION_CREATE", "INSTRUCTION_DELETE", "INSTRUCTION_INSERT", "INSTRUCTION_REMOVE", "INSTRUCTION_UPDATE_PROPS", "INSTRUCTION_UPDATE_STATE", "INSTRUCTION_UPDATE_LAYOUT", "INSTRUCTION_UPDATE_EVENT_EMITTER", "INSTRUCTION_UPDATE_PADDING", "INSTRUCTION_UPDATE_OVERFLOW_INSET", "nameForInstructionString", "", "type", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String nameForInstructionString(int type) {
            return type != 2 ? type != 4 ? type != 8 ? type != 16 ? type != 32 ? type != 64 ? type != 128 ? type != 256 ? type != 512 ? type != 1024 ? "UNKNOWN" : "UPDATE_OVERFLOW_INSET" : "UPDATE_PADDING" : "UPDATE_EVENT_EMITTER" : "UPDATE_LAYOUT" : "UPDATE_STATE" : "UPDATE_PROPS" : "REMOVE" : "INSERT" : "DELETE" : "CREATE";
        }
    }

    public IntBufferBatchMountItem(int i, int[] iArr, Object[] objArr, int i2) {
        iArr.getClass();
        objArr.getClass();
        this.surfaceId = i;
        this.intBuffer = iArr;
        this.objBuffer = objArr;
        this.commitNumber = i2;
        this.intBufferLen = iArr.length;
        this.objBufferLen = objArr.length;
    }

    private final void beginMarkers(String reason) {
        Trace.beginSection(f00.p0("IntBufferBatchMountItem::" + reason));
        int i = this.commitNumber;
        if (i > 0) {
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_BATCH_EXECUTION_START, null, i);
        }
    }

    private final void endMarkers() {
        int i = this.commitNumber;
        if (i > 0) {
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_BATCH_EXECUTION_END, null, i);
        }
        Trace.endSection();
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public void execute(MountingManager mountingManager) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        mountingManager.getClass();
        SurfaceMountingManager surfaceManager = mountingManager.getSurfaceManager(this.surfaceId);
        if (surfaceManager == null) {
            wg0.i("IntBufferBatchMountItem", "Skipping batch of MountItems; no SurfaceMountingManager found for [%d].", Integer.valueOf(this.surfaceId));
            return;
        }
        if (surfaceManager.getIsStopped()) {
            wg0.i("IntBufferBatchMountItem", "Skipping batch of MountItems; was stopped [%d].", Integer.valueOf(this.surfaceId));
            return;
        }
        if (ir0.d.enableFabricLogs()) {
            wg0.b("IntBufferBatchMountItem", "Executing IntBufferBatchMountItem on surface [%d]", Integer.valueOf(this.surfaceId));
        }
        beginMarkers("mountViews");
        int i6 = 0;
        int i7 = 0;
        while (i6 < this.intBufferLen) {
            int[] iArr = this.intBuffer;
            int i8 = i6 + 1;
            int i9 = iArr[i6];
            int i10 = i9 & (-2);
            if ((i9 & 1) != 0) {
                int i11 = iArr[i8];
                i8 = i6 + 2;
                i = i11;
            } else {
                i = 1;
            }
            String[] strArr = {"numInstructions", String.valueOf(i)};
            String j = st2.j("IntBufferBatchMountItem::mountInstructions::", INSTANCE.nameForInstructionString(i10));
            StringBuilder sb = new StringBuilder();
            String str = strArr[0];
            String str2 = strArr[1];
            sb.append(str);
            sb.append('=');
            sb.append(str2);
            Trace.beginSection(f00.p0(j + "|" + sb.toString()));
            int i12 = i7;
            i6 = i8;
            for (int i13 = 0; i13 < i; i13++) {
                if (i10 == 2) {
                    int i14 = i6;
                    int i15 = i12 + 1;
                    String str3 = (String) this.objBuffer[i12];
                    if (str3 == null) {
                        str3 = "";
                    }
                    String fabricComponentName = FabricNameComponentMapping.getFabricComponentName(str3);
                    int i16 = this.intBuffer[i14];
                    Object obj = this.objBuffer[i15];
                    obj.getClass();
                    ReadableMap readableMap = (ReadableMap) obj;
                    Object[] objArr = this.objBuffer;
                    int i17 = i12 + 3;
                    mx2 mx2Var = (mx2) objArr[i12 + 2];
                    i12 += 4;
                    int i18 = i14 + 2;
                    surfaceManager.createView$ReactAndroid(fabricComponentName, i16, readableMap, mx2Var, (EventEmitterWrapper) objArr[i17], this.intBuffer[i14 + 1] == 1);
                    i6 = i18;
                } else if (i10 != 4) {
                    if (i10 == 8) {
                        int i19 = i6;
                        int[] iArr2 = this.intBuffer;
                        int i20 = iArr2[i19];
                        int i21 = i19 + 2;
                        int i22 = iArr2[i19 + 1];
                        i2 = i19 + 3;
                        surfaceManager.addViewAt(i22, i20, iArr2[i21]);
                    } else if (i10 != 16) {
                        if (i10 == 32) {
                            int i23 = i6;
                            i3 = i23 + 1;
                            int i24 = this.intBuffer[i23];
                            i4 = i12 + 1;
                            Object obj2 = this.objBuffer[i12];
                            obj2.getClass();
                            surfaceManager.updateProps(i24, (ReadableMap) obj2);
                        } else if (i10 == 64) {
                            int i25 = i6;
                            i3 = i25 + 1;
                            int i26 = this.intBuffer[i25];
                            i4 = i12 + 1;
                            surfaceManager.updateState(i26, (mx2) this.objBuffer[i12]);
                        } else if (i10 == 128) {
                            int i27 = i6;
                            int[] iArr3 = this.intBuffer;
                            surfaceManager.updateLayout(iArr3[i27], iArr3[i27 + 1], iArr3[i27 + 2], iArr3[i27 + 3], iArr3[i27 + 4], iArr3[i27 + 5], iArr3[i27 + 6], iArr3[i27 + 7]);
                            i6 = i27 + 8;
                        } else if (i10 != 256) {
                            if (i10 == 512) {
                                int i28 = i6;
                                int[] iArr4 = this.intBuffer;
                                i5 = i28 + 5;
                                surfaceManager.updatePadding(iArr4[i28], iArr4[i28 + 1], iArr4[i28 + 2], iArr4[i28 + 3], iArr4[i28 + 4]);
                            } else {
                                if (i10 != 1024) {
                                    ya.i(st2.e(i10, i6, "Invalid type argument to IntBufferBatchMountItem: ", " at index: "));
                                    return;
                                }
                                int[] iArr5 = this.intBuffer;
                                int i29 = i6;
                                i5 = i29 + 5;
                                surfaceManager.updateOverflowInset(iArr5[i29], iArr5[i6 + 1], iArr5[i29 + 2], iArr5[i29 + 3], iArr5[i29 + 4]);
                            }
                            i6 = i5;
                        } else {
                            i2 = i6;
                            int i30 = i12 + 1;
                            EventEmitterWrapper eventEmitterWrapper = (EventEmitterWrapper) this.objBuffer[i12];
                            if (eventEmitterWrapper != null) {
                                surfaceManager.updateEventEmitter$ReactAndroid(this.intBuffer[i2], eventEmitterWrapper);
                                i12 = i30;
                                i6 = i2 + 1;
                            } else {
                                i12 = i30;
                            }
                        }
                        i6 = i3;
                        i12 = i4;
                    } else {
                        int i31 = i6;
                        int[] iArr6 = this.intBuffer;
                        int i32 = iArr6[i31];
                        int i33 = i31 + 2;
                        int i34 = iArr6[i31 + 1];
                        i2 = i31 + 3;
                        surfaceManager.removeViewAt(i32, i34, iArr6[i33]);
                    }
                    i6 = i2;
                } else {
                    int i35 = i6;
                    surfaceManager.deleteView(this.intBuffer[i35]);
                    i6 = i35 + 1;
                }
            }
            Trace.endSection();
            i7 = i12;
        }
        endMarkers();
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public int getSurfaceId() {
        return this.surfaceId;
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.BatchMountItem
    public boolean isBatchEmpty() {
        return this.intBufferLen == 0;
    }

    public String toString() {
        int i;
        int i2;
        int i3;
        int i4;
        try {
            StringBuilder sb = new StringBuilder();
            int i5 = 1;
            sb.append(String.format(Locale.ROOT, "IntBufferBatchMountItem [surface:%d]:\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.surfaceId)}, 1)));
            int i6 = 0;
            int i7 = 0;
            while (i6 < this.intBufferLen) {
                int[] iArr = this.intBuffer;
                int i8 = i6 + 1;
                int i9 = iArr[i6];
                int i10 = i9 & (-2);
                if ((i9 & i5) != 0) {
                    int i11 = i6 + 2;
                    i = iArr[i8];
                    i8 = i11;
                } else {
                    i = i5;
                }
                i6 = i8;
                int i12 = 0;
                while (i12 < i) {
                    if (i10 != 2) {
                        if (i10 == 4) {
                            i2 = i6 + 1;
                            sb.append(String.format(Locale.ROOT, "DELETE [%d]\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i6])}, 1)));
                        } else if (i10 == 8) {
                            Locale locale = Locale.ROOT;
                            Integer valueOf = Integer.valueOf(this.intBuffer[i6]);
                            int i13 = i6 + 2;
                            Integer valueOf2 = Integer.valueOf(this.intBuffer[i6 + 1]);
                            i6 += 3;
                            sb.append(String.format(locale, "INSERT [%d]->[%d] @%d\n", Arrays.copyOf(new Object[]{valueOf, valueOf2, Integer.valueOf(this.intBuffer[i13])}, 3)));
                        } else if (i10 != 16) {
                            String str = "<hidden>";
                            if (i10 == 32) {
                                i3 = i7 + 1;
                                Object obj = this.objBuffer[i7];
                                if (FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT && (obj == null || (str = obj.toString()) == null)) {
                                    str = "<null>";
                                }
                                i4 = i6 + 1;
                                sb.append(String.format(Locale.ROOT, "UPDATE PROPS [%d]: %s\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i6]), str}, 2)));
                            } else if (i10 == 64) {
                                i3 = i7 + 1;
                                mx2 mx2Var = (mx2) this.objBuffer[i7];
                                if (FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT && (mx2Var == null || (str = mx2Var.toString()) == null)) {
                                    str = "<null>";
                                }
                                i4 = i6 + 1;
                                sb.append(String.format(Locale.ROOT, "UPDATE STATE [%d]: %s\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i6]), str}, 2)));
                            } else if (i10 == 128) {
                                Locale locale2 = Locale.ROOT;
                                Integer valueOf3 = Integer.valueOf(this.intBuffer[i6]);
                                Integer valueOf4 = Integer.valueOf(this.intBuffer[i6 + 1]);
                                Integer valueOf5 = Integer.valueOf(this.intBuffer[i6 + 2]);
                                Integer valueOf6 = Integer.valueOf(this.intBuffer[i6 + 3]);
                                Integer valueOf7 = Integer.valueOf(this.intBuffer[i6 + 4]);
                                Integer valueOf8 = Integer.valueOf(this.intBuffer[i6 + 5]);
                                int i14 = i6 + 7;
                                Integer valueOf9 = Integer.valueOf(this.intBuffer[i6 + 6]);
                                i6 += 8;
                                sb.append(String.format(locale2, "UPDATE LAYOUT [%d]->[%d]: x:%d y:%d w:%d h:%d displayType:%d layoutDirection:%d\n", Arrays.copyOf(new Object[]{valueOf3, valueOf4, valueOf5, valueOf6, valueOf7, valueOf8, valueOf9, Integer.valueOf(this.intBuffer[i14])}, 8)));
                            } else if (i10 == 256) {
                                i7++;
                                i2 = i6 + 1;
                                sb.append(String.format(Locale.ROOT, "UPDATE EVENTEMITTER [%d]\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i6])}, 1)));
                            } else if (i10 == 512) {
                                Locale locale3 = Locale.ROOT;
                                Integer valueOf10 = Integer.valueOf(this.intBuffer[i6]);
                                Integer valueOf11 = Integer.valueOf(this.intBuffer[i6 + 1]);
                                Integer valueOf12 = Integer.valueOf(this.intBuffer[i6 + 2]);
                                int i15 = i6 + 4;
                                Integer valueOf13 = Integer.valueOf(this.intBuffer[i6 + 3]);
                                i6 += 5;
                                sb.append(String.format(locale3, "UPDATE PADDING [%d]: top:%d right:%d bottom:%d left:%d\n", Arrays.copyOf(new Object[]{valueOf10, valueOf11, valueOf12, valueOf13, Integer.valueOf(this.intBuffer[i15])}, 5)));
                            } else {
                                if (i10 != 1024) {
                                    wg0.g("IntBufferBatchMountItem", "String so far: " + ((Object) sb));
                                    throw new IllegalArgumentException("Invalid type argument to IntBufferBatchMountItem: " + i10 + " at index: " + i6);
                                }
                                Locale locale4 = Locale.ROOT;
                                Integer valueOf14 = Integer.valueOf(this.intBuffer[i6]);
                                Integer valueOf15 = Integer.valueOf(this.intBuffer[i6 + 1]);
                                Integer valueOf16 = Integer.valueOf(this.intBuffer[i6 + 2]);
                                int i16 = i6 + 4;
                                Integer valueOf17 = Integer.valueOf(this.intBuffer[i6 + 3]);
                                i6 += 5;
                                sb.append(String.format(locale4, "UPDATE OVERFLOWINSET [%d]: left:%d top:%d right:%d bottom:%d\n", Arrays.copyOf(new Object[]{valueOf14, valueOf15, valueOf16, valueOf17, Integer.valueOf(this.intBuffer[i16])}, 5)));
                            }
                            i7 = i3;
                            i6 = i4;
                        } else {
                            Locale locale5 = Locale.ROOT;
                            Integer valueOf18 = Integer.valueOf(this.intBuffer[i6]);
                            int i17 = i6 + 2;
                            Integer valueOf19 = Integer.valueOf(this.intBuffer[i6 + 1]);
                            i6 += 3;
                            sb.append(String.format(locale5, "REMOVE [%d]->[%d] @%d\n", Arrays.copyOf(new Object[]{valueOf18, valueOf19, Integer.valueOf(this.intBuffer[i17])}, 3)));
                        }
                        i6 = i2;
                    } else {
                        String str2 = (String) this.objBuffer[i7];
                        if (str2 == null) {
                            str2 = "";
                        }
                        String fabricComponentName = FabricNameComponentMapping.getFabricComponentName(str2);
                        i7 += 4;
                        Locale locale6 = Locale.ROOT;
                        int i18 = i6 + 1;
                        Integer valueOf20 = Integer.valueOf(this.intBuffer[i6]);
                        i6 += 2;
                        sb.append(String.format(locale6, "CREATE [%d] - layoutable:%d - %s\n", Arrays.copyOf(new Object[]{valueOf20, Integer.valueOf(this.intBuffer[i18]), fabricComponentName}, 3)));
                    }
                    i12++;
                    i5 = 1;
                }
            }
            return sb.toString();
        } catch (Exception e) {
            wg0.h("IntBufferBatchMountItem", "Caught exception trying to print", e);
            StringBuilder sb2 = new StringBuilder();
            for (int i19 = 0; i19 < this.intBufferLen; i19++) {
                sb2.append(this.intBuffer[i19]);
                sb2.append(", ");
            }
            wg0.g("IntBufferBatchMountItem", sb2.toString());
            for (int i20 = 0; i20 < this.objBufferLen; i20++) {
                Object obj2 = this.objBuffer[i20];
                wg0.g("IntBufferBatchMountItem", obj2 != null ? String.valueOf(obj2) : "null");
            }
            return "";
        }
    }
}

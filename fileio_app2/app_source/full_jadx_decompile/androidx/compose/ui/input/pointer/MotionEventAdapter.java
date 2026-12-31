package androidx.compose.ui.input.pointer;
/* compiled from: MotionEventAdapter.android.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u001f\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0000¢\u0006\u0002\b\u001bJ(\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u000e\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0010J\u001d\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0010H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0014\u0010(\u001a\u00020\u001f*\u00020\u00152\u0006\u0010!\u001a\u00020\u0010H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u00020\u00068\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\u0002\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006)"}, d2 = {"Landroidx/compose/ui/input/pointer/MotionEventAdapter;", "", "()V", "activeHoverIds", "Landroid/util/SparseBooleanArray;", "motionEventToComposePointerIdMap", "Landroid/util/SparseLongArray;", "getMotionEventToComposePointerIdMap$ui_release$annotations", "getMotionEventToComposePointerIdMap$ui_release", "()Landroid/util/SparseLongArray;", "nextId", "", "pointers", "", "Landroidx/compose/ui/input/pointer/PointerInputEventData;", "previousSource", "", "previousToolType", "addFreshIds", "", "motionEvent", "Landroid/view/MotionEvent;", "clearOnDeviceChange", "convertToPointerInputEvent", "Landroidx/compose/ui/input/pointer/PointerInputEvent;", "positionCalculator", "Landroidx/compose/ui/input/pointer/PositionCalculator;", "convertToPointerInputEvent$ui_release", "createPointerInputEventData", "index", "pressed", "", "endStream", "pointerId", "getComposePointerId", "Landroidx/compose/ui/input/pointer/PointerId;", "motionEventPointerId", "getComposePointerId-_I2yYro", "(I)J", "removeStaleIds", "hasPointerId", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MotionEventAdapter {
    public static final int $stable = 8;
    private final android.util.SparseBooleanArray activeHoverIds;
    private final android.util.SparseLongArray motionEventToComposePointerIdMap;
    private long nextId;
    private final java.util.List<androidx.compose.ui.input.pointer.PointerInputEventData> pointers;
    private int previousSource;
    private int previousToolType;

    static {
            return
    }

    public MotionEventAdapter() {
            r1 = this;
            r1.<init>()
            android.util.SparseLongArray r0 = new android.util.SparseLongArray
            r0.<init>()
            r1.motionEventToComposePointerIdMap = r0
            android.util.SparseBooleanArray r0 = new android.util.SparseBooleanArray
            r0.<init>()
            r1.activeHoverIds = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            r1.pointers = r0
            r0 = -1
            r1.previousToolType = r0
            r1.previousSource = r0
            return
    }

    private final void addFreshIds(android.view.MotionEvent r8) {
            r7 = this;
            int r0 = r8.getActionMasked()
            r1 = 1
            if (r0 == 0) goto L28
            r3 = 5
            if (r0 == r3) goto L28
            r3 = 9
            if (r0 == r3) goto L10
            goto L4f
        L10:
            r0 = 0
            int r8 = r8.getPointerId(r0)
            android.util.SparseLongArray r0 = r7.motionEventToComposePointerIdMap
            int r0 = r0.indexOfKey(r8)
            if (r0 >= 0) goto L4f
            android.util.SparseLongArray r0 = r7.motionEventToComposePointerIdMap
            long r3 = r7.nextId
            long r1 = r1 + r3
            r7.nextId = r1
            r0.put(r8, r3)
            goto L4f
        L28:
            int r0 = r8.getActionIndex()
            int r3 = r8.getPointerId(r0)
            android.util.SparseLongArray r4 = r7.motionEventToComposePointerIdMap
            int r4 = r4.indexOfKey(r3)
            if (r4 >= 0) goto L4f
            android.util.SparseLongArray r4 = r7.motionEventToComposePointerIdMap
            long r5 = r7.nextId
            long r1 = r1 + r5
            r7.nextId = r1
            r4.put(r3, r5)
            int r8 = r8.getToolType(r0)
            r0 = 3
            if (r8 != r0) goto L4f
            android.util.SparseBooleanArray r8 = r7.activeHoverIds
            r0 = 1
            r8.put(r3, r0)
        L4f:
            return
    }

    private final void clearOnDeviceChange(android.view.MotionEvent r3) {
            r2 = this;
            int r0 = r3.getPointerCount()
            r1 = 1
            if (r0 == r1) goto L8
            return
        L8:
            r0 = 0
            int r0 = r3.getToolType(r0)
            int r3 = r3.getSource()
            int r1 = r2.previousToolType
            if (r0 != r1) goto L19
            int r1 = r2.previousSource
            if (r3 == r1) goto L27
        L19:
            r2.previousToolType = r0
            r2.previousSource = r3
            android.util.SparseBooleanArray r3 = r2.activeHoverIds
            r3.clear()
            android.util.SparseLongArray r3 = r2.motionEventToComposePointerIdMap
            r3.clear()
        L27:
            return
    }

    private final androidx.compose.ui.input.pointer.PointerInputEventData createPointerInputEventData(androidx.compose.ui.input.pointer.PositionCalculator r32, android.view.MotionEvent r33, int r34, boolean r35) {
            r31 = this;
            r0 = r31
            r1 = r32
            r2 = r33
            r3 = r34
            int r4 = r33.getPointerId(r34)
            long r6 = r0.m4976getComposePointerId_I2yYro(r4)
            float r15 = r33.getPressure(r34)
            float r4 = r33.getX(r34)
            float r5 = r33.getY(r34)
            long r4 = androidx.compose.ui.geometry.OffsetKt.Offset(r4, r5)
            r12 = 3
            r13 = 0
            r10 = 0
            r11 = 0
            r8 = r4
            long r21 = androidx.compose.ui.geometry.Offset.m3593copydBAh8RU$default(r8, r10, r11, r12, r13)
            if (r3 != 0) goto L3e
            float r4 = r33.getRawX()
            float r5 = r33.getRawY()
            long r4 = androidx.compose.ui.geometry.OffsetKt.Offset(r4, r5)
            long r8 = r1.mo5129screenToLocalMKHz9U(r4)
        L3b:
            r10 = r4
            r12 = r8
            goto L55
        L3e:
            int r8 = android.os.Build.VERSION.SDK_INT
            r9 = 29
            if (r8 < r9) goto L4f
            androidx.compose.ui.input.pointer.MotionEventHelper r4 = androidx.compose.ui.input.pointer.MotionEventHelper.INSTANCE
            long r4 = r4.m4977toRawOffsetdBAh8RU(r2, r3)
            long r8 = r1.mo5129screenToLocalMKHz9U(r4)
            goto L3b
        L4f:
            long r8 = r1.mo5128localToScreenMKHz9U(r4)
            r12 = r4
            r10 = r8
        L55:
            int r1 = r33.getToolType(r34)
            if (r1 == 0) goto L8a
            r4 = 1
            if (r1 == r4) goto L83
            r4 = 2
            if (r1 == r4) goto L7c
            r4 = 3
            if (r1 == r4) goto L75
            r4 = 4
            if (r1 == r4) goto L6e
            androidx.compose.ui.input.pointer.PointerType$Companion r1 = androidx.compose.ui.input.pointer.PointerType.Companion
            int r1 = r1.m5126getUnknownT8wyACA()
            goto L90
        L6e:
            androidx.compose.ui.input.pointer.PointerType$Companion r1 = androidx.compose.ui.input.pointer.PointerType.Companion
            int r1 = r1.m5122getEraserT8wyACA()
            goto L90
        L75:
            androidx.compose.ui.input.pointer.PointerType$Companion r1 = androidx.compose.ui.input.pointer.PointerType.Companion
            int r1 = r1.m5123getMouseT8wyACA()
            goto L90
        L7c:
            androidx.compose.ui.input.pointer.PointerType$Companion r1 = androidx.compose.ui.input.pointer.PointerType.Companion
            int r1 = r1.m5124getStylusT8wyACA()
            goto L90
        L83:
            androidx.compose.ui.input.pointer.PointerType$Companion r1 = androidx.compose.ui.input.pointer.PointerType.Companion
            int r1 = r1.m5125getTouchT8wyACA()
            goto L90
        L8a:
            androidx.compose.ui.input.pointer.PointerType$Companion r1 = androidx.compose.ui.input.pointer.PointerType.Companion
            int r1 = r1.m5126getUnknownT8wyACA()
        L90:
            r16 = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            int r4 = r33.getHistorySize()
            r1.<init>(r4)
            int r4 = r33.getHistorySize()
            r5 = 0
            r8 = r5
        La1:
            if (r8 >= r4) goto Ldc
            float r9 = r2.getHistoricalX(r3, r8)
            float r14 = r2.getHistoricalY(r3, r8)
            boolean r17 = java.lang.Float.isInfinite(r9)
            if (r17 != 0) goto Ld9
            boolean r17 = java.lang.Float.isNaN(r9)
            if (r17 != 0) goto Ld9
            boolean r17 = java.lang.Float.isInfinite(r14)
            if (r17 != 0) goto Ld9
            boolean r17 = java.lang.Float.isNaN(r14)
            if (r17 != 0) goto Ld9
            long r28 = androidx.compose.ui.geometry.OffsetKt.Offset(r9, r14)
            androidx.compose.ui.input.pointer.HistoricalChange r9 = new androidx.compose.ui.input.pointer.HistoricalChange
            long r24 = r2.getHistoricalEventTime(r8)
            r30 = 0
            r23 = r9
            r26 = r28
            r23.<init>(r24, r26, r28, r30)
            r1.add(r9)
        Ld9:
            int r8 = r8 + 1
            goto La1
        Ldc:
            int r4 = r33.getActionMasked()
            r8 = 8
            if (r4 != r8) goto Lf8
            r4 = 10
            float r4 = r2.getAxisValue(r4)
            r8 = 9
            float r8 = r2.getAxisValue(r8)
            float r8 = -r8
            r9 = 0
            float r8 = r8 + r9
            long r8 = androidx.compose.ui.geometry.OffsetKt.Offset(r4, r8)
            goto Lfe
        Lf8:
            androidx.compose.ui.geometry.Offset$Companion r4 = androidx.compose.ui.geometry.Offset.Companion
            long r8 = r4.m3615getZeroF1C5BW0()
        Lfe:
            r19 = r8
            android.util.SparseBooleanArray r4 = r0.activeHoverIds
            int r3 = r33.getPointerId(r34)
            boolean r17 = r4.get(r3, r5)
            androidx.compose.ui.input.pointer.PointerInputEventData r3 = new androidx.compose.ui.input.pointer.PointerInputEventData
            r5 = r3
            long r8 = r33.getEventTime()
            r18 = r1
            java.util.List r18 = (java.util.List) r18
            r23 = 0
            r14 = r35
            r5.<init>(r6, r8, r10, r12, r14, r15, r16, r17, r18, r19, r21, r23)
            return r3
    }

    /* renamed from: getComposePointerId-_I2yYro  reason: not valid java name */
    private final long m4976getComposePointerId_I2yYro(int r5) {
            r4 = this;
            android.util.SparseLongArray r0 = r4.motionEventToComposePointerIdMap
            int r0 = r0.indexOfKey(r5)
            if (r0 < 0) goto Lf
            android.util.SparseLongArray r5 = r4.motionEventToComposePointerIdMap
            long r0 = r5.valueAt(r0)
            goto L1b
        Lf:
            long r0 = r4.nextId
            r2 = 1
            long r2 = r2 + r0
            r4.nextId = r2
            android.util.SparseLongArray r2 = r4.motionEventToComposePointerIdMap
            r2.put(r5, r0)
        L1b:
            long r0 = androidx.compose.ui.input.pointer.PointerId.m5026constructorimpl(r0)
            return r0
    }

    public static /* synthetic */ void getMotionEventToComposePointerIdMap$ui_release$annotations() {
            return
    }

    private final boolean hasPointerId(android.view.MotionEvent r5, int r6) {
            r4 = this;
            int r0 = r5.getPointerCount()
            r1 = 0
            r2 = r1
        L6:
            if (r2 >= r0) goto L13
            int r3 = r5.getPointerId(r2)
            if (r3 != r6) goto L10
            r5 = 1
            return r5
        L10:
            int r2 = r2 + 1
            goto L6
        L13:
            return r1
    }

    private final void removeStaleIds(android.view.MotionEvent r5) {
            r4 = this;
            int r0 = r5.getActionMasked()
            r1 = 1
            if (r0 == r1) goto Lb
            r2 = 6
            if (r0 == r2) goto Lb
            goto L26
        Lb:
            int r0 = r5.getActionIndex()
            int r0 = r5.getPointerId(r0)
            android.util.SparseBooleanArray r2 = r4.activeHoverIds
            r3 = 0
            boolean r2 = r2.get(r0, r3)
            if (r2 != 0) goto L26
            android.util.SparseLongArray r2 = r4.motionEventToComposePointerIdMap
            r2.delete(r0)
            android.util.SparseBooleanArray r2 = r4.activeHoverIds
            r2.delete(r0)
        L26:
            android.util.SparseLongArray r0 = r4.motionEventToComposePointerIdMap
            int r0 = r0.size()
            int r2 = r5.getPointerCount()
            if (r0 <= r2) goto L55
            android.util.SparseLongArray r0 = r4.motionEventToComposePointerIdMap
            int r0 = r0.size()
            int r0 = r0 - r1
        L39:
            r1 = -1
            if (r1 >= r0) goto L55
            android.util.SparseLongArray r1 = r4.motionEventToComposePointerIdMap
            int r1 = r1.keyAt(r0)
            boolean r2 = r4.hasPointerId(r5, r1)
            if (r2 != 0) goto L52
            android.util.SparseLongArray r2 = r4.motionEventToComposePointerIdMap
            r2.removeAt(r0)
            android.util.SparseBooleanArray r2 = r4.activeHoverIds
            r2.delete(r1)
        L52:
            int r0 = r0 + (-1)
            goto L39
        L55:
            return
    }

    public final androidx.compose.ui.input.pointer.PointerInputEvent convertToPointerInputEvent$ui_release(android.view.MotionEvent r10, androidx.compose.ui.input.pointer.PositionCalculator r11) {
            r9 = this;
            int r0 = r10.getActionMasked()
            r1 = 3
            if (r0 == r1) goto L7a
            r1 = 4
            if (r0 == r1) goto L7a
            r9.clearOnDeviceChange(r10)
            r9.addFreshIds(r10)
            r1 = 9
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L20
            r1 = 7
            if (r0 == r1) goto L20
            r1 = 10
            if (r0 != r1) goto L1e
            goto L20
        L1e:
            r1 = r2
            goto L21
        L20:
            r1 = r3
        L21:
            r4 = 8
            if (r0 != r4) goto L27
            r4 = r3
            goto L28
        L27:
            r4 = r2
        L28:
            if (r1 == 0) goto L37
            int r5 = r10.getActionIndex()
            int r5 = r10.getPointerId(r5)
            android.util.SparseBooleanArray r6 = r9.activeHoverIds
            r6.put(r5, r3)
        L37:
            if (r0 == r3) goto L43
            r5 = 6
            if (r0 == r5) goto L3e
            r0 = -1
            goto L44
        L3e:
            int r0 = r10.getActionIndex()
            goto L44
        L43:
            r0 = r2
        L44:
            java.util.List<androidx.compose.ui.input.pointer.PointerInputEventData> r5 = r9.pointers
            r5.clear()
            int r5 = r10.getPointerCount()
            r6 = r2
        L4e:
            if (r6 >= r5) goto L6b
            java.util.List<androidx.compose.ui.input.pointer.PointerInputEventData> r7 = r9.pointers
            if (r1 != 0) goto L60
            if (r6 == r0) goto L60
            if (r4 == 0) goto L5e
            int r8 = r10.getButtonState()
            if (r8 == 0) goto L60
        L5e:
            r8 = r3
            goto L61
        L60:
            r8 = r2
        L61:
            androidx.compose.ui.input.pointer.PointerInputEventData r8 = r9.createPointerInputEventData(r11, r10, r6, r8)
            r7.add(r8)
            int r6 = r6 + 1
            goto L4e
        L6b:
            r9.removeStaleIds(r10)
            androidx.compose.ui.input.pointer.PointerInputEvent r11 = new androidx.compose.ui.input.pointer.PointerInputEvent
            long r0 = r10.getEventTime()
            java.util.List<androidx.compose.ui.input.pointer.PointerInputEventData> r2 = r9.pointers
            r11.<init>(r0, r2, r10)
            return r11
        L7a:
            android.util.SparseLongArray r10 = r9.motionEventToComposePointerIdMap
            r10.clear()
            android.util.SparseBooleanArray r10 = r9.activeHoverIds
            r10.clear()
            r10 = 0
            return r10
    }

    public final void endStream(int r2) {
            r1 = this;
            android.util.SparseBooleanArray r0 = r1.activeHoverIds
            r0.delete(r2)
            android.util.SparseLongArray r0 = r1.motionEventToComposePointerIdMap
            r0.delete(r2)
            return
    }

    public final android.util.SparseLongArray getMotionEventToComposePointerIdMap$ui_release() {
            r1 = this;
            android.util.SparseLongArray r0 = r1.motionEventToComposePointerIdMap
            return r0
    }
}

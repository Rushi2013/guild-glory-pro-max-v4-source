package androidx.compose.ui.input.pointer;
/* compiled from: InternalPointerInput.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0007¢\u0006\u0002\u0010\u0015J\u0016\u0010(\u001a\u00020\u0003HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b)\u0010\u001cJ\u0016\u0010*\u001a\u00020\u0007HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b+\u0010\u001cJ\u0016\u0010,\u001a\u00020\u0007HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b-\u0010\u001cJ\t\u0010.\u001a\u00020\u0005HÆ\u0003J\u0016\u0010/\u001a\u00020\u0007HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b0\u0010\u001cJ\u0016\u00101\u001a\u00020\u0007HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b2\u0010\u001cJ\t\u00103\u001a\u00020\nHÆ\u0003J\t\u00104\u001a\u00020\fHÆ\u0003J\u0016\u00105\u001a\u00020\u000eHÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b6\u0010%J\t\u00107\u001a\u00020\nHÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003J\u0087\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\n2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u0007HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b:\u0010;J\u0013\u0010<\u001a\u00020\n2\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020?HÖ\u0001J\t\u0010@\u001a\u00020AHÖ\u0001R\u0011\u0010\u000f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0014\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001e\u0010\u001cR\u0019\u0010\b\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001f\u0010\u001cR\u0019\u0010\u0006\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b \u0010\u001cR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0019\u0010\u0013\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b#\u0010\u001cR\u0019\u0010\r\u001a\u00020\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006B"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputEventData;", "", "id", "Landroidx/compose/ui/input/pointer/PointerId;", "uptime", "", "positionOnScreen", "Landroidx/compose/ui/geometry/Offset;", "position", "down", "", "pressure", "", "type", "Landroidx/compose/ui/input/pointer/PointerType;", "activeHover", "historical", "", "Landroidx/compose/ui/input/pointer/HistoricalChange;", "scrollDelta", "originalEventPosition", "(JJJJZFIZLjava/util/List;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getActiveHover", "()Z", "getDown", "getHistorical", "()Ljava/util/List;", "getId-J3iCeTQ", "()J", "J", "getOriginalEventPosition-F1C5BW0", "getPosition-F1C5BW0", "getPositionOnScreen-F1C5BW0", "getPressure", "()F", "getScrollDelta-F1C5BW0", "getType-T8wyACA", "()I", "I", "getUptime", "component1", "component1-J3iCeTQ", "component10", "component10-F1C5BW0", "component11", "component11-F1C5BW0", "component2", "component3", "component3-F1C5BW0", "component4", "component4-F1C5BW0", "component5", "component6", "component7", "component7-T8wyACA", "component8", "component9", "copy", "copy-rc8HELY", "(JJJJZFIZLjava/util/List;JJ)Landroidx/compose/ui/input/pointer/PointerInputEventData;", "equals", "other", "hashCode", "", "toString", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PointerInputEventData {
    public static final int $stable = 8;
    private final boolean activeHover;
    private final boolean down;
    private final java.util.List<androidx.compose.ui.input.pointer.HistoricalChange> historical;
    private final long id;
    private final long originalEventPosition;
    private final long position;
    private final long positionOnScreen;
    private final float pressure;
    private final long scrollDelta;
    private final int type;
    private final long uptime;

    static {
            return
    }

    private PointerInputEventData(long r4, long r6, long r8, long r10, boolean r12, float r13, int r14, boolean r15, java.util.List<androidx.compose.ui.input.pointer.HistoricalChange> r16, long r17, long r19) {
            r3 = this;
            r0 = r3
            r3.<init>()
            r1 = r4
            r0.id = r1
            r1 = r6
            r0.uptime = r1
            r1 = r8
            r0.positionOnScreen = r1
            r1 = r10
            r0.position = r1
            r1 = r12
            r0.down = r1
            r1 = r13
            r0.pressure = r1
            r1 = r14
            r0.type = r1
            r1 = r15
            r0.activeHover = r1
            r1 = r16
            r0.historical = r1
            r1 = r17
            r0.scrollDelta = r1
            r1 = r19
            r0.originalEventPosition = r1
            return
    }

    public /* synthetic */ PointerInputEventData(long r22, long r24, long r26, long r28, boolean r30, float r31, int r32, boolean r33, java.util.List r34, long r35, long r37, int r39, kotlin.jvm.internal.DefaultConstructorMarker r40) {
            r21 = this;
            r0 = r39
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L9
            r1 = 0
            r14 = r1
            goto Lb
        L9:
            r14 = r33
        Lb:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L18
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
            r15 = r1
            goto L1a
        L18:
            r15 = r34
        L1a:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L27
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3615getZeroF1C5BW0()
            r16 = r1
            goto L29
        L27:
            r16 = r35
        L29:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L36
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
            r18 = r0
            goto L38
        L36:
            r18 = r37
        L38:
            r20 = 0
            r2 = r21
            r3 = r22
            r5 = r24
            r7 = r26
            r9 = r28
            r11 = r30
            r12 = r31
            r13 = r32
            r2.<init>(r3, r5, r7, r9, r11, r12, r13, r14, r15, r16, r18, r20)
            return
    }

    public /* synthetic */ PointerInputEventData(long r1, long r3, long r5, long r7, boolean r9, float r10, int r11, boolean r12, java.util.List r13, long r14, long r16, kotlin.jvm.internal.DefaultConstructorMarker r18) {
            r0 = this;
            r0.<init>(r1, r3, r5, r7, r9, r10, r11, r12, r13, r14, r16)
            return
    }

    /* renamed from: copy-rc8HELY$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.input.pointer.PointerInputEventData m5053copyrc8HELY$default(androidx.compose.ui.input.pointer.PointerInputEventData r16, long r17, long r19, long r21, long r23, boolean r25, float r26, int r27, boolean r28, java.util.List r29, long r30, long r32, int r34, java.lang.Object r35) {
            r0 = r16
            r1 = r34
            r2 = r1 & 1
            if (r2 == 0) goto Lb
            long r2 = r0.id
            goto Ld
        Lb:
            r2 = r17
        Ld:
            r4 = r1 & 2
            if (r4 == 0) goto L14
            long r4 = r0.uptime
            goto L16
        L14:
            r4 = r19
        L16:
            r6 = r1 & 4
            if (r6 == 0) goto L1d
            long r6 = r0.positionOnScreen
            goto L1f
        L1d:
            r6 = r21
        L1f:
            r8 = r1 & 8
            if (r8 == 0) goto L26
            long r8 = r0.position
            goto L28
        L26:
            r8 = r23
        L28:
            r10 = r1 & 16
            if (r10 == 0) goto L2f
            boolean r10 = r0.down
            goto L31
        L2f:
            r10 = r25
        L31:
            r11 = r1 & 32
            if (r11 == 0) goto L38
            float r11 = r0.pressure
            goto L3a
        L38:
            r11 = r26
        L3a:
            r12 = r1 & 64
            if (r12 == 0) goto L41
            int r12 = r0.type
            goto L43
        L41:
            r12 = r27
        L43:
            r13 = r1 & 128(0x80, float:1.8E-43)
            if (r13 == 0) goto L4a
            boolean r13 = r0.activeHover
            goto L4c
        L4a:
            r13 = r28
        L4c:
            r14 = r1 & 256(0x100, float:3.59E-43)
            if (r14 == 0) goto L53
            java.util.List<androidx.compose.ui.input.pointer.HistoricalChange> r14 = r0.historical
            goto L55
        L53:
            r14 = r29
        L55:
            r15 = r1 & 512(0x200, float:7.17E-43)
            r29 = r14
            if (r15 == 0) goto L5e
            long r14 = r0.scrollDelta
            goto L60
        L5e:
            r14 = r30
        L60:
            r1 = r1 & 1024(0x400, float:1.435E-42)
            r30 = r14
            if (r1 == 0) goto L69
            long r14 = r0.originalEventPosition
            goto L6b
        L69:
            r14 = r32
        L6b:
            r17 = r2
            r19 = r4
            r21 = r6
            r23 = r8
            r25 = r10
            r26 = r11
            r27 = r12
            r28 = r13
            r32 = r14
            androidx.compose.ui.input.pointer.PointerInputEventData r0 = r16.m5060copyrc8HELY(r17, r19, r21, r23, r25, r26, r27, r28, r29, r30, r32)
            return r0
    }

    /* renamed from: component1-J3iCeTQ  reason: not valid java name */
    public final long m5054component1J3iCeTQ() {
            r2 = this;
            long r0 = r2.id
            return r0
    }

    /* renamed from: component10-F1C5BW0  reason: not valid java name */
    public final long m5055component10F1C5BW0() {
            r2 = this;
            long r0 = r2.scrollDelta
            return r0
    }

    /* renamed from: component11-F1C5BW0  reason: not valid java name */
    public final long m5056component11F1C5BW0() {
            r2 = this;
            long r0 = r2.originalEventPosition
            return r0
    }

    public final long component2() {
            r2 = this;
            long r0 = r2.uptime
            return r0
    }

    /* renamed from: component3-F1C5BW0  reason: not valid java name */
    public final long m5057component3F1C5BW0() {
            r2 = this;
            long r0 = r2.positionOnScreen
            return r0
    }

    /* renamed from: component4-F1C5BW0  reason: not valid java name */
    public final long m5058component4F1C5BW0() {
            r2 = this;
            long r0 = r2.position
            return r0
    }

    public final boolean component5() {
            r1 = this;
            boolean r0 = r1.down
            return r0
    }

    public final float component6() {
            r1 = this;
            float r0 = r1.pressure
            return r0
    }

    /* renamed from: component7-T8wyACA  reason: not valid java name */
    public final int m5059component7T8wyACA() {
            r1 = this;
            int r0 = r1.type
            return r0
    }

    public final boolean component8() {
            r1 = this;
            boolean r0 = r1.activeHover
            return r0
    }

    public final java.util.List<androidx.compose.ui.input.pointer.HistoricalChange> component9() {
            r1 = this;
            java.util.List<androidx.compose.ui.input.pointer.HistoricalChange> r0 = r1.historical
            return r0
    }

    /* renamed from: copy-rc8HELY  reason: not valid java name */
    public final androidx.compose.ui.input.pointer.PointerInputEventData m5060copyrc8HELY(long r21, long r23, long r25, long r27, boolean r29, float r30, int r31, boolean r32, java.util.List<androidx.compose.ui.input.pointer.HistoricalChange> r33, long r34, long r36) {
            r20 = this;
            r1 = r21
            r3 = r23
            r5 = r25
            r7 = r27
            r9 = r29
            r10 = r30
            r11 = r31
            r12 = r32
            r13 = r33
            r14 = r34
            r16 = r36
            androidx.compose.ui.input.pointer.PointerInputEventData r19 = new androidx.compose.ui.input.pointer.PointerInputEventData
            r0 = r19
            r18 = 0
            r0.<init>(r1, r3, r5, r7, r9, r10, r11, r12, r13, r14, r16, r18)
            return r19
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.ui.input.pointer.PointerInputEventData
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.input.pointer.PointerInputEventData r8 = (androidx.compose.ui.input.pointer.PointerInputEventData) r8
            long r3 = r7.id
            long r5 = r8.id
            boolean r1 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r3, r5)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.uptime
            long r5 = r8.uptime
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L20
            return r2
        L20:
            long r3 = r7.positionOnScreen
            long r5 = r8.positionOnScreen
            boolean r1 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r3, r5)
            if (r1 != 0) goto L2b
            return r2
        L2b:
            long r3 = r7.position
            long r5 = r8.position
            boolean r1 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r3, r5)
            if (r1 != 0) goto L36
            return r2
        L36:
            boolean r1 = r7.down
            boolean r3 = r8.down
            if (r1 == r3) goto L3d
            return r2
        L3d:
            float r1 = r7.pressure
            float r3 = r8.pressure
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L48
            return r2
        L48:
            int r1 = r7.type
            int r3 = r8.type
            boolean r1 = androidx.compose.ui.input.pointer.PointerType.m5118equalsimpl0(r1, r3)
            if (r1 != 0) goto L53
            return r2
        L53:
            boolean r1 = r7.activeHover
            boolean r3 = r8.activeHover
            if (r1 == r3) goto L5a
            return r2
        L5a:
            java.util.List<androidx.compose.ui.input.pointer.HistoricalChange> r1 = r7.historical
            java.util.List<androidx.compose.ui.input.pointer.HistoricalChange> r3 = r8.historical
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L65
            return r2
        L65:
            long r3 = r7.scrollDelta
            long r5 = r8.scrollDelta
            boolean r1 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r3, r5)
            if (r1 != 0) goto L70
            return r2
        L70:
            long r3 = r7.originalEventPosition
            long r5 = r8.originalEventPosition
            boolean r8 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r3, r5)
            if (r8 != 0) goto L7b
            return r2
        L7b:
            return r0
    }

    public final boolean getActiveHover() {
            r1 = this;
            boolean r0 = r1.activeHover
            return r0
    }

    public final boolean getDown() {
            r1 = this;
            boolean r0 = r1.down
            return r0
    }

    public final java.util.List<androidx.compose.ui.input.pointer.HistoricalChange> getHistorical() {
            r1 = this;
            java.util.List<androidx.compose.ui.input.pointer.HistoricalChange> r0 = r1.historical
            return r0
    }

    /* renamed from: getId-J3iCeTQ  reason: not valid java name */
    public final long m5061getIdJ3iCeTQ() {
            r2 = this;
            long r0 = r2.id
            return r0
    }

    /* renamed from: getOriginalEventPosition-F1C5BW0  reason: not valid java name */
    public final long m5062getOriginalEventPositionF1C5BW0() {
            r2 = this;
            long r0 = r2.originalEventPosition
            return r0
    }

    /* renamed from: getPosition-F1C5BW0  reason: not valid java name */
    public final long m5063getPositionF1C5BW0() {
            r2 = this;
            long r0 = r2.position
            return r0
    }

    /* renamed from: getPositionOnScreen-F1C5BW0  reason: not valid java name */
    public final long m5064getPositionOnScreenF1C5BW0() {
            r2 = this;
            long r0 = r2.positionOnScreen
            return r0
    }

    public final float getPressure() {
            r1 = this;
            float r0 = r1.pressure
            return r0
    }

    /* renamed from: getScrollDelta-F1C5BW0  reason: not valid java name */
    public final long m5065getScrollDeltaF1C5BW0() {
            r2 = this;
            long r0 = r2.scrollDelta
            return r0
    }

    /* renamed from: getType-T8wyACA  reason: not valid java name */
    public final int m5066getTypeT8wyACA() {
            r1 = this;
            int r0 = r1.type
            return r0
    }

    public final long getUptime() {
            r2 = this;
            long r0 = r2.uptime
            return r0
    }

    public int hashCode() {
            r3 = this;
            long r0 = r3.id
            int r0 = androidx.compose.ui.input.pointer.PointerId.m5029hashCodeimpl(r0)
            int r0 = r0 * 31
            long r1 = r3.uptime
            int r1 = java.lang.Long.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.positionOnScreen
            int r1 = androidx.compose.ui.geometry.Offset.m3601hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.position
            int r1 = androidx.compose.ui.geometry.Offset.m3601hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.down
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r3.pressure
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r3.type
            int r1 = androidx.compose.ui.input.pointer.PointerType.m5119hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.activeHover
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.util.List<androidx.compose.ui.input.pointer.HistoricalChange> r1 = r3.historical
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.scrollDelta
            int r1 = androidx.compose.ui.geometry.Offset.m3601hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.originalEventPosition
            int r1 = androidx.compose.ui.geometry.Offset.m3601hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PointerInputEventData(id="
            r0.<init>(r1)
            long r1 = r4.id
            java.lang.String r1 = androidx.compose.ui.input.pointer.PointerId.m5030toStringimpl(r1)
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.String r2 = ", uptime="
            java.lang.StringBuilder r1 = r1.append(r2)
            long r2 = r4.uptime
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", positionOnScreen="
            java.lang.StringBuilder r1 = r1.append(r2)
            long r2 = r4.positionOnScreen
            java.lang.String r2 = androidx.compose.ui.geometry.Offset.m3607toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", position="
            java.lang.StringBuilder r1 = r1.append(r2)
            long r2 = r4.position
            java.lang.String r2 = androidx.compose.ui.geometry.Offset.m3607toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", down="
            java.lang.StringBuilder r1 = r1.append(r2)
            boolean r2 = r4.down
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", pressure="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r4.pressure
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", type="
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r4.type
            java.lang.String r2 = androidx.compose.ui.input.pointer.PointerType.m5120toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", activeHover="
            java.lang.StringBuilder r1 = r1.append(r2)
            boolean r2 = r4.activeHover
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", historical="
            java.lang.StringBuilder r1 = r1.append(r2)
            java.util.List<androidx.compose.ui.input.pointer.HistoricalChange> r2 = r4.historical
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", scrollDelta="
            java.lang.StringBuilder r1 = r1.append(r2)
            long r2 = r4.scrollDelta
            java.lang.String r2 = androidx.compose.ui.geometry.Offset.m3607toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", originalEventPosition="
            java.lang.StringBuilder r1 = r1.append(r2)
            long r2 = r4.originalEventPosition
            java.lang.String r2 = androidx.compose.ui.geometry.Offset.m3607toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            r2 = 41
            r1.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
    }
}

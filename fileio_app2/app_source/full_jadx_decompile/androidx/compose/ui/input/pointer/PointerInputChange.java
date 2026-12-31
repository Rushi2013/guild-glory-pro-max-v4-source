package androidx.compose.ui.input.pointer;
/* compiled from: PointerEvent.kt */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B[\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0007¢\u0006\u0002\u0010\u0011BQ\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0014Bu\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u0012\u0006\u0010\u001a\u001a\u00020\u0007¢\u0006\u0002\u0010\u001bBa\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0007¢\u0006\u0002\u0010\u001cJ\u0006\u0010<\u001a\u00020=Jt\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010?\u001a\u00020\u00052\b\b\u0002\u0010@\u001a\u00020\u00072\b\b\u0002\u0010A\u001a\u00020\t2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010B\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0004\bC\u0010DJ\u0086\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010?\u001a\u00020\u00052\b\b\u0002\u0010@\u001a\u00020\u00072\b\b\u0002\u0010A\u001a\u00020\t2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010B\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\b\b\u0002\u0010\u0010\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\bE\u0010FJl\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010?\u001a\u00020\u00052\b\b\u0002\u0010@\u001a\u00020\u00072\b\b\u0002\u0010A\u001a\u00020\t2\b\b\u0002\u0010B\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\bG\u0010HJt\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010?\u001a\u00020\u00052\b\b\u0002\u0010@\u001a\u00020\u00072\b\b\u0002\u0010A\u001a\u00020\t2\b\b\u0002\u0010B\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\bI\u0010JJj\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010?\u001a\u00020\u00052\b\b\u0002\u0010@\u001a\u00020\u00072\b\b\u0002\u0010A\u001a\u00020\t2\b\b\u0002\u0010B\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0004\bK\u0010LJz\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010?\u001a\u00020\u00052\b\b\u0002\u0010@\u001a\u00020\u00072\b\b\u0002\u0010A\u001a\u00020\t2\b\b\u0002\u0010B\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\b\b\u0002\u0010\u0010\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\bM\u0010NJ\b\u0010O\u001a\u00020PH\u0016R\u001c\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u0082\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u001e\u0010\u001fR&\u0010\u0012\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u00138\u0006@BX\u0087\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010#R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188GX\u0087\u0004¢\u0006\f\u0012\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010&R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0017\u0010*\u001a\u00020\t8F¢\u0006\f\u0012\u0004\b+\u0010\u001f\u001a\u0004\b*\u0010,R\"\u0010\u001a\u001a\u00020\u0007X\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010)\u001a\u0004\b-\u0010(\"\u0004\b.\u0010/R\u0019\u0010\u0006\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010)\u001a\u0004\b0\u0010(R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b1\u0010,R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0019\u0010\u000b\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010)\u001a\u0004\b4\u0010(R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b5\u0010,R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b6\u0010(R\u0019\u0010\u0010\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010)\u001a\u0004\b7\u0010(R\u0019\u0010\u000e\u001a\u00020\u000fø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010:\u001a\u0004\b8\u00109R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010(\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Q"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputChange;", "", "id", "Landroidx/compose/ui/input/pointer/PointerId;", "uptimeMillis", "", "position", "Landroidx/compose/ui/geometry/Offset;", "pressed", "", "previousUptimeMillis", "previousPosition", "previousPressed", "isInitiallyConsumed", "type", "Landroidx/compose/ui/input/pointer/PointerType;", "scrollDelta", "(JJJZJJZZIJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "consumed", "Landroidx/compose/ui/input/pointer/ConsumedData;", "(JJJZJJZLandroidx/compose/ui/input/pointer/ConsumedData;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "pressure", "", "historical", "", "Landroidx/compose/ui/input/pointer/HistoricalChange;", "originalEventPosition", "(JJJZFJJZZILjava/util/List;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "(JJJZFJJZZIJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "_historical", "get_historical$annotations", "()V", "<set-?>", "getConsumed$annotations", "getConsumed", "()Landroidx/compose/ui/input/pointer/ConsumedData;", "getHistorical$annotations", "getHistorical", "()Ljava/util/List;", "getId-J3iCeTQ", "()J", "J", "isConsumed", "isConsumed$annotations", "()Z", "getOriginalEventPosition-F1C5BW0$ui_release", "setOriginalEventPosition-k-4lQ0M$ui_release", "(J)V", "getPosition-F1C5BW0", "getPressed", "getPressure", "()F", "getPreviousPosition-F1C5BW0", "getPreviousPressed", "getPreviousUptimeMillis", "getScrollDelta-F1C5BW0", "getType-T8wyACA", "()I", "I", "getUptimeMillis", "consume", "", "copy", "currentTime", "currentPosition", "currentPressed", "previousTime", "copy-Tn9QgHE", "(JJJZFJJZIJ)Landroidx/compose/ui/input/pointer/PointerInputChange;", "copy-wbzehF4", "(JJJZFJJZILjava/util/List;J)Landroidx/compose/ui/input/pointer/PointerInputChange;", "copy-Ezr-O64", "(JJJZJJZLandroidx/compose/ui/input/pointer/ConsumedData;I)Landroidx/compose/ui/input/pointer/PointerInputChange;", "copy-0GkPj7c", "(JJJZJJZLandroidx/compose/ui/input/pointer/ConsumedData;IJ)Landroidx/compose/ui/input/pointer/PointerInputChange;", "copy-JKmWfYY", "(JJJZJJZIJ)Landroidx/compose/ui/input/pointer/PointerInputChange;", "copy-OHpmEuE", "(JJJZJJZILjava/util/List;J)Landroidx/compose/ui/input/pointer/PointerInputChange;", "toString", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PointerInputChange {
    public static final int $stable = 0;
    private java.util.List<androidx.compose.ui.input.pointer.HistoricalChange> _historical;
    private androidx.compose.ui.input.pointer.ConsumedData consumed;
    private final long id;
    private long originalEventPosition;
    private final long position;
    private final boolean pressed;
    private final float pressure;
    private final long previousPosition;
    private final boolean previousPressed;
    private final long previousUptimeMillis;
    private final long scrollDelta;
    private final int type;
    private final long uptimeMillis;

    static {
            return
    }

    private PointerInputChange(long r4, long r6, long r8, boolean r10, float r11, long r12, long r14, boolean r16, boolean r17, int r18, long r19) {
            r3 = this;
            r0 = r3
            r3.<init>()
            r1 = r4
            r0.id = r1
            r1 = r6
            r0.uptimeMillis = r1
            r1 = r8
            r0.position = r1
            r1 = r10
            r0.pressed = r1
            r1 = r11
            r0.pressure = r1
            r1 = r12
            r0.previousUptimeMillis = r1
            r1 = r14
            r0.previousPosition = r1
            r1 = r16
            r0.previousPressed = r1
            r1 = r18
            r0.type = r1
            r1 = r19
            r0.scrollDelta = r1
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3615getZeroF1C5BW0()
            r0.originalEventPosition = r1
            androidx.compose.ui.input.pointer.ConsumedData r1 = new androidx.compose.ui.input.pointer.ConsumedData
            r2 = r17
            r1.<init>(r2, r2)
            r0.consumed = r1
            return
    }

    public /* synthetic */ PointerInputChange(long r22, long r24, long r26, boolean r28, float r29, long r30, long r32, boolean r34, boolean r35, int r36, long r37, int r39, kotlin.jvm.internal.DefaultConstructorMarker r40) {
            r21 = this;
            r0 = r39
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto Lf
            androidx.compose.ui.input.pointer.PointerType$Companion r1 = androidx.compose.ui.input.pointer.PointerType.Companion
            int r1 = r1.m5125getTouchT8wyACA()
            r17 = r1
            goto L11
        Lf:
            r17 = r36
        L11:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L1e
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
            r18 = r0
            goto L20
        L1e:
            r18 = r37
        L20:
            r20 = 0
            r2 = r21
            r3 = r22
            r5 = r24
            r7 = r26
            r9 = r28
            r10 = r29
            r11 = r30
            r13 = r32
            r15 = r34
            r16 = r35
            r2.<init>(r3, r5, r7, r9, r10, r11, r13, r15, r16, r17, r18, r20)
            return
    }

    public /* synthetic */ PointerInputChange(long r1, long r3, long r5, boolean r7, float r8, long r9, long r11, boolean r13, boolean r14, int r15, long r16, kotlin.jvm.internal.DefaultConstructorMarker r18) {
            r0 = this;
            r0.<init>(r1, r3, r5, r7, r8, r9, r11, r13, r14, r15, r16)
            return
    }

    private PointerInputChange(long r20, long r22, long r24, boolean r26, float r27, long r28, long r30, boolean r32, boolean r33, int r34, java.util.List<androidx.compose.ui.input.pointer.HistoricalChange> r35, long r36, long r38) {
            r19 = this;
            r15 = r19
            r0 = r19
            r1 = r20
            r3 = r22
            r5 = r24
            r7 = r26
            r8 = r27
            r9 = r28
            r11 = r30
            r13 = r32
            r14 = r33
            r15 = r34
            r16 = r36
            r18 = 0
            r0.<init>(r1, r3, r5, r7, r8, r9, r11, r13, r14, r15, r16, r18)
            r1 = r35
            r0._historical = r1
            r1 = r38
            r0.originalEventPosition = r1
            return
    }

    public /* synthetic */ PointerInputChange(long r1, long r3, long r5, boolean r7, float r8, long r9, long r11, boolean r13, boolean r14, int r15, java.util.List r16, long r17, long r19, kotlin.jvm.internal.DefaultConstructorMarker r21) {
            r0 = this;
            r0.<init>(r1, r3, r5, r7, r8, r9, r11, r13, r14, r15, r16, r17, r19)
            return
    }

    private PointerInputChange(long r21, long r23, long r25, boolean r27, long r28, long r30, boolean r32, androidx.compose.ui.input.pointer.ConsumedData r33, int r34) {
            r20 = this;
            boolean r0 = r33.getDownChange()
            if (r0 != 0) goto Lf
            boolean r0 = r33.getPositionChange()
            if (r0 == 0) goto Ld
            goto Lf
        Ld:
            r0 = 0
            goto L10
        Lf:
            r0 = 1
        L10:
            r15 = r0
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r17 = r0.m3615getZeroF1C5BW0()
            r19 = 0
            r9 = 1065353216(0x3f800000, float:1.0)
            r1 = r20
            r2 = r21
            r4 = r23
            r6 = r25
            r8 = r27
            r10 = r28
            r12 = r30
            r14 = r32
            r16 = r34
            r1.<init>(r2, r4, r6, r8, r9, r10, r12, r14, r15, r16, r17, r19)
            return
    }

    public /* synthetic */ PointerInputChange(long r18, long r20, long r22, boolean r24, long r25, long r27, boolean r29, androidx.compose.ui.input.pointer.ConsumedData r30, int r31, int r32, kotlin.jvm.internal.DefaultConstructorMarker r33) {
            r17 = this;
            r0 = r32
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto Le
            androidx.compose.ui.input.pointer.PointerType$Companion r0 = androidx.compose.ui.input.pointer.PointerType.Companion
            int r0 = r0.m5125getTouchT8wyACA()
            r15 = r0
            goto L10
        Le:
            r15 = r31
        L10:
            r16 = 0
            r1 = r17
            r2 = r18
            r4 = r20
            r6 = r22
            r8 = r24
            r9 = r25
            r11 = r27
            r13 = r29
            r14 = r30
            r1.<init>(r2, r4, r6, r8, r9, r11, r13, r14, r15, r16)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use another constructor with `scrollDelta` and without `ConsumedData` instead", replaceWith = @kotlin.ReplaceWith(expression = "this(id, uptimeMillis, position, pressed, previousUptimeMillis, previousPosition, previousPressed, consumed.downChange || consumed.positionChange, type, Offset.Zero)", imports = {}))
    public /* synthetic */ PointerInputChange(long r1, long r3, long r5, boolean r7, long r8, long r10, boolean r12, androidx.compose.ui.input.pointer.ConsumedData r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
            r0 = this;
            r0.<init>(r1, r3, r5, r7, r8, r10, r12, r13, r14)
            return
    }

    private PointerInputChange(long r20, long r22, long r24, boolean r26, long r27, long r29, boolean r31, boolean r32, int r33, long r34) {
            r19 = this;
            r0 = r19
            r1 = r20
            r3 = r22
            r5 = r24
            r7 = r26
            r9 = r27
            r11 = r29
            r13 = r31
            r14 = r32
            r15 = r33
            r16 = r34
            r8 = 1065353216(0x3f800000, float:1.0)
            r18 = 0
            r0.<init>(r1, r3, r5, r7, r8, r9, r11, r13, r14, r15, r16, r18)
            return
    }

    public /* synthetic */ PointerInputChange(long r21, long r23, long r25, boolean r27, long r28, long r30, boolean r32, boolean r33, int r34, long r35, int r37, kotlin.jvm.internal.DefaultConstructorMarker r38) {
            r20 = this;
            r0 = r37
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto Lf
            androidx.compose.ui.input.pointer.PointerType$Companion r1 = androidx.compose.ui.input.pointer.PointerType.Companion
            int r1 = r1.m5125getTouchT8wyACA()
            r16 = r1
            goto L11
        Lf:
            r16 = r34
        L11:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L1e
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
            r17 = r0
            goto L20
        L1e:
            r17 = r35
        L20:
            r19 = 0
            r2 = r20
            r3 = r21
            r5 = r23
            r7 = r25
            r9 = r27
            r10 = r28
            r12 = r30
            r14 = r32
            r15 = r33
            r2.<init>(r3, r5, r7, r9, r10, r12, r14, r15, r16, r17, r19)
            return
    }

    public /* synthetic */ PointerInputChange(long r1, long r3, long r5, boolean r7, long r8, long r10, boolean r12, boolean r13, int r14, long r15, kotlin.jvm.internal.DefaultConstructorMarker r17) {
            r0 = this;
            r0.<init>(r1, r3, r5, r7, r8, r10, r12, r13, r14, r15)
            return
    }

    /* renamed from: copy-0GkPj7c$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.input.pointer.PointerInputChange m5032copy0GkPj7c$default(androidx.compose.ui.input.pointer.PointerInputChange r17, long r18, long r20, long r22, boolean r24, long r25, long r27, boolean r29, androidx.compose.ui.input.pointer.ConsumedData r30, int r31, long r32, int r34, java.lang.Object r35) {
            r0 = r17
            r1 = r34
            r2 = r1 & 1
            if (r2 == 0) goto Lb
            long r2 = r0.id
            goto Ld
        Lb:
            r2 = r18
        Ld:
            r4 = r1 & 2
            if (r4 == 0) goto L14
            long r4 = r0.uptimeMillis
            goto L16
        L14:
            r4 = r20
        L16:
            r6 = r1 & 4
            if (r6 == 0) goto L1d
            long r6 = r0.position
            goto L1f
        L1d:
            r6 = r22
        L1f:
            r8 = r1 & 8
            if (r8 == 0) goto L26
            boolean r8 = r0.pressed
            goto L28
        L26:
            r8 = r24
        L28:
            r9 = r1 & 16
            if (r9 == 0) goto L2f
            long r9 = r0.previousUptimeMillis
            goto L31
        L2f:
            r9 = r25
        L31:
            r11 = r1 & 32
            if (r11 == 0) goto L38
            long r11 = r0.previousPosition
            goto L3a
        L38:
            r11 = r27
        L3a:
            r13 = r1 & 64
            if (r13 == 0) goto L41
            boolean r13 = r0.previousPressed
            goto L43
        L41:
            r13 = r29
        L43:
            r14 = r1 & 256(0x100, float:3.59E-43)
            if (r14 == 0) goto L4a
            int r14 = r0.type
            goto L4c
        L4a:
            r14 = r31
        L4c:
            r1 = r1 & 512(0x200, float:7.17E-43)
            r18 = r14
            if (r1 == 0) goto L56
            long r14 = r0.scrollDelta
            r15 = r14
            goto L58
        L56:
            r15 = r32
        L58:
            r0 = r17
            r1 = r2
            r3 = r4
            r5 = r6
            r7 = r8
            r8 = r9
            r10 = r11
            r12 = r13
            r13 = r30
            r14 = r18
            androidx.compose.ui.input.pointer.PointerInputChange r0 = r0.m5038copy0GkPj7c(r1, r3, r5, r7, r8, r10, r12, r13, r14, r15)
            return r0
    }

    /* renamed from: copy-Ezr-O64$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.input.pointer.PointerInputChange m5033copyEzrO64$default(androidx.compose.ui.input.pointer.PointerInputChange r15, long r16, long r18, long r20, boolean r22, long r23, long r25, boolean r27, androidx.compose.ui.input.pointer.ConsumedData r28, int r29, int r30, java.lang.Object r31) {
            r0 = r15
            r1 = r30
            r2 = r1 & 1
            if (r2 == 0) goto La
            long r2 = r0.id
            goto Lc
        La:
            r2 = r16
        Lc:
            r4 = r1 & 2
            if (r4 == 0) goto L13
            long r4 = r0.uptimeMillis
            goto L15
        L13:
            r4 = r18
        L15:
            r6 = r1 & 4
            if (r6 == 0) goto L1c
            long r6 = r0.position
            goto L1e
        L1c:
            r6 = r20
        L1e:
            r8 = r1 & 8
            if (r8 == 0) goto L25
            boolean r8 = r0.pressed
            goto L27
        L25:
            r8 = r22
        L27:
            r9 = r1 & 16
            if (r9 == 0) goto L2e
            long r9 = r0.previousUptimeMillis
            goto L30
        L2e:
            r9 = r23
        L30:
            r11 = r1 & 32
            if (r11 == 0) goto L37
            long r11 = r0.previousPosition
            goto L39
        L37:
            r11 = r25
        L39:
            r13 = r1 & 64
            if (r13 == 0) goto L40
            boolean r13 = r0.previousPressed
            goto L42
        L40:
            r13 = r27
        L42:
            r14 = r1 & 128(0x80, float:1.8E-43)
            if (r14 == 0) goto L49
            androidx.compose.ui.input.pointer.ConsumedData r14 = r0.consumed
            goto L4b
        L49:
            r14 = r28
        L4b:
            r1 = r1 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L52
            int r1 = r0.type
            goto L54
        L52:
            r1 = r29
        L54:
            r16 = r2
            r18 = r4
            r20 = r6
            r22 = r8
            r23 = r9
            r25 = r11
            r27 = r13
            r28 = r14
            r29 = r1
            androidx.compose.ui.input.pointer.PointerInputChange r0 = r15.m5039copyEzrO64(r16, r18, r20, r22, r23, r25, r27, r28, r29)
            return r0
    }

    /* renamed from: copy-JKmWfYY$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.input.pointer.PointerInputChange m5034copyJKmWfYY$default(androidx.compose.ui.input.pointer.PointerInputChange r16, long r17, long r19, long r21, boolean r23, long r24, long r26, boolean r28, int r29, long r30, int r32, java.lang.Object r33) {
            r0 = r16
            r1 = r32
            r2 = r1 & 1
            if (r2 == 0) goto Lb
            long r2 = r0.id
            goto Ld
        Lb:
            r2 = r17
        Ld:
            r4 = r1 & 2
            if (r4 == 0) goto L14
            long r4 = r0.uptimeMillis
            goto L16
        L14:
            r4 = r19
        L16:
            r6 = r1 & 4
            if (r6 == 0) goto L1d
            long r6 = r0.position
            goto L1f
        L1d:
            r6 = r21
        L1f:
            r8 = r1 & 8
            if (r8 == 0) goto L26
            boolean r8 = r0.pressed
            goto L28
        L26:
            r8 = r23
        L28:
            r9 = r1 & 16
            if (r9 == 0) goto L2f
            long r9 = r0.previousUptimeMillis
            goto L31
        L2f:
            r9 = r24
        L31:
            r11 = r1 & 32
            if (r11 == 0) goto L38
            long r11 = r0.previousPosition
            goto L3a
        L38:
            r11 = r26
        L3a:
            r13 = r1 & 64
            if (r13 == 0) goto L41
            boolean r13 = r0.previousPressed
            goto L43
        L41:
            r13 = r28
        L43:
            r14 = r1 & 128(0x80, float:1.8E-43)
            if (r14 == 0) goto L4a
            int r14 = r0.type
            goto L4c
        L4a:
            r14 = r29
        L4c:
            r1 = r1 & 256(0x100, float:3.59E-43)
            r29 = r14
            if (r1 == 0) goto L55
            long r14 = r0.scrollDelta
            goto L57
        L55:
            r14 = r30
        L57:
            r17 = r2
            r19 = r4
            r21 = r6
            r23 = r8
            r24 = r9
            r26 = r11
            r28 = r13
            r30 = r14
            androidx.compose.ui.input.pointer.PointerInputChange r0 = r16.m5040copyJKmWfYY(r17, r19, r21, r23, r24, r26, r28, r29, r30)
            return r0
    }

    /* renamed from: copy-OHpmEuE$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.input.pointer.PointerInputChange m5035copyOHpmEuE$default(androidx.compose.ui.input.pointer.PointerInputChange r17, long r18, long r20, long r22, boolean r24, long r25, long r27, boolean r29, int r30, java.util.List r31, long r32, int r34, java.lang.Object r35) {
            r0 = r17
            r1 = r34
            r2 = r1 & 1
            if (r2 == 0) goto Lb
            long r2 = r0.id
            goto Ld
        Lb:
            r2 = r18
        Ld:
            r4 = r1 & 2
            if (r4 == 0) goto L14
            long r4 = r0.uptimeMillis
            goto L16
        L14:
            r4 = r20
        L16:
            r6 = r1 & 4
            if (r6 == 0) goto L1d
            long r6 = r0.position
            goto L1f
        L1d:
            r6 = r22
        L1f:
            r8 = r1 & 8
            if (r8 == 0) goto L26
            boolean r8 = r0.pressed
            goto L28
        L26:
            r8 = r24
        L28:
            r9 = r1 & 16
            if (r9 == 0) goto L2f
            long r9 = r0.previousUptimeMillis
            goto L31
        L2f:
            r9 = r25
        L31:
            r11 = r1 & 32
            if (r11 == 0) goto L38
            long r11 = r0.previousPosition
            goto L3a
        L38:
            r11 = r27
        L3a:
            r13 = r1 & 64
            if (r13 == 0) goto L41
            boolean r13 = r0.previousPressed
            goto L43
        L41:
            r13 = r29
        L43:
            r14 = r1 & 128(0x80, float:1.8E-43)
            if (r14 == 0) goto L4a
            int r14 = r0.type
            goto L4c
        L4a:
            r14 = r30
        L4c:
            r1 = r1 & 512(0x200, float:7.17E-43)
            r18 = r14
            if (r1 == 0) goto L56
            long r14 = r0.scrollDelta
            r15 = r14
            goto L58
        L56:
            r15 = r32
        L58:
            r0 = r17
            r1 = r2
            r3 = r4
            r5 = r6
            r7 = r8
            r8 = r9
            r10 = r11
            r12 = r13
            r13 = r18
            r14 = r31
            androidx.compose.ui.input.pointer.PointerInputChange r0 = r0.m5041copyOHpmEuE(r1, r3, r5, r7, r8, r10, r12, r13, r14, r15)
            return r0
    }

    /* renamed from: copy-Tn9QgHE$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.input.pointer.PointerInputChange m5036copyTn9QgHE$default(androidx.compose.ui.input.pointer.PointerInputChange r16, long r17, long r19, long r21, boolean r23, float r24, long r25, long r27, boolean r29, int r30, long r31, int r33, java.lang.Object r34) {
            r0 = r16
            r1 = r33
            r2 = r1 & 1
            if (r2 == 0) goto Lb
            long r2 = r0.id
            goto Ld
        Lb:
            r2 = r17
        Ld:
            r4 = r1 & 2
            if (r4 == 0) goto L14
            long r4 = r0.uptimeMillis
            goto L16
        L14:
            r4 = r19
        L16:
            r6 = r1 & 4
            if (r6 == 0) goto L1d
            long r6 = r0.position
            goto L1f
        L1d:
            r6 = r21
        L1f:
            r8 = r1 & 8
            if (r8 == 0) goto L26
            boolean r8 = r0.pressed
            goto L28
        L26:
            r8 = r23
        L28:
            r9 = r1 & 16
            if (r9 == 0) goto L2f
            float r9 = r0.pressure
            goto L31
        L2f:
            r9 = r24
        L31:
            r10 = r1 & 32
            if (r10 == 0) goto L38
            long r10 = r0.previousUptimeMillis
            goto L3a
        L38:
            r10 = r25
        L3a:
            r12 = r1 & 64
            if (r12 == 0) goto L41
            long r12 = r0.previousPosition
            goto L43
        L41:
            r12 = r27
        L43:
            r14 = r1 & 128(0x80, float:1.8E-43)
            if (r14 == 0) goto L4a
            boolean r14 = r0.previousPressed
            goto L4c
        L4a:
            r14 = r29
        L4c:
            r15 = r1 & 256(0x100, float:3.59E-43)
            if (r15 == 0) goto L53
            int r15 = r0.type
            goto L55
        L53:
            r15 = r30
        L55:
            r1 = r1 & 512(0x200, float:7.17E-43)
            r29 = r14
            r30 = r15
            if (r1 == 0) goto L60
            long r14 = r0.scrollDelta
            goto L62
        L60:
            r14 = r31
        L62:
            r17 = r2
            r19 = r4
            r21 = r6
            r23 = r8
            r24 = r9
            r25 = r10
            r27 = r12
            r31 = r14
            androidx.compose.ui.input.pointer.PointerInputChange r0 = r16.m5042copyTn9QgHE(r17, r19, r21, r23, r24, r25, r27, r29, r30, r31)
            return r0
    }

    /* renamed from: copy-wbzehF4$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.input.pointer.PointerInputChange m5037copywbzehF4$default(androidx.compose.ui.input.pointer.PointerInputChange r16, long r17, long r19, long r21, boolean r23, float r24, long r25, long r27, boolean r29, int r30, java.util.List r31, long r32, int r34, java.lang.Object r35) {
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
            long r4 = r0.uptimeMillis
            goto L16
        L14:
            r4 = r19
        L16:
            r6 = r1 & 4
            if (r6 == 0) goto L1d
            long r6 = r0.position
            goto L1f
        L1d:
            r6 = r21
        L1f:
            r8 = r1 & 8
            if (r8 == 0) goto L26
            boolean r8 = r0.pressed
            goto L28
        L26:
            r8 = r23
        L28:
            r9 = r1 & 16
            if (r9 == 0) goto L2f
            float r9 = r0.pressure
            goto L31
        L2f:
            r9 = r24
        L31:
            r10 = r1 & 32
            if (r10 == 0) goto L38
            long r10 = r0.previousUptimeMillis
            goto L3a
        L38:
            r10 = r25
        L3a:
            r12 = r1 & 64
            if (r12 == 0) goto L41
            long r12 = r0.previousPosition
            goto L43
        L41:
            r12 = r27
        L43:
            r14 = r1 & 128(0x80, float:1.8E-43)
            if (r14 == 0) goto L4a
            boolean r14 = r0.previousPressed
            goto L4c
        L4a:
            r14 = r29
        L4c:
            r15 = r1 & 256(0x100, float:3.59E-43)
            if (r15 == 0) goto L53
            int r15 = r0.type
            goto L55
        L53:
            r15 = r30
        L55:
            r30 = r15
            r15 = r1 & 512(0x200, float:7.17E-43)
            if (r15 == 0) goto L60
            java.util.List r15 = r16.getHistorical()
            goto L62
        L60:
            r15 = r31
        L62:
            r1 = r1 & 1024(0x400, float:1.435E-42)
            r29 = r14
            r31 = r15
            if (r1 == 0) goto L6d
            long r14 = r0.scrollDelta
            goto L6f
        L6d:
            r14 = r32
        L6f:
            r17 = r2
            r19 = r4
            r21 = r6
            r23 = r8
            r24 = r9
            r25 = r10
            r27 = r12
            r32 = r14
            androidx.compose.ui.input.pointer.PointerInputChange r0 = r16.m5043copywbzehF4(r17, r19, r21, r23, r24, r25, r27, r29, r30, r31, r32)
            return r0
    }

    @kotlin.Deprecated(message = "use isConsumed and consume() pair of methods instead")
    public static /* synthetic */ void getConsumed$annotations() {
            return
    }

    public static /* synthetic */ void getHistorical$annotations() {
            return
    }

    private static /* synthetic */ void get_historical$annotations() {
            return
    }

    public static /* synthetic */ void isConsumed$annotations() {
            return
    }

    public final void consume() {
            r2 = this;
            androidx.compose.ui.input.pointer.ConsumedData r0 = r2.consumed
            r1 = 1
            r0.setDownChange(r1)
            androidx.compose.ui.input.pointer.ConsumedData r0 = r2.consumed
            r0.setPositionChange(r1)
            return
    }

    @kotlin.Deprecated(message = "Partial consumption has been deprecated. Use copy() instead without `consumed` parameter to create a shallow copy or a constructor to create a new PointerInputChange", replaceWith = @kotlin.ReplaceWith(expression = "copy(id, currentTime, currentPosition, currentPressed, previousTime, previousPosition, previousPressed, type, scrollDelta)", imports = {}))
    /* renamed from: copy-0GkPj7c  reason: not valid java name */
    public final androidx.compose.ui.input.pointer.PointerInputChange m5038copy0GkPj7c(long r25, long r27, long r29, boolean r31, long r32, long r34, boolean r36, androidx.compose.ui.input.pointer.ConsumedData r37, int r38, long r39) {
            r24 = this;
            r0 = r24
            androidx.compose.ui.input.pointer.PointerInputChange r23 = new androidx.compose.ui.input.pointer.PointerInputChange
            float r9 = r0.pressure
            boolean r1 = r37.getDownChange()
            if (r1 != 0) goto L15
            boolean r1 = r37.getPositionChange()
            if (r1 == 0) goto L13
            goto L15
        L13:
            r1 = 0
            goto L16
        L15:
            r1 = 1
        L16:
            r15 = r1
            java.util.List r17 = r24.getHistorical()
            long r1 = r0.originalEventPosition
            r20 = r1
            r22 = 0
            r1 = r23
            r2 = r25
            r4 = r27
            r6 = r29
            r8 = r31
            r10 = r32
            r12 = r34
            r14 = r36
            r16 = r38
            r18 = r39
            r1.<init>(r2, r4, r6, r8, r9, r10, r12, r14, r15, r16, r17, r18, r20, r22)
            r1 = r37
            r0.consumed = r1
            return r23
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use another copy() method with scrollDelta parameter instead", replaceWith = @kotlin.ReplaceWith(expression = "copy(id,currentTime, currentPosition, currentPressed, previousTime,previousPosition, previousPressed, consumed, type, this.scrollDelta)", imports = {}))
    /* renamed from: copy-Ezr-O64  reason: not valid java name */
    public final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputChange m5039copyEzrO64(long r25, long r27, long r29, boolean r31, long r32, long r34, boolean r36, androidx.compose.ui.input.pointer.ConsumedData r37, int r38) {
            r24 = this;
            r0 = r24
            androidx.compose.ui.input.pointer.PointerInputChange r23 = new androidx.compose.ui.input.pointer.PointerInputChange
            float r9 = r0.pressure
            boolean r1 = r37.getDownChange()
            if (r1 != 0) goto L15
            boolean r1 = r37.getPositionChange()
            if (r1 == 0) goto L13
            goto L15
        L13:
            r1 = 0
            goto L16
        L15:
            r1 = 1
        L16:
            r15 = r1
            java.util.List r17 = r24.getHistorical()
            long r1 = r0.scrollDelta
            r18 = r1
            long r1 = r0.originalEventPosition
            r20 = r1
            r22 = 0
            r1 = r23
            r2 = r25
            r4 = r27
            r6 = r29
            r8 = r31
            r10 = r32
            r12 = r34
            r14 = r36
            r16 = r38
            r1.<init>(r2, r4, r6, r8, r9, r10, r12, r14, r15, r16, r17, r18, r20, r22)
            r1 = r37
            r0.consumed = r1
            return r23
    }

    /* renamed from: copy-JKmWfYY  reason: not valid java name */
    public final androidx.compose.ui.input.pointer.PointerInputChange m5040copyJKmWfYY(long r20, long r22, long r24, boolean r26, long r27, long r29, boolean r31, int r32, long r33) {
            r19 = this;
            r0 = r19
            r1 = r20
            r3 = r22
            r5 = r24
            r7 = r26
            r9 = r27
            r11 = r29
            r13 = r31
            r14 = r32
            r16 = r33
            r15 = r19
            float r8 = r15.pressure
            java.util.List r18 = r19.getHistorical()
            r15 = r18
            androidx.compose.ui.input.pointer.PointerInputChange r0 = r0.m5043copywbzehF4(r1, r3, r5, r7, r8, r9, r11, r13, r14, r15, r16)
            return r0
    }

    /* renamed from: copy-OHpmEuE  reason: not valid java name */
    public final androidx.compose.ui.input.pointer.PointerInputChange m5041copyOHpmEuE(long r20, long r22, long r24, boolean r26, long r27, long r29, boolean r31, int r32, java.util.List<androidx.compose.ui.input.pointer.HistoricalChange> r33, long r34) {
            r19 = this;
            r0 = r19
            r1 = r20
            r3 = r22
            r5 = r24
            r7 = r26
            r9 = r27
            r11 = r29
            r13 = r31
            r14 = r32
            r15 = r33
            r16 = r34
            r8 = r19
            r18 = r0
            float r0 = r8.pressure
            r8 = r0
            r0 = r18
            androidx.compose.ui.input.pointer.PointerInputChange r0 = r0.m5043copywbzehF4(r1, r3, r5, r7, r8, r9, r11, r13, r14, r15, r16)
            return r0
    }

    /* renamed from: copy-Tn9QgHE  reason: not valid java name */
    public final androidx.compose.ui.input.pointer.PointerInputChange m5042copyTn9QgHE(long r25, long r27, long r29, boolean r31, float r32, long r33, long r35, boolean r37, int r38, long r39) {
            r24 = this;
            r0 = r24
            r2 = r25
            r4 = r27
            r6 = r29
            r8 = r31
            r9 = r32
            r10 = r33
            r12 = r35
            r14 = r37
            r16 = r38
            r18 = r39
            androidx.compose.ui.input.pointer.PointerInputChange r15 = new androidx.compose.ui.input.pointer.PointerInputChange
            r1 = r15
            java.util.List r17 = r24.getHistorical()
            r27 = r1
            long r1 = r0.originalEventPosition
            r20 = r1
            r22 = 0
            r1 = 0
            r2 = r15
            r15 = r1
            r1 = r27
            r23 = r2
            r2 = r25
            r1.<init>(r2, r4, r6, r8, r9, r10, r12, r14, r15, r16, r17, r18, r20, r22)
            androidx.compose.ui.input.pointer.ConsumedData r1 = r0.consumed
            r2 = r23
            r2.consumed = r1
            return r2
    }

    /* renamed from: copy-wbzehF4  reason: not valid java name */
    public final androidx.compose.ui.input.pointer.PointerInputChange m5043copywbzehF4(long r25, long r27, long r29, boolean r31, float r32, long r33, long r35, boolean r37, int r38, java.util.List<androidx.compose.ui.input.pointer.HistoricalChange> r39, long r40) {
            r24 = this;
            r0 = r24
            r2 = r25
            r4 = r27
            r6 = r29
            r8 = r31
            r9 = r32
            r10 = r33
            r12 = r35
            r14 = r37
            r16 = r38
            r17 = r39
            r18 = r40
            androidx.compose.ui.input.pointer.PointerInputChange r15 = new androidx.compose.ui.input.pointer.PointerInputChange
            r1 = r15
            r27 = r1
            long r1 = r0.originalEventPosition
            r20 = r1
            r22 = 0
            r1 = 0
            r2 = r15
            r15 = r1
            r1 = r27
            r23 = r2
            r2 = r25
            r1.<init>(r2, r4, r6, r8, r9, r10, r12, r14, r15, r16, r17, r18, r20, r22)
            androidx.compose.ui.input.pointer.ConsumedData r1 = r0.consumed
            r2 = r23
            r2.consumed = r1
            return r2
    }

    public final androidx.compose.ui.input.pointer.ConsumedData getConsumed() {
            r1 = this;
            androidx.compose.ui.input.pointer.ConsumedData r0 = r1.consumed
            return r0
    }

    public final java.util.List<androidx.compose.ui.input.pointer.HistoricalChange> getHistorical() {
            r1 = this;
            java.util.List<androidx.compose.ui.input.pointer.HistoricalChange> r0 = r1._historical
            if (r0 != 0) goto L8
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L8:
            return r0
    }

    /* renamed from: getId-J3iCeTQ  reason: not valid java name */
    public final long m5044getIdJ3iCeTQ() {
            r2 = this;
            long r0 = r2.id
            return r0
    }

    /* renamed from: getOriginalEventPosition-F1C5BW0$ui_release  reason: not valid java name */
    public final long m5045getOriginalEventPositionF1C5BW0$ui_release() {
            r2 = this;
            long r0 = r2.originalEventPosition
            return r0
    }

    /* renamed from: getPosition-F1C5BW0  reason: not valid java name */
    public final long m5046getPositionF1C5BW0() {
            r2 = this;
            long r0 = r2.position
            return r0
    }

    public final boolean getPressed() {
            r1 = this;
            boolean r0 = r1.pressed
            return r0
    }

    public final float getPressure() {
            r1 = this;
            float r0 = r1.pressure
            return r0
    }

    /* renamed from: getPreviousPosition-F1C5BW0  reason: not valid java name */
    public final long m5047getPreviousPositionF1C5BW0() {
            r2 = this;
            long r0 = r2.previousPosition
            return r0
    }

    public final boolean getPreviousPressed() {
            r1 = this;
            boolean r0 = r1.previousPressed
            return r0
    }

    public final long getPreviousUptimeMillis() {
            r2 = this;
            long r0 = r2.previousUptimeMillis
            return r0
    }

    /* renamed from: getScrollDelta-F1C5BW0  reason: not valid java name */
    public final long m5048getScrollDeltaF1C5BW0() {
            r2 = this;
            long r0 = r2.scrollDelta
            return r0
    }

    /* renamed from: getType-T8wyACA  reason: not valid java name */
    public final int m5049getTypeT8wyACA() {
            r1 = this;
            int r0 = r1.type
            return r0
    }

    public final long getUptimeMillis() {
            r2 = this;
            long r0 = r2.uptimeMillis
            return r0
    }

    public final boolean isConsumed() {
            r1 = this;
            androidx.compose.ui.input.pointer.ConsumedData r0 = r1.consumed
            boolean r0 = r0.getDownChange()
            if (r0 != 0) goto L13
            androidx.compose.ui.input.pointer.ConsumedData r0 = r1.consumed
            boolean r0 = r0.getPositionChange()
            if (r0 == 0) goto L11
            goto L13
        L11:
            r0 = 0
            goto L14
        L13:
            r0 = 1
        L14:
            return r0
    }

    /* renamed from: setOriginalEventPosition-k-4lQ0M$ui_release  reason: not valid java name */
    public final void m5050setOriginalEventPositionk4lQ0M$ui_release(long r1) {
            r0 = this;
            r0.originalEventPosition = r1
            return
    }

    public java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PointerInputChange(id="
            r0.<init>(r1)
            long r1 = r4.id
            java.lang.String r1 = androidx.compose.ui.input.pointer.PointerId.m5030toStringimpl(r1)
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.String r2 = ", uptimeMillis="
            java.lang.StringBuilder r1 = r1.append(r2)
            long r2 = r4.uptimeMillis
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", position="
            java.lang.StringBuilder r1 = r1.append(r2)
            long r2 = r4.position
            java.lang.String r2 = androidx.compose.ui.geometry.Offset.m3607toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", pressed="
            java.lang.StringBuilder r1 = r1.append(r2)
            boolean r2 = r4.pressed
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", pressure="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r4.pressure
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", previousUptimeMillis="
            java.lang.StringBuilder r1 = r1.append(r2)
            long r2 = r4.previousUptimeMillis
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", previousPosition="
            java.lang.StringBuilder r1 = r1.append(r2)
            long r2 = r4.previousPosition
            java.lang.String r2 = androidx.compose.ui.geometry.Offset.m3607toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", previousPressed="
            java.lang.StringBuilder r1 = r1.append(r2)
            boolean r2 = r4.previousPressed
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", isConsumed="
            java.lang.StringBuilder r1 = r1.append(r2)
            boolean r2 = r4.isConsumed()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", type="
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r4.type
            java.lang.String r2 = androidx.compose.ui.input.pointer.PointerType.m5120toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", historical="
            java.lang.StringBuilder r1 = r1.append(r2)
            java.util.List r2 = r4.getHistorical()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ",scrollDelta="
            r1.append(r2)
            long r1 = r4.scrollDelta
            java.lang.String r1 = androidx.compose.ui.geometry.Offset.m3607toStringimpl(r1)
            java.lang.StringBuilder r1 = r0.append(r1)
            r2 = 41
            r1.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
    }
}

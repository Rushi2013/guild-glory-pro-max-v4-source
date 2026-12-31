package androidx.compose.ui.input.pointer;
/* compiled from: PointerInputEventProcessor.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputChangeEventProducer;", "", "()V", "previousPointerInputData", "Landroidx/collection/LongSparseArray;", "Landroidx/compose/ui/input/pointer/PointerInputChangeEventProducer$PointerInputData;", "clear", "", "produce", "Landroidx/compose/ui/input/pointer/InternalPointerEvent;", "pointerInputEvent", "Landroidx/compose/ui/input/pointer/PointerInputEvent;", "positionCalculator", "Landroidx/compose/ui/input/pointer/PositionCalculator;", "PointerInputData", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class PointerInputChangeEventProducer {
    private final androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChangeEventProducer.PointerInputData> previousPointerInputData;

    /* compiled from: PointerInputEventProcessor.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\b\u001a\u00020\tø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputChangeEventProducer$PointerInputData;", "", "uptime", "", "positionOnScreen", "Landroidx/compose/ui/geometry/Offset;", "down", "", "type", "Landroidx/compose/ui/input/pointer/PointerType;", "(JJZILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getDown", "()Z", "getPositionOnScreen-F1C5BW0", "()J", "J", "getType-T8wyACA", "()I", "I", "getUptime", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class PointerInputData {
        private final boolean down;
        private final long positionOnScreen;
        private final int type;
        private final long uptime;

        private PointerInputData(long r1, long r3, boolean r5, int r6) {
                r0 = this;
                r0.<init>()
                r0.uptime = r1
                r0.positionOnScreen = r3
                r0.down = r5
                r0.type = r6
                return
        }

        public /* synthetic */ PointerInputData(long r1, long r3, boolean r5, int r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
                r0 = this;
                r0.<init>(r1, r3, r5, r6)
                return
        }

        public final boolean getDown() {
                r1 = this;
                boolean r0 = r1.down
                return r0
        }

        /* renamed from: getPositionOnScreen-F1C5BW0  reason: not valid java name */
        public final long m5051getPositionOnScreenF1C5BW0() {
                r2 = this;
                long r0 = r2.positionOnScreen
                return r0
        }

        /* renamed from: getType-T8wyACA  reason: not valid java name */
        public final int m5052getTypeT8wyACA() {
                r1 = this;
                int r0 = r1.type
                return r0
        }

        public final long getUptime() {
                r2 = this;
                long r0 = r2.uptime
                return r0
        }
    }

    public PointerInputChangeEventProducer() {
            r4 = this;
            r4.<init>()
            androidx.collection.LongSparseArray r0 = new androidx.collection.LongSparseArray
            r1 = 1
            r2 = 0
            r3 = 0
            r0.<init>(r3, r1, r2)
            r4.previousPointerInputData = r0
            return
    }

    public final void clear() {
            r1 = this;
            androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChangeEventProducer$PointerInputData> r0 = r1.previousPointerInputData
            r0.clear()
            return
    }

    public final androidx.compose.ui.input.pointer.InternalPointerEvent produce(androidx.compose.ui.input.pointer.PointerInputEvent r36, androidx.compose.ui.input.pointer.PositionCalculator r37) {
            r35 = this;
            r0 = r35
            androidx.collection.LongSparseArray r1 = new androidx.collection.LongSparseArray
            java.util.List r2 = r36.getPointers()
            int r2 = r2.size()
            r1.<init>(r2)
            java.util.List r2 = r36.getPointers()
            int r3 = r2.size()
            r5 = 0
        L18:
            if (r5 >= r3) goto Lc7
            java.lang.Object r6 = r2.get(r5)
            androidx.compose.ui.input.pointer.PointerInputEventData r6 = (androidx.compose.ui.input.pointer.PointerInputEventData) r6
            androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChangeEventProducer$PointerInputData> r7 = r0.previousPointerInputData
            long r8 = r6.m5061getIdJ3iCeTQ()
            java.lang.Object r7 = r7.get(r8)
            androidx.compose.ui.input.pointer.PointerInputChangeEventProducer$PointerInputData r7 = (androidx.compose.ui.input.pointer.PointerInputChangeEventProducer.PointerInputData) r7
            if (r7 != 0) goto L3f
            long r7 = r6.getUptime()
            long r9 = r6.m5063getPositionF1C5BW0()
            r22 = r7
            r24 = r9
            r26 = 0
            r7 = r37
            goto L57
        L3f:
            long r8 = r7.getUptime()
            boolean r10 = r7.getDown()
            long r11 = r7.m5051getPositionOnScreenF1C5BW0()
            r7 = r37
            long r11 = r7.mo5129screenToLocalMKHz9U(r11)
            r22 = r8
            r26 = r10
            r24 = r11
        L57:
            long r8 = r6.m5061getIdJ3iCeTQ()
            androidx.compose.ui.input.pointer.PointerInputChange r10 = new androidx.compose.ui.input.pointer.PointerInputChange
            r13 = r10
            long r14 = r6.m5061getIdJ3iCeTQ()
            long r16 = r6.getUptime()
            long r18 = r6.m5063getPositionF1C5BW0()
            boolean r20 = r6.getDown()
            float r21 = r6.getPressure()
            int r28 = r6.m5066getTypeT8wyACA()
            java.util.List r29 = r6.getHistorical()
            long r30 = r6.m5065getScrollDeltaF1C5BW0()
            long r32 = r6.m5062getOriginalEventPositionF1C5BW0()
            r34 = 0
            r27 = 0
            r13.<init>(r14, r16, r18, r20, r21, r22, r24, r26, r27, r28, r29, r30, r32, r34)
            r1.put(r8, r10)
            boolean r8 = r6.getDown()
            if (r8 == 0) goto Lba
            androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChangeEventProducer$PointerInputData> r8 = r0.previousPointerInputData
            long r9 = r6.m5061getIdJ3iCeTQ()
            androidx.compose.ui.input.pointer.PointerInputChangeEventProducer$PointerInputData r14 = new androidx.compose.ui.input.pointer.PointerInputChangeEventProducer$PointerInputData
            long r12 = r6.getUptime()
            long r15 = r6.m5064getPositionOnScreenF1C5BW0()
            boolean r17 = r6.getDown()
            int r6 = r6.m5066getTypeT8wyACA()
            r18 = 0
            r11 = r14
            r4 = r14
            r14 = r15
            r16 = r17
            r17 = r6
            r11.<init>(r12, r14, r16, r17, r18)
            r8.put(r9, r4)
            goto Lc3
        Lba:
            androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChangeEventProducer$PointerInputData> r4 = r0.previousPointerInputData
            long r8 = r6.m5061getIdJ3iCeTQ()
            r4.remove(r8)
        Lc3:
            int r5 = r5 + 1
            goto L18
        Lc7:
            androidx.compose.ui.input.pointer.InternalPointerEvent r2 = new androidx.compose.ui.input.pointer.InternalPointerEvent
            r3 = r36
            r2.<init>(r1, r3)
            return r2
    }
}

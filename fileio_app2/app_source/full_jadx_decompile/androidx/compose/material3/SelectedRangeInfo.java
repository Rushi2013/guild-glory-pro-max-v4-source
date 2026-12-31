package androidx.compose.material3;
/* compiled from: DateRangePicker.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\n\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0011"}, d2 = {"Landroidx/compose/material3/SelectedRangeInfo;", "", "gridStartCoordinates", "Landroidx/compose/ui/unit/IntOffset;", "gridEndCoordinates", "firstIsSelectionStart", "", "lastIsSelectionEnd", "(JJZZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getFirstIsSelectionStart", "()Z", "getGridEndCoordinates-nOcc-ac", "()J", "J", "getGridStartCoordinates-nOcc-ac", "getLastIsSelectionEnd", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SelectedRangeInfo {
    public static final int $stable = 0;
    public static final androidx.compose.material3.SelectedRangeInfo.Companion Companion = null;
    private final boolean firstIsSelectionStart;
    private final long gridEndCoordinates;
    private final long gridStartCoordinates;
    private final boolean lastIsSelectionEnd;

    /* compiled from: DateRangePicker.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¨\u0006\n"}, d2 = {"Landroidx/compose/material3/SelectedRangeInfo$Companion;", "", "()V", "calculateRangeInfo", "Landroidx/compose/material3/SelectedRangeInfo;", "month", "Landroidx/compose/material3/internal/CalendarMonth;", "startDate", "Landroidx/compose/material3/internal/CalendarDate;", "endDate", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.material3.SelectedRangeInfo calculateRangeInfo(androidx.compose.material3.internal.CalendarMonth r12, androidx.compose.material3.internal.CalendarDate r13, androidx.compose.material3.internal.CalendarDate r14) {
                r11 = this;
                long r0 = r13.getUtcTimeMillis()
                long r2 = r12.getEndUtcTimeMillis()
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 > 0) goto L7a
                long r0 = r14.getUtcTimeMillis()
                long r2 = r12.getStartUtcTimeMillis()
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 >= 0) goto L19
                goto L7a
            L19:
                long r0 = r13.getUtcTimeMillis()
                long r2 = r12.getStartUtcTimeMillis()
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                r1 = 0
                r2 = 1
                if (r0 < 0) goto L29
                r8 = r2
                goto L2a
            L29:
                r8 = r1
            L2a:
                long r3 = r14.getUtcTimeMillis()
                long r5 = r12.getEndUtcTimeMillis()
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 > 0) goto L38
                r9 = r2
                goto L39
            L38:
                r9 = r1
            L39:
                if (r8 == 0) goto L46
                int r0 = r12.getDaysFromStartOfWeekToFirstOfMonth()
                int r13 = r13.getDayOfMonth()
                int r0 = r0 + r13
                int r0 = r0 - r2
                goto L4a
            L46:
                int r0 = r12.getDaysFromStartOfWeekToFirstOfMonth()
            L4a:
                if (r9 == 0) goto L57
                int r12 = r12.getDaysFromStartOfWeekToFirstOfMonth()
                int r13 = r14.getDayOfMonth()
                int r12 = r12 + r13
                int r12 = r12 - r2
                goto L62
            L57:
                int r13 = r12.getDaysFromStartOfWeekToFirstOfMonth()
                int r12 = r12.getNumberOfDays()
                int r13 = r13 + r12
                int r12 = r13 + (-1)
            L62:
                int r13 = r0 % 7
                int r0 = r0 / 7
                long r4 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r13, r0)
                int r13 = r12 % 7
                int r12 = r12 / 7
                long r6 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r13, r12)
                androidx.compose.material3.SelectedRangeInfo r12 = new androidx.compose.material3.SelectedRangeInfo
                r10 = 0
                r3 = r12
                r3.<init>(r4, r6, r8, r9, r10)
                return r12
            L7a:
                r12 = 0
                return r12
        }
    }

    static {
            androidx.compose.material3.SelectedRangeInfo$Companion r0 = new androidx.compose.material3.SelectedRangeInfo$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.material3.SelectedRangeInfo.Companion = r0
            return
    }

    private SelectedRangeInfo(long r1, long r3, boolean r5, boolean r6) {
            r0 = this;
            r0.<init>()
            r0.gridStartCoordinates = r1
            r0.gridEndCoordinates = r3
            r0.firstIsSelectionStart = r5
            r0.lastIsSelectionEnd = r6
            return
    }

    public /* synthetic */ SelectedRangeInfo(long r1, long r3, boolean r5, boolean r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r3, r5, r6)
            return
    }

    public final boolean getFirstIsSelectionStart() {
            r1 = this;
            boolean r0 = r1.firstIsSelectionStart
            return r0
    }

    /* renamed from: getGridEndCoordinates-nOcc-ac  reason: not valid java name */
    public final long m2150getGridEndCoordinatesnOccac() {
            r2 = this;
            long r0 = r2.gridEndCoordinates
            return r0
    }

    /* renamed from: getGridStartCoordinates-nOcc-ac  reason: not valid java name */
    public final long m2151getGridStartCoordinatesnOccac() {
            r2 = this;
            long r0 = r2.gridStartCoordinates
            return r0
    }

    public final boolean getLastIsSelectionEnd() {
            r1 = this;
            boolean r0 = r1.lastIsSelectionEnd
            return r0
    }
}

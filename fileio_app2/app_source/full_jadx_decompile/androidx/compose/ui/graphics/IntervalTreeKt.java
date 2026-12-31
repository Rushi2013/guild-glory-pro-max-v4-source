package androidx.compose.ui.graphics;
/* compiled from: IntervalTree.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\"\u001c\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"EmptyInterval", "Landroidx/compose/ui/graphics/Interval;", "", "getEmptyInterval", "()Landroidx/compose/ui/graphics/Interval;", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class IntervalTreeKt {
    private static final androidx.compose.ui.graphics.Interval<java.lang.Object> EmptyInterval = null;

    static {
            androidx.compose.ui.graphics.Interval r0 = new androidx.compose.ui.graphics.Interval
            r1 = 1
            r2 = 0
            r3 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r0.<init>(r3, r1, r2)
            androidx.compose.ui.graphics.IntervalTreeKt.EmptyInterval = r0
            return
    }

    public static final androidx.compose.ui.graphics.Interval<java.lang.Object> getEmptyInterval() {
            androidx.compose.ui.graphics.Interval<java.lang.Object> r0 = androidx.compose.ui.graphics.IntervalTreeKt.EmptyInterval
            return r0
    }
}

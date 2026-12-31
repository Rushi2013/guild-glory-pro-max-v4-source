package androidx.compose.foundation.text.modifiers;
/* compiled from: LayoutUtils.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u001a2\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a*\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a2\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, d2 = {"finalConstraints", "Landroidx/compose/ui/unit/Constraints;", "constraints", "softWrap", "", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "maxIntrinsicWidth", "", "finalConstraints-tfFHcEY", "(JZIF)J", "finalMaxLines", "", "maxLinesIn", "finalMaxLines-xdlQI24", "(ZII)I", "finalMaxWidth", "finalMaxWidth-tfFHcEY", "(JZIF)I", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayoutUtilsKt {
    /* renamed from: finalConstraints-tfFHcEY  reason: not valid java name */
    public static final long m1299finalConstraintstfFHcEY(long r1, boolean r3, int r4, float r5) {
            androidx.compose.ui.unit.Constraints$Companion r0 = androidx.compose.ui.unit.Constraints.Companion
            int r3 = m1301finalMaxWidthtfFHcEY(r1, r3, r4, r5)
            int r1 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r1)
            r2 = 0
            long r1 = r0.m6261fitPrioritizingWidthZbe2FdA(r2, r3, r2, r1)
            return r1
    }

    /* renamed from: finalMaxLines-xdlQI24  reason: not valid java name */
    public static final int m1300finalMaxLinesxdlQI24(boolean r1, int r2, int r3) {
            r0 = 1
            if (r1 != 0) goto L10
            androidx.compose.ui.text.style.TextOverflow$Companion r1 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r1 = r1.m6238getEllipsisgIe3tQ8()
            boolean r1 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r2, r1)
            if (r1 == 0) goto L10
            goto L14
        L10:
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r0)
        L14:
            return r0
    }

    /* renamed from: finalMaxWidth-tfFHcEY  reason: not valid java name */
    public static final int m1301finalMaxWidthtfFHcEY(long r0, boolean r2, int r3, float r4) {
            if (r2 != 0) goto Le
            androidx.compose.ui.text.style.TextOverflow$Companion r2 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r2 = r2.m6238getEllipsisgIe3tQ8()
            boolean r2 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r3, r2)
            if (r2 == 0) goto L19
        Le:
            boolean r2 = androidx.compose.ui.unit.Constraints.m6248getHasBoundedWidthimpl(r0)
            if (r2 == 0) goto L19
            int r2 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r0)
            goto L1c
        L19:
            r2 = 2147483647(0x7fffffff, float:NaN)
        L1c:
            int r3 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r0)
            if (r3 != r2) goto L23
            goto L2f
        L23:
            int r3 = androidx.compose.foundation.text.TextDelegateKt.ceilToIntPx(r4)
            int r0 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r0)
            int r2 = kotlin.ranges.RangesKt.coerceIn(r3, r0, r2)
        L2f:
            return r2
    }
}

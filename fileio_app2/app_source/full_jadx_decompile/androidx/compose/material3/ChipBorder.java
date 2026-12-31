package androidx.compose.material3;
/* compiled from: Chip.kt */
@kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Maintained for binary compatibility. Use the chipBorder functions instead")
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0016\u0010\u0002\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u0005\u001a\u00020\u0006X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\tR\u0016\u0010\u0004\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, d2 = {"Landroidx/compose/material3/ChipBorder;", "", "borderColor", "Landroidx/compose/ui/graphics/Color;", "disabledBorderColor", "borderWidth", "Landroidx/compose/ui/unit/Dp;", "(JJFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "F", "borderStroke", "Landroidx/compose/runtime/State;", "Landroidx/compose/foundation/BorderStroke;", "enabled", "", "borderStroke$material3_release", "(ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "equals", "other", "hashCode", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ChipBorder {
    public static final int $stable = 0;
    private final long borderColor;
    private final float borderWidth;
    private final long disabledBorderColor;

    static {
            return
    }

    private ChipBorder(long r1, long r3, float r5) {
            r0 = this;
            r0.<init>()
            r0.borderColor = r1
            r0.disabledBorderColor = r3
            r0.borderWidth = r5
            return
    }

    public /* synthetic */ ChipBorder(long r1, long r3, float r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r3, r5)
            return
    }

    public final androidx.compose.runtime.State<androidx.compose.foundation.BorderStroke> borderStroke$material3_release(boolean r4, androidx.compose.runtime.Composer r5, int r6) {
            r3 = this;
            java.lang.String r0 = "C(borderStroke)2734@128285L120:Chip.kt#uh7d8r"
            r1 = 1899621712(0x7139ed50, float:9.206659E29)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ChipBorder.borderStroke (Chip.kt:2733)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r6, r0, r2)
        L14:
            float r6 = r3.borderWidth
            if (r4 == 0) goto L1b
            long r0 = r3.borderColor
            goto L1d
        L1b:
            long r0 = r3.disabledBorderColor
        L1d:
            androidx.compose.foundation.BorderStroke r4 = androidx.compose.foundation.BorderStrokeKt.m263BorderStrokecXLIe8U(r6, r0)
            r6 = 0
            androidx.compose.runtime.State r4 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r4, r5, r6)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L2f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2f:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            return r4
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L30
            boolean r2 = r7 instanceof androidx.compose.material3.ChipBorder
            if (r2 != 0) goto Lc
            goto L30
        Lc:
            long r2 = r6.borderColor
            androidx.compose.material3.ChipBorder r7 = (androidx.compose.material3.ChipBorder) r7
            long r4 = r7.borderColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L19
            return r1
        L19:
            long r2 = r6.disabledBorderColor
            long r4 = r7.disabledBorderColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L24
            return r1
        L24:
            float r2 = r6.borderWidth
            float r7 = r7.borderWidth
            boolean r7 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r2, r7)
            if (r7 != 0) goto L2f
            return r1
        L2f:
            return r0
        L30:
            return r1
    }

    public int hashCode() {
            r3 = this;
            long r0 = r3.borderColor
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            int r0 = r0 * 31
            long r1 = r3.disabledBorderColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r3.borderWidth
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }
}

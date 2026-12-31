package androidx.compose.material3;
/* compiled from: TabRow.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J,\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0007\u001a\u00020\bJ*\u0010\u0012\u001a\u00020\b*\u00020\u00112\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u0013"}, d2 = {"Landroidx/compose/material3/ScrollableTabData;", "", "scrollState", "Landroidx/compose/foundation/ScrollState;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "(Landroidx/compose/foundation/ScrollState;Lkotlinx/coroutines/CoroutineScope;)V", "selectedTab", "", "Ljava/lang/Integer;", "onLaidOut", "", "density", "Landroidx/compose/ui/unit/Density;", "edgeOffset", "tabPositions", "", "Landroidx/compose/material3/TabPosition;", "calculateTabOffset", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ScrollableTabData {
    private final kotlinx.coroutines.CoroutineScope coroutineScope;
    private final androidx.compose.foundation.ScrollState scrollState;
    private java.lang.Integer selectedTab;

    public ScrollableTabData(androidx.compose.foundation.ScrollState r1, kotlinx.coroutines.CoroutineScope r2) {
            r0 = this;
            r0.<init>()
            r0.scrollState = r1
            r0.coroutineScope = r2
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.ScrollState access$getScrollState$p(androidx.compose.material3.ScrollableTabData r0) {
            androidx.compose.foundation.ScrollState r0 = r0.scrollState
            return r0
    }

    private final int calculateTabOffset(androidx.compose.material3.TabPosition r3, androidx.compose.ui.unit.Density r4, int r5, java.util.List<androidx.compose.material3.TabPosition> r6) {
            r2 = this;
            java.lang.Object r6 = kotlin.collections.CollectionsKt.last(r6)
            androidx.compose.material3.TabPosition r6 = (androidx.compose.material3.TabPosition) r6
            float r6 = r6.m2264getRightD9Ej5fM()
            int r6 = r4.mo367roundToPx0680j_4(r6)
            int r6 = r6 + r5
            androidx.compose.foundation.ScrollState r5 = r2.scrollState
            int r5 = r5.getMaxValue()
            int r5 = r6 - r5
            float r0 = r3.m2263getLeftD9Ej5fM()
            int r0 = r4.mo367roundToPx0680j_4(r0)
            int r1 = r5 / 2
            float r3 = r3.m2265getWidthD9Ej5fM()
            int r3 = r4.mo367roundToPx0680j_4(r3)
            int r3 = r3 / 2
            int r1 = r1 - r3
            int r0 = r0 - r1
            int r6 = r6 - r5
            r3 = 0
            int r4 = kotlin.ranges.RangesKt.coerceAtLeast(r6, r3)
            int r3 = kotlin.ranges.RangesKt.coerceIn(r0, r3, r4)
            return r3
    }

    public final void onLaidOut(androidx.compose.ui.unit.Density r7, int r8, java.util.List<androidx.compose.material3.TabPosition> r9, int r10) {
            r6 = this;
            java.lang.Integer r0 = r6.selectedTab
            if (r0 != 0) goto L5
            goto Lb
        L5:
            int r0 = r0.intValue()
            if (r0 == r10) goto L37
        Lb:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            r6.selectedTab = r0
            java.lang.Object r10 = kotlin.collections.CollectionsKt.getOrNull(r9, r10)
            androidx.compose.material3.TabPosition r10 = (androidx.compose.material3.TabPosition) r10
            if (r10 == 0) goto L37
            int r7 = r6.calculateTabOffset(r10, r7, r8, r9)
            androidx.compose.foundation.ScrollState r8 = r6.scrollState
            int r8 = r8.getValue()
            if (r8 == r7) goto L37
            kotlinx.coroutines.CoroutineScope r0 = r6.coroutineScope
            androidx.compose.material3.ScrollableTabData$onLaidOut$1$1 r8 = new androidx.compose.material3.ScrollableTabData$onLaidOut$1$1
            r9 = 0
            r8.<init>(r6, r7, r9)
            r3 = r8
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = 3
            r5 = 0
            r1 = 0
            r2 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
        L37:
            return
    }
}

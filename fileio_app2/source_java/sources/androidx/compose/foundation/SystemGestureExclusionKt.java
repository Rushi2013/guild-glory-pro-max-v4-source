package androidx.compose.foundation;
/* compiled from: SystemGestureExclusion.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0000\u001a\u00020\u00012\u0016\b\b\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u0083\b\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0001\u001a\u001e\u0010\u0006\u001a\u00020\u0001*\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¨\u0006\u0007"}, d2 = {"excludeFromSystemGestureQ", "Landroidx/compose/ui/Modifier;", "exclusion", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/geometry/Rect;", "systemGestureExclusion", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SystemGestureExclusionKt {
    private static final androidx.compose.ui.Modifier excludeFromSystemGestureQ(kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.geometry.Rect> r1) {
            androidx.compose.foundation.ExcludeFromSystemGestureElement r0 = new androidx.compose.foundation.ExcludeFromSystemGestureElement
            r0.<init>(r1)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            return r0
    }

    public static final androidx.compose.ui.Modifier systemGestureExclusion(androidx.compose.ui.Modifier r2) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 >= r1) goto L7
            goto L13
        L7:
            androidx.compose.foundation.ExcludeFromSystemGestureElement r0 = new androidx.compose.foundation.ExcludeFromSystemGestureElement
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r2 = r2.then(r0)
        L13:
            return r2
    }

    public static final androidx.compose.ui.Modifier systemGestureExclusion(androidx.compose.ui.Modifier r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.geometry.Rect> r3) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 >= r1) goto L7
            goto L12
        L7:
            androidx.compose.foundation.ExcludeFromSystemGestureElement r0 = new androidx.compose.foundation.ExcludeFromSystemGestureElement
            r0.<init>(r3)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r2 = r2.then(r0)
        L12:
            return r2
    }
}

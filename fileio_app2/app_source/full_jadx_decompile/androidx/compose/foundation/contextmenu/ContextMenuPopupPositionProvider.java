package androidx.compose.foundation.contextmenu;
/* compiled from: ContextMenuPopupPositionProvider.android.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J2\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0002\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0005\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/contextmenu/ContextMenuPopupPositionProvider;", "Landroidx/compose/ui/window/PopupPositionProvider;", "localPosition", "Landroidx/compose/ui/unit/IntOffset;", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "calculatePosition", "anchorBounds", "Landroidx/compose/ui/unit/IntRect;", "windowSize", "Landroidx/compose/ui/unit/IntSize;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "popupContentSize", "calculatePosition-llwVHH4", "(Landroidx/compose/ui/unit/IntRect;JLandroidx/compose/ui/unit/LayoutDirection;J)J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ContextMenuPopupPositionProvider implements androidx.compose.ui.window.PopupPositionProvider {
    public static final int $stable = 0;
    private final long localPosition;

    static {
            return
    }

    private ContextMenuPopupPositionProvider(long r1) {
            r0 = this;
            r0.<init>()
            r0.localPosition = r1
            return
    }

    public /* synthetic */ ContextMenuPopupPositionProvider(long r1, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* renamed from: calculatePosition-llwVHH4  reason: not valid java name */
    public long mo345calculatePositionllwVHH4(androidx.compose.ui.unit.IntRect r8, long r9, androidx.compose.ui.unit.LayoutDirection r11, long r12) {
            r7 = this;
            int r0 = r8.getLeft()
            long r1 = r7.localPosition
            int r1 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r1)
            int r0 = r0 + r1
            int r1 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r12)
            int r2 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r9)
            androidx.compose.ui.unit.LayoutDirection r3 = androidx.compose.ui.unit.LayoutDirection.Ltr
            if (r11 != r3) goto L19
            r11 = 1
            goto L1a
        L19:
            r11 = 0
        L1a:
            int r11 = androidx.compose.foundation.contextmenu.ContextMenuPopupPositionProvider_androidKt.alignPopupAxis(r0, r1, r2, r11)
            int r8 = r8.getTop()
            long r0 = r7.localPosition
            int r0 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r0)
            int r1 = r8 + r0
            int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r12)
            int r3 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r9)
            r5 = 8
            r6 = 0
            r4 = 0
            int r8 = androidx.compose.foundation.contextmenu.ContextMenuPopupPositionProvider_androidKt.alignPopupAxis$default(r1, r2, r3, r4, r5, r6)
            long r8 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r11, r8)
            return r8
    }
}

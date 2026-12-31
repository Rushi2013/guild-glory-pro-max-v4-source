package androidx.compose.ui.text;
/* compiled from: TextLinkStyles.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/text/TextLinkStyles;", "", "style", "Landroidx/compose/ui/text/SpanStyle;", "focusedStyle", "hoveredStyle", "pressedStyle", "(Landroidx/compose/ui/text/SpanStyle;Landroidx/compose/ui/text/SpanStyle;Landroidx/compose/ui/text/SpanStyle;Landroidx/compose/ui/text/SpanStyle;)V", "getFocusedStyle", "()Landroidx/compose/ui/text/SpanStyle;", "getHoveredStyle", "getPressedStyle", "getStyle", "equals", "", "other", "hashCode", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextLinkStyles {
    public static final int $stable = 0;
    private final androidx.compose.ui.text.SpanStyle focusedStyle;
    private final androidx.compose.ui.text.SpanStyle hoveredStyle;
    private final androidx.compose.ui.text.SpanStyle pressedStyle;
    private final androidx.compose.ui.text.SpanStyle style;

    static {
            return
    }

    public TextLinkStyles() {
            r7 = this;
            r5 = 15
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public TextLinkStyles(androidx.compose.ui.text.SpanStyle r1, androidx.compose.ui.text.SpanStyle r2, androidx.compose.ui.text.SpanStyle r3, androidx.compose.ui.text.SpanStyle r4) {
            r0 = this;
            r0.<init>()
            r0.style = r1
            r0.focusedStyle = r2
            r0.hoveredStyle = r3
            r0.pressedStyle = r4
            return
    }

    public /* synthetic */ TextLinkStyles(androidx.compose.ui.text.SpanStyle r2, androidx.compose.ui.text.SpanStyle r3, androidx.compose.ui.text.SpanStyle r4, androidx.compose.ui.text.SpanStyle r5, int r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r1 = this;
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto L6
            r2 = r0
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lb
            r3 = r0
        Lb:
            r7 = r6 & 4
            if (r7 == 0) goto L10
            r4 = r0
        L10:
            r6 = r6 & 8
            if (r6 == 0) goto L15
            r5 = r0
        L15:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L3b
            boolean r2 = r5 instanceof androidx.compose.ui.text.TextLinkStyles
            if (r2 != 0) goto Lc
            goto L3b
        Lc:
            androidx.compose.ui.text.SpanStyle r2 = r4.style
            androidx.compose.ui.text.TextLinkStyles r5 = (androidx.compose.ui.text.TextLinkStyles) r5
            androidx.compose.ui.text.SpanStyle r3 = r5.style
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L19
            return r1
        L19:
            androidx.compose.ui.text.SpanStyle r2 = r4.focusedStyle
            androidx.compose.ui.text.SpanStyle r3 = r5.focusedStyle
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L24
            return r1
        L24:
            androidx.compose.ui.text.SpanStyle r2 = r4.hoveredStyle
            androidx.compose.ui.text.SpanStyle r3 = r5.hoveredStyle
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L2f
            return r1
        L2f:
            androidx.compose.ui.text.SpanStyle r2 = r4.pressedStyle
            androidx.compose.ui.text.SpanStyle r5 = r5.pressedStyle
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r5)
            if (r5 != 0) goto L3a
            return r1
        L3a:
            return r0
        L3b:
            return r1
    }

    public final androidx.compose.ui.text.SpanStyle getFocusedStyle() {
            r1 = this;
            androidx.compose.ui.text.SpanStyle r0 = r1.focusedStyle
            return r0
    }

    public final androidx.compose.ui.text.SpanStyle getHoveredStyle() {
            r1 = this;
            androidx.compose.ui.text.SpanStyle r0 = r1.hoveredStyle
            return r0
    }

    public final androidx.compose.ui.text.SpanStyle getPressedStyle() {
            r1 = this;
            androidx.compose.ui.text.SpanStyle r0 = r1.pressedStyle
            return r0
    }

    public final androidx.compose.ui.text.SpanStyle getStyle() {
            r1 = this;
            androidx.compose.ui.text.SpanStyle r0 = r1.style
            return r0
    }

    public int hashCode() {
            r3 = this;
            androidx.compose.ui.text.SpanStyle r0 = r3.style
            r1 = 0
            if (r0 == 0) goto La
            int r0 = r0.hashCode()
            goto Lb
        La:
            r0 = r1
        Lb:
            int r0 = r0 * 31
            androidx.compose.ui.text.SpanStyle r2 = r3.focusedStyle
            if (r2 == 0) goto L16
            int r2 = r2.hashCode()
            goto L17
        L16:
            r2 = r1
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            androidx.compose.ui.text.SpanStyle r2 = r3.hoveredStyle
            if (r2 == 0) goto L23
            int r2 = r2.hashCode()
            goto L24
        L23:
            r2 = r1
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            androidx.compose.ui.text.SpanStyle r2 = r3.pressedStyle
            if (r2 == 0) goto L2f
            int r1 = r2.hashCode()
        L2f:
            int r0 = r0 + r1
            return r0
    }
}

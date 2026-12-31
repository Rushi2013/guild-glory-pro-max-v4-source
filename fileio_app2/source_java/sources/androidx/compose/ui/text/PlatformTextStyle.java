package androidx.compose.ui.text;
/* compiled from: AndroidTextStyle.android.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B\u0011\b\u0016\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tB\u000f\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0013\u0010\u0011\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/text/PlatformTextStyle;", "", "spanStyle", "Landroidx/compose/ui/text/PlatformSpanStyle;", "paragraphStyle", "Landroidx/compose/ui/text/PlatformParagraphStyle;", "(Landroidx/compose/ui/text/PlatformSpanStyle;Landroidx/compose/ui/text/PlatformParagraphStyle;)V", "includeFontPadding", "", "(Z)V", "emojiSupportMatch", "Landroidx/compose/ui/text/EmojiSupportMatch;", "(ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getParagraphStyle", "()Landroidx/compose/ui/text/PlatformParagraphStyle;", "getSpanStyle", "()Landroidx/compose/ui/text/PlatformSpanStyle;", "equals", "other", "hashCode", "", "toString", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PlatformTextStyle {
    public static final int $stable = 0;
    private final androidx.compose.ui.text.PlatformParagraphStyle paragraphStyle;
    private final androidx.compose.ui.text.PlatformSpanStyle spanStyle;

    static {
            return
    }

    private PlatformTextStyle(int r3) {
            r2 = this;
            androidx.compose.ui.text.PlatformParagraphStyle r0 = new androidx.compose.ui.text.PlatformParagraphStyle
            r1 = 0
            r0.<init>(r3, r1)
            r2.<init>(r1, r0)
            return
    }

    public /* synthetic */ PlatformTextStyle(int r1, kotlin.jvm.internal.DefaultConstructorMarker r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public PlatformTextStyle(androidx.compose.ui.text.PlatformSpanStyle r1, androidx.compose.ui.text.PlatformParagraphStyle r2) {
            r0 = this;
            r0.<init>()
            r0.spanStyle = r1
            r0.paragraphStyle = r2
            return
    }

    public PlatformTextStyle(boolean r2) {
            r1 = this;
            androidx.compose.ui.text.PlatformParagraphStyle r0 = new androidx.compose.ui.text.PlatformParagraphStyle
            r0.<init>(r2)
            r2 = 0
            r1.<init>(r2, r0)
            return
    }

    public /* synthetic */ PlatformTextStyle(boolean r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.<init>(r1)
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.text.PlatformTextStyle
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.text.PlatformParagraphStyle r1 = r4.paragraphStyle
            androidx.compose.ui.text.PlatformTextStyle r5 = (androidx.compose.ui.text.PlatformTextStyle) r5
            androidx.compose.ui.text.PlatformParagraphStyle r3 = r5.paragraphStyle
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.ui.text.PlatformSpanStyle r1 = r4.spanStyle
            androidx.compose.ui.text.PlatformSpanStyle r5 = r5.spanStyle
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final androidx.compose.ui.text.PlatformParagraphStyle getParagraphStyle() {
            r1 = this;
            androidx.compose.ui.text.PlatformParagraphStyle r0 = r1.paragraphStyle
            return r0
    }

    public final androidx.compose.ui.text.PlatformSpanStyle getSpanStyle() {
            r1 = this;
            androidx.compose.ui.text.PlatformSpanStyle r0 = r1.spanStyle
            return r0
    }

    public int hashCode() {
            r3 = this;
            androidx.compose.ui.text.PlatformSpanStyle r0 = r3.spanStyle
            r1 = 0
            if (r0 == 0) goto La
            int r0 = r0.hashCode()
            goto Lb
        La:
            r0 = r1
        Lb:
            int r0 = r0 * 31
            androidx.compose.ui.text.PlatformParagraphStyle r2 = r3.paragraphStyle
            if (r2 == 0) goto L15
            int r1 = r2.hashCode()
        L15:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PlatformTextStyle(spanStyle="
            r0.<init>(r1)
            androidx.compose.ui.text.PlatformSpanStyle r1 = r2.spanStyle
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", paragraphSyle="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.text.PlatformParagraphStyle r1 = r2.paragraphStyle
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}

package androidx.compose.ui.text;
/* compiled from: AndroidTextStyle.android.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0011\b\u0016\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0016\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007B\u0011\b\u0016\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\bB\u0007\b\u0016¢\u0006\u0002\u0010\tJ\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0000J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0019\u0010\u0005\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0002\u001a\u00020\u00038F¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/text/PlatformParagraphStyle;", "", "includeFontPadding", "", "(Z)V", "emojiSupportMatch", "Landroidx/compose/ui/text/EmojiSupportMatch;", "(IZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "(ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "()V", "getEmojiSupportMatch-_3YsG6Y", "()I", "I", "getIncludeFontPadding$annotations", "getIncludeFontPadding", "()Z", "equals", "other", "hashCode", "", "merge", "toString", "", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PlatformParagraphStyle {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.PlatformParagraphStyle.Companion Companion = null;
    private static final androidx.compose.ui.text.PlatformParagraphStyle Default = null;
    private final int emojiSupportMatch;
    private final boolean includeFontPadding;

    /* compiled from: AndroidTextStyle.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/text/PlatformParagraphStyle$Companion;", "", "()V", "Default", "Landroidx/compose/ui/text/PlatformParagraphStyle;", "getDefault", "()Landroidx/compose/ui/text/PlatformParagraphStyle;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.ui.text.PlatformParagraphStyle getDefault() {
                r1 = this;
                androidx.compose.ui.text.PlatformParagraphStyle r0 = androidx.compose.ui.text.PlatformParagraphStyle.access$getDefault$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.text.PlatformParagraphStyle$Companion r0 = new androidx.compose.ui.text.PlatformParagraphStyle$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.PlatformParagraphStyle.Companion = r0
            androidx.compose.ui.text.PlatformParagraphStyle r0 = new androidx.compose.ui.text.PlatformParagraphStyle
            r0.<init>()
            androidx.compose.ui.text.PlatformParagraphStyle.Default = r0
            return
    }

    public PlatformParagraphStyle() {
            r3 = this;
            androidx.compose.ui.text.EmojiSupportMatch$Companion r0 = androidx.compose.ui.text.EmojiSupportMatch.Companion
            int r0 = r0.m5644getDefault_3YsG6Y()
            r1 = 0
            r2 = 0
            r3.<init>(r0, r1, r2)
            return
    }

    private PlatformParagraphStyle(int r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.includeFontPadding = r0
            r1.emojiSupportMatch = r2
            return
    }

    public /* synthetic */ PlatformParagraphStyle(int r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto La
            androidx.compose.ui.text.EmojiSupportMatch$Companion r1 = androidx.compose.ui.text.EmojiSupportMatch.Companion
            int r1 = r1.m5644getDefault_3YsG6Y()
        La:
            r2 = 0
            r0.<init>(r1, r2)
            return
    }

    public /* synthetic */ PlatformParagraphStyle(int r1, kotlin.jvm.internal.DefaultConstructorMarker r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private PlatformParagraphStyle(int r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.includeFontPadding = r2
            r0.emojiSupportMatch = r1
            return
    }

    public /* synthetic */ PlatformParagraphStyle(int r1, boolean r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r4 = r3 & 1
            if (r4 == 0) goto La
            androidx.compose.ui.text.EmojiSupportMatch$Companion r1 = androidx.compose.ui.text.EmojiSupportMatch.Companion
            int r1 = r1.m5644getDefault_3YsG6Y()
        La:
            r3 = r3 & 2
            if (r3 == 0) goto Lf
            r2 = 0
        Lf:
            r3 = 0
            r0.<init>(r1, r2, r3)
            return
    }

    public /* synthetic */ PlatformParagraphStyle(int r1, boolean r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public PlatformParagraphStyle(boolean r1) {
            r0 = this;
            r0.<init>()
            r0.includeFontPadding = r1
            androidx.compose.ui.text.EmojiSupportMatch$Companion r1 = androidx.compose.ui.text.EmojiSupportMatch.Companion
            int r1 = r1.m5644getDefault_3YsG6Y()
            r0.emojiSupportMatch = r1
            return
    }

    public /* synthetic */ PlatformParagraphStyle(boolean r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.<init>(r1)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.text.PlatformParagraphStyle access$getDefault$cp() {
            androidx.compose.ui.text.PlatformParagraphStyle r0 = androidx.compose.ui.text.PlatformParagraphStyle.Default
            return r0
    }

    public static /* synthetic */ void getIncludeFontPadding$annotations() {
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.text.PlatformParagraphStyle
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            boolean r1 = r4.includeFontPadding
            androidx.compose.ui.text.PlatformParagraphStyle r5 = (androidx.compose.ui.text.PlatformParagraphStyle) r5
            boolean r3 = r5.includeFontPadding
            if (r1 == r3) goto L13
            return r2
        L13:
            int r1 = r4.emojiSupportMatch
            int r5 = r5.emojiSupportMatch
            boolean r5 = androidx.compose.ui.text.EmojiSupportMatch.m5639equalsimpl0(r1, r5)
            if (r5 != 0) goto L1e
            return r2
        L1e:
            return r0
    }

    /* renamed from: getEmojiSupportMatch-_3YsG6Y  reason: not valid java name */
    public final int m5713getEmojiSupportMatch_3YsG6Y() {
            r1 = this;
            int r0 = r1.emojiSupportMatch
            return r0
    }

    public final boolean getIncludeFontPadding() {
            r1 = this;
            boolean r0 = r1.includeFontPadding
            return r0
    }

    public int hashCode() {
            r2 = this;
            boolean r0 = r2.includeFontPadding
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            int r1 = r2.emojiSupportMatch
            int r1 = androidx.compose.ui.text.EmojiSupportMatch.m5640hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    public final androidx.compose.ui.text.PlatformParagraphStyle merge(androidx.compose.ui.text.PlatformParagraphStyle r1) {
            r0 = this;
            if (r1 != 0) goto L3
            return r0
        L3:
            return r1
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PlatformParagraphStyle(includeFontPadding="
            r0.<init>(r1)
            boolean r1 = r2.includeFontPadding
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", emojiSupportMatch="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.emojiSupportMatch
            java.lang.String r1 = androidx.compose.ui.text.EmojiSupportMatch.m5641toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}

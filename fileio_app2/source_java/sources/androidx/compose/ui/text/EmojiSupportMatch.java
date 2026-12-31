package androidx.compose.ui.text;
/* compiled from: EmojiSupportMatch.android.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/text/EmojiSupportMatch;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class EmojiSupportMatch {
    private static final int All = 0;
    public static final androidx.compose.ui.text.EmojiSupportMatch.Companion Companion = null;
    private static final int Default = 0;
    private static final int None = 0;
    private final int value;

    /* compiled from: EmojiSupportMatch.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\f"}, d2 = {"Landroidx/compose/ui/text/EmojiSupportMatch$Companion;", "", "()V", "All", "Landroidx/compose/ui/text/EmojiSupportMatch;", "getAll-_3YsG6Y", "()I", "I", "Default", "getDefault-_3YsG6Y", "None", "getNone-_3YsG6Y", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getAll-_3YsG6Y  reason: not valid java name */
        public final int m5643getAll_3YsG6Y() {
                r1 = this;
                int r0 = androidx.compose.ui.text.EmojiSupportMatch.access$getAll$cp()
                return r0
        }

        /* renamed from: getDefault-_3YsG6Y  reason: not valid java name */
        public final int m5644getDefault_3YsG6Y() {
                r1 = this;
                int r0 = androidx.compose.ui.text.EmojiSupportMatch.access$getDefault$cp()
                return r0
        }

        /* renamed from: getNone-_3YsG6Y  reason: not valid java name */
        public final int m5645getNone_3YsG6Y() {
                r1 = this;
                int r0 = androidx.compose.ui.text.EmojiSupportMatch.access$getNone$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.text.EmojiSupportMatch$Companion r0 = new androidx.compose.ui.text.EmojiSupportMatch$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.EmojiSupportMatch.Companion = r0
            r0 = 0
            int r0 = m5637constructorimpl(r0)
            androidx.compose.ui.text.EmojiSupportMatch.Default = r0
            r0 = 1
            int r0 = m5637constructorimpl(r0)
            androidx.compose.ui.text.EmojiSupportMatch.None = r0
            r0 = 2
            int r0 = m5637constructorimpl(r0)
            androidx.compose.ui.text.EmojiSupportMatch.All = r0
            return
    }

    private /* synthetic */ EmojiSupportMatch(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getAll$cp() {
            int r0 = androidx.compose.ui.text.EmojiSupportMatch.All
            return r0
    }

    public static final /* synthetic */ int access$getDefault$cp() {
            int r0 = androidx.compose.ui.text.EmojiSupportMatch.Default
            return r0
    }

    public static final /* synthetic */ int access$getNone$cp() {
            int r0 = androidx.compose.ui.text.EmojiSupportMatch.None
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.text.EmojiSupportMatch m5636boximpl(int r1) {
            androidx.compose.ui.text.EmojiSupportMatch r0 = new androidx.compose.ui.text.EmojiSupportMatch
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    private static int m5637constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m5638equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.text.EmojiSupportMatch
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.text.EmojiSupportMatch r3 = (androidx.compose.ui.text.EmojiSupportMatch) r3
            int r3 = r3.m5642unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m5639equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m5640hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m5641toStringimpl(int r2) {
            int r0 = androidx.compose.ui.text.EmojiSupportMatch.Default
            if (r2 != r0) goto L7
            java.lang.String r2 = "EmojiSupportMatch.Default"
            goto L2a
        L7:
            int r0 = androidx.compose.ui.text.EmojiSupportMatch.None
            if (r2 != r0) goto Le
            java.lang.String r2 = "EmojiSupportMatch.None"
            goto L2a
        Le:
            int r0 = androidx.compose.ui.text.EmojiSupportMatch.All
            if (r2 != r0) goto L15
            java.lang.String r2 = "EmojiSupportMatch.All"
            goto L2a
        L15:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid(value="
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 41
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
        L2a:
            return r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m5638equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.value
            int r0 = m5640hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m5641toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m5642unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}

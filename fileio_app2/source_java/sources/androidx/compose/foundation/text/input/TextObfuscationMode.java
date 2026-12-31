package androidx.compose.foundation.text.input;
/* compiled from: TextObfuscationMode.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u0005J\u0010\u0010\u000f\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/text/input/TextObfuscationMode;", "", "value", "", "constructor-impl", "(I)I", "getValue", "()I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextObfuscationMode {
    public static final androidx.compose.foundation.text.input.TextObfuscationMode.Companion Companion = null;
    private static final int Hidden = 0;
    private static final int RevealLastTyped = 0;
    private static final int Visible = 0;
    private final int value;

    /* compiled from: TextObfuscationMode.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/text/input/TextObfuscationMode$Companion;", "", "()V", "Hidden", "Landroidx/compose/foundation/text/input/TextObfuscationMode;", "getHidden-vTwcZD0", "()I", "I", "RevealLastTyped", "getRevealLastTyped-vTwcZD0", "Visible", "getVisible-vTwcZD0", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getHidden-vTwcZD0  reason: not valid java name */
        public final int m1129getHiddenvTwcZD0() {
                r1 = this;
                int r0 = androidx.compose.foundation.text.input.TextObfuscationMode.access$getHidden$cp()
                return r0
        }

        /* renamed from: getRevealLastTyped-vTwcZD0  reason: not valid java name */
        public final int m1130getRevealLastTypedvTwcZD0() {
                r1 = this;
                int r0 = androidx.compose.foundation.text.input.TextObfuscationMode.access$getRevealLastTyped$cp()
                return r0
        }

        /* renamed from: getVisible-vTwcZD0  reason: not valid java name */
        public final int m1131getVisiblevTwcZD0() {
                r1 = this;
                int r0 = androidx.compose.foundation.text.input.TextObfuscationMode.access$getVisible$cp()
                return r0
        }
    }

    static {
            androidx.compose.foundation.text.input.TextObfuscationMode$Companion r0 = new androidx.compose.foundation.text.input.TextObfuscationMode$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.text.input.TextObfuscationMode.Companion = r0
            r0 = 0
            int r0 = m1123constructorimpl(r0)
            androidx.compose.foundation.text.input.TextObfuscationMode.Visible = r0
            r0 = 1
            int r0 = m1123constructorimpl(r0)
            androidx.compose.foundation.text.input.TextObfuscationMode.RevealLastTyped = r0
            r0 = 2
            int r0 = m1123constructorimpl(r0)
            androidx.compose.foundation.text.input.TextObfuscationMode.Hidden = r0
            return
    }

    private /* synthetic */ TextObfuscationMode(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getHidden$cp() {
            int r0 = androidx.compose.foundation.text.input.TextObfuscationMode.Hidden
            return r0
    }

    public static final /* synthetic */ int access$getRevealLastTyped$cp() {
            int r0 = androidx.compose.foundation.text.input.TextObfuscationMode.RevealLastTyped
            return r0
    }

    public static final /* synthetic */ int access$getVisible$cp() {
            int r0 = androidx.compose.foundation.text.input.TextObfuscationMode.Visible
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.foundation.text.input.TextObfuscationMode m1122boximpl(int r1) {
            androidx.compose.foundation.text.input.TextObfuscationMode r0 = new androidx.compose.foundation.text.input.TextObfuscationMode
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static int m1123constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m1124equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.foundation.text.input.TextObfuscationMode
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.foundation.text.input.TextObfuscationMode r3 = (androidx.compose.foundation.text.input.TextObfuscationMode) r3
            int r3 = r3.m1128unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m1125equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m1126hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m1127toStringimpl(int r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextObfuscationMode(value="
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 41
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m1124equalsimpl(r0, r2)
            return r2
    }

    public final int getValue() {
            r1 = this;
            int r0 = r1.value
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.value
            int r0 = m1126hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m1127toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m1128unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}

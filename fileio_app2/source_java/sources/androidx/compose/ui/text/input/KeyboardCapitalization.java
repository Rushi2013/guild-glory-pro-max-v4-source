package androidx.compose.ui.text.input;
/* compiled from: KeyboardCapitalization.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/text/input/KeyboardCapitalization;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class KeyboardCapitalization {
    private static final int Characters = 0;
    public static final androidx.compose.ui.text.input.KeyboardCapitalization.Companion Companion = null;
    private static final int None = 0;
    private static final int Sentences = 0;
    private static final int Unspecified = 0;
    private static final int Words = 0;
    private final int value;

    /* compiled from: KeyboardCapitalization.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R$\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\u0007R$\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u0007R$\u0010\u000f\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0010\u0010\u0002\u001a\u0004\b\u0011\u0010\u0007R$\u0010\u0012\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0013\u0010\u0002\u001a\u0004\b\u0014\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/text/input/KeyboardCapitalization$Companion;", "", "()V", "Characters", "Landroidx/compose/ui/text/input/KeyboardCapitalization;", "getCharacters-IUNYP9k$annotations", "getCharacters-IUNYP9k", "()I", "I", "None", "getNone-IUNYP9k$annotations", "getNone-IUNYP9k", "Sentences", "getSentences-IUNYP9k$annotations", "getSentences-IUNYP9k", "Unspecified", "getUnspecified-IUNYP9k$annotations", "getUnspecified-IUNYP9k", "Words", "getWords-IUNYP9k$annotations", "getWords-IUNYP9k", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getCharacters-IUNYP9k$annotations  reason: not valid java name */
        public static /* synthetic */ void m5989getCharactersIUNYP9k$annotations() {
                return
        }

        /* renamed from: getNone-IUNYP9k$annotations  reason: not valid java name */
        public static /* synthetic */ void m5990getNoneIUNYP9k$annotations() {
                return
        }

        /* renamed from: getSentences-IUNYP9k$annotations  reason: not valid java name */
        public static /* synthetic */ void m5991getSentencesIUNYP9k$annotations() {
                return
        }

        /* renamed from: getUnspecified-IUNYP9k$annotations  reason: not valid java name */
        public static /* synthetic */ void m5992getUnspecifiedIUNYP9k$annotations() {
                return
        }

        /* renamed from: getWords-IUNYP9k$annotations  reason: not valid java name */
        public static /* synthetic */ void m5993getWordsIUNYP9k$annotations() {
                return
        }

        /* renamed from: getCharacters-IUNYP9k  reason: not valid java name */
        public final int m5994getCharactersIUNYP9k() {
                r1 = this;
                int r0 = androidx.compose.ui.text.input.KeyboardCapitalization.access$getCharacters$cp()
                return r0
        }

        /* renamed from: getNone-IUNYP9k  reason: not valid java name */
        public final int m5995getNoneIUNYP9k() {
                r1 = this;
                int r0 = androidx.compose.ui.text.input.KeyboardCapitalization.access$getNone$cp()
                return r0
        }

        /* renamed from: getSentences-IUNYP9k  reason: not valid java name */
        public final int m5996getSentencesIUNYP9k() {
                r1 = this;
                int r0 = androidx.compose.ui.text.input.KeyboardCapitalization.access$getSentences$cp()
                return r0
        }

        /* renamed from: getUnspecified-IUNYP9k  reason: not valid java name */
        public final int m5997getUnspecifiedIUNYP9k() {
                r1 = this;
                int r0 = androidx.compose.ui.text.input.KeyboardCapitalization.access$getUnspecified$cp()
                return r0
        }

        /* renamed from: getWords-IUNYP9k  reason: not valid java name */
        public final int m5998getWordsIUNYP9k() {
                r1 = this;
                int r0 = androidx.compose.ui.text.input.KeyboardCapitalization.access$getWords$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.text.input.KeyboardCapitalization$Companion r0 = new androidx.compose.ui.text.input.KeyboardCapitalization$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.input.KeyboardCapitalization.Companion = r0
            r0 = -1
            int r0 = m5983constructorimpl(r0)
            androidx.compose.ui.text.input.KeyboardCapitalization.Unspecified = r0
            r0 = 0
            int r0 = m5983constructorimpl(r0)
            androidx.compose.ui.text.input.KeyboardCapitalization.None = r0
            r0 = 1
            int r0 = m5983constructorimpl(r0)
            androidx.compose.ui.text.input.KeyboardCapitalization.Characters = r0
            r0 = 2
            int r0 = m5983constructorimpl(r0)
            androidx.compose.ui.text.input.KeyboardCapitalization.Words = r0
            r0 = 3
            int r0 = m5983constructorimpl(r0)
            androidx.compose.ui.text.input.KeyboardCapitalization.Sentences = r0
            return
    }

    private /* synthetic */ KeyboardCapitalization(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getCharacters$cp() {
            int r0 = androidx.compose.ui.text.input.KeyboardCapitalization.Characters
            return r0
    }

    public static final /* synthetic */ int access$getNone$cp() {
            int r0 = androidx.compose.ui.text.input.KeyboardCapitalization.None
            return r0
    }

    public static final /* synthetic */ int access$getSentences$cp() {
            int r0 = androidx.compose.ui.text.input.KeyboardCapitalization.Sentences
            return r0
    }

    public static final /* synthetic */ int access$getUnspecified$cp() {
            int r0 = androidx.compose.ui.text.input.KeyboardCapitalization.Unspecified
            return r0
    }

    public static final /* synthetic */ int access$getWords$cp() {
            int r0 = androidx.compose.ui.text.input.KeyboardCapitalization.Words
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.text.input.KeyboardCapitalization m5982boximpl(int r1) {
            androidx.compose.ui.text.input.KeyboardCapitalization r0 = new androidx.compose.ui.text.input.KeyboardCapitalization
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    private static int m5983constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m5984equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.text.input.KeyboardCapitalization
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.text.input.KeyboardCapitalization r3 = (androidx.compose.ui.text.input.KeyboardCapitalization) r3
            int r3 = r3.m5988unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m5985equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m5986hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m5987toStringimpl(int r1) {
            int r0 = androidx.compose.ui.text.input.KeyboardCapitalization.Unspecified
            boolean r0 = m5985equalsimpl0(r1, r0)
            if (r0 == 0) goto Lb
            java.lang.String r1 = "Unspecified"
            goto L39
        Lb:
            int r0 = androidx.compose.ui.text.input.KeyboardCapitalization.None
            boolean r0 = m5985equalsimpl0(r1, r0)
            if (r0 == 0) goto L16
            java.lang.String r1 = "None"
            goto L39
        L16:
            int r0 = androidx.compose.ui.text.input.KeyboardCapitalization.Characters
            boolean r0 = m5985equalsimpl0(r1, r0)
            if (r0 == 0) goto L21
            java.lang.String r1 = "Characters"
            goto L39
        L21:
            int r0 = androidx.compose.ui.text.input.KeyboardCapitalization.Words
            boolean r0 = m5985equalsimpl0(r1, r0)
            if (r0 == 0) goto L2c
            java.lang.String r1 = "Words"
            goto L39
        L2c:
            int r0 = androidx.compose.ui.text.input.KeyboardCapitalization.Sentences
            boolean r1 = m5985equalsimpl0(r1, r0)
            if (r1 == 0) goto L37
            java.lang.String r1 = "Sentences"
            goto L39
        L37:
            java.lang.String r1 = "Invalid"
        L39:
            return r1
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m5984equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.value
            int r0 = m5986hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m5987toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m5988unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}

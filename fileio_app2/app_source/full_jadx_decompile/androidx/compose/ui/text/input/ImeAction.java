package androidx.compose.ui.text.input;
/* compiled from: ImeAction.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/text/input/ImeAction;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ImeAction {
    public static final androidx.compose.ui.text.input.ImeAction.Companion Companion = null;
    private static final int Default = 0;
    private static final int Done = 0;
    private static final int Go = 0;
    private static final int Next = 0;
    private static final int None = 0;
    private static final int Previous = 0;
    private static final int Search = 0;
    private static final int Send = 0;
    private static final int Unspecified = 0;
    private final int value;

    /* compiled from: ImeAction.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R$\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\u0007R$\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u0007R$\u0010\u000f\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0010\u0010\u0002\u001a\u0004\b\u0011\u0010\u0007R$\u0010\u0012\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0013\u0010\u0002\u001a\u0004\b\u0014\u0010\u0007R$\u0010\u0015\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0016\u0010\u0002\u001a\u0004\b\u0017\u0010\u0007R$\u0010\u0018\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0019\u0010\u0002\u001a\u0004\b\u001a\u0010\u0007R$\u0010\u001b\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u001c\u0010\u0002\u001a\u0004\b\u001d\u0010\u0007R$\u0010\u001e\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u001f\u0010\u0002\u001a\u0004\b \u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006!"}, d2 = {"Landroidx/compose/ui/text/input/ImeAction$Companion;", "", "()V", "Default", "Landroidx/compose/ui/text/input/ImeAction;", "getDefault-eUduSuo$annotations", "getDefault-eUduSuo", "()I", "I", "Done", "getDone-eUduSuo$annotations", "getDone-eUduSuo", "Go", "getGo-eUduSuo$annotations", "getGo-eUduSuo", "Next", "getNext-eUduSuo$annotations", "getNext-eUduSuo", "None", "getNone-eUduSuo$annotations", "getNone-eUduSuo", "Previous", "getPrevious-eUduSuo$annotations", "getPrevious-eUduSuo", "Search", "getSearch-eUduSuo$annotations", "getSearch-eUduSuo", "Send", "getSend-eUduSuo$annotations", "getSend-eUduSuo", "Unspecified", "getUnspecified-eUduSuo$annotations", "getUnspecified-eUduSuo", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getDefault-eUduSuo$annotations  reason: not valid java name */
        public static /* synthetic */ void m5953getDefaulteUduSuo$annotations() {
                return
        }

        /* renamed from: getDone-eUduSuo$annotations  reason: not valid java name */
        public static /* synthetic */ void m5954getDoneeUduSuo$annotations() {
                return
        }

        /* renamed from: getGo-eUduSuo$annotations  reason: not valid java name */
        public static /* synthetic */ void m5955getGoeUduSuo$annotations() {
                return
        }

        /* renamed from: getNext-eUduSuo$annotations  reason: not valid java name */
        public static /* synthetic */ void m5956getNexteUduSuo$annotations() {
                return
        }

        /* renamed from: getNone-eUduSuo$annotations  reason: not valid java name */
        public static /* synthetic */ void m5957getNoneeUduSuo$annotations() {
                return
        }

        /* renamed from: getPrevious-eUduSuo$annotations  reason: not valid java name */
        public static /* synthetic */ void m5958getPreviouseUduSuo$annotations() {
                return
        }

        /* renamed from: getSearch-eUduSuo$annotations  reason: not valid java name */
        public static /* synthetic */ void m5959getSearcheUduSuo$annotations() {
                return
        }

        /* renamed from: getSend-eUduSuo$annotations  reason: not valid java name */
        public static /* synthetic */ void m5960getSendeUduSuo$annotations() {
                return
        }

        /* renamed from: getUnspecified-eUduSuo$annotations  reason: not valid java name */
        public static /* synthetic */ void m5961getUnspecifiedeUduSuo$annotations() {
                return
        }

        /* renamed from: getDefault-eUduSuo  reason: not valid java name */
        public final int m5962getDefaulteUduSuo() {
                r1 = this;
                int r0 = androidx.compose.ui.text.input.ImeAction.access$getDefault$cp()
                return r0
        }

        /* renamed from: getDone-eUduSuo  reason: not valid java name */
        public final int m5963getDoneeUduSuo() {
                r1 = this;
                int r0 = androidx.compose.ui.text.input.ImeAction.access$getDone$cp()
                return r0
        }

        /* renamed from: getGo-eUduSuo  reason: not valid java name */
        public final int m5964getGoeUduSuo() {
                r1 = this;
                int r0 = androidx.compose.ui.text.input.ImeAction.access$getGo$cp()
                return r0
        }

        /* renamed from: getNext-eUduSuo  reason: not valid java name */
        public final int m5965getNexteUduSuo() {
                r1 = this;
                int r0 = androidx.compose.ui.text.input.ImeAction.access$getNext$cp()
                return r0
        }

        /* renamed from: getNone-eUduSuo  reason: not valid java name */
        public final int m5966getNoneeUduSuo() {
                r1 = this;
                int r0 = androidx.compose.ui.text.input.ImeAction.access$getNone$cp()
                return r0
        }

        /* renamed from: getPrevious-eUduSuo  reason: not valid java name */
        public final int m5967getPreviouseUduSuo() {
                r1 = this;
                int r0 = androidx.compose.ui.text.input.ImeAction.access$getPrevious$cp()
                return r0
        }

        /* renamed from: getSearch-eUduSuo  reason: not valid java name */
        public final int m5968getSearcheUduSuo() {
                r1 = this;
                int r0 = androidx.compose.ui.text.input.ImeAction.access$getSearch$cp()
                return r0
        }

        /* renamed from: getSend-eUduSuo  reason: not valid java name */
        public final int m5969getSendeUduSuo() {
                r1 = this;
                int r0 = androidx.compose.ui.text.input.ImeAction.access$getSend$cp()
                return r0
        }

        /* renamed from: getUnspecified-eUduSuo  reason: not valid java name */
        public final int m5970getUnspecifiedeUduSuo() {
                r1 = this;
                int r0 = androidx.compose.ui.text.input.ImeAction.access$getUnspecified$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.text.input.ImeAction$Companion r0 = new androidx.compose.ui.text.input.ImeAction$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.input.ImeAction.Companion = r0
            r0 = -1
            int r0 = m5947constructorimpl(r0)
            androidx.compose.ui.text.input.ImeAction.Unspecified = r0
            r0 = 1
            int r0 = m5947constructorimpl(r0)
            androidx.compose.ui.text.input.ImeAction.Default = r0
            r0 = 0
            int r0 = m5947constructorimpl(r0)
            androidx.compose.ui.text.input.ImeAction.None = r0
            r0 = 2
            int r0 = m5947constructorimpl(r0)
            androidx.compose.ui.text.input.ImeAction.Go = r0
            r0 = 3
            int r0 = m5947constructorimpl(r0)
            androidx.compose.ui.text.input.ImeAction.Search = r0
            r0 = 4
            int r0 = m5947constructorimpl(r0)
            androidx.compose.ui.text.input.ImeAction.Send = r0
            r0 = 5
            int r0 = m5947constructorimpl(r0)
            androidx.compose.ui.text.input.ImeAction.Previous = r0
            r0 = 6
            int r0 = m5947constructorimpl(r0)
            androidx.compose.ui.text.input.ImeAction.Next = r0
            r0 = 7
            int r0 = m5947constructorimpl(r0)
            androidx.compose.ui.text.input.ImeAction.Done = r0
            return
    }

    private /* synthetic */ ImeAction(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getDefault$cp() {
            int r0 = androidx.compose.ui.text.input.ImeAction.Default
            return r0
    }

    public static final /* synthetic */ int access$getDone$cp() {
            int r0 = androidx.compose.ui.text.input.ImeAction.Done
            return r0
    }

    public static final /* synthetic */ int access$getGo$cp() {
            int r0 = androidx.compose.ui.text.input.ImeAction.Go
            return r0
    }

    public static final /* synthetic */ int access$getNext$cp() {
            int r0 = androidx.compose.ui.text.input.ImeAction.Next
            return r0
    }

    public static final /* synthetic */ int access$getNone$cp() {
            int r0 = androidx.compose.ui.text.input.ImeAction.None
            return r0
    }

    public static final /* synthetic */ int access$getPrevious$cp() {
            int r0 = androidx.compose.ui.text.input.ImeAction.Previous
            return r0
    }

    public static final /* synthetic */ int access$getSearch$cp() {
            int r0 = androidx.compose.ui.text.input.ImeAction.Search
            return r0
    }

    public static final /* synthetic */ int access$getSend$cp() {
            int r0 = androidx.compose.ui.text.input.ImeAction.Send
            return r0
    }

    public static final /* synthetic */ int access$getUnspecified$cp() {
            int r0 = androidx.compose.ui.text.input.ImeAction.Unspecified
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.text.input.ImeAction m5946boximpl(int r1) {
            androidx.compose.ui.text.input.ImeAction r0 = new androidx.compose.ui.text.input.ImeAction
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    private static int m5947constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m5948equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.text.input.ImeAction
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.text.input.ImeAction r3 = (androidx.compose.ui.text.input.ImeAction) r3
            int r3 = r3.m5952unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m5949equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m5950hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m5951toStringimpl(int r1) {
            int r0 = androidx.compose.ui.text.input.ImeAction.Unspecified
            boolean r0 = m5949equalsimpl0(r1, r0)
            if (r0 == 0) goto Lb
            java.lang.String r1 = "Unspecified"
            goto L65
        Lb:
            int r0 = androidx.compose.ui.text.input.ImeAction.None
            boolean r0 = m5949equalsimpl0(r1, r0)
            if (r0 == 0) goto L16
            java.lang.String r1 = "None"
            goto L65
        L16:
            int r0 = androidx.compose.ui.text.input.ImeAction.Default
            boolean r0 = m5949equalsimpl0(r1, r0)
            if (r0 == 0) goto L21
            java.lang.String r1 = "Default"
            goto L65
        L21:
            int r0 = androidx.compose.ui.text.input.ImeAction.Go
            boolean r0 = m5949equalsimpl0(r1, r0)
            if (r0 == 0) goto L2c
            java.lang.String r1 = "Go"
            goto L65
        L2c:
            int r0 = androidx.compose.ui.text.input.ImeAction.Search
            boolean r0 = m5949equalsimpl0(r1, r0)
            if (r0 == 0) goto L37
            java.lang.String r1 = "Search"
            goto L65
        L37:
            int r0 = androidx.compose.ui.text.input.ImeAction.Send
            boolean r0 = m5949equalsimpl0(r1, r0)
            if (r0 == 0) goto L42
            java.lang.String r1 = "Send"
            goto L65
        L42:
            int r0 = androidx.compose.ui.text.input.ImeAction.Previous
            boolean r0 = m5949equalsimpl0(r1, r0)
            if (r0 == 0) goto L4d
            java.lang.String r1 = "Previous"
            goto L65
        L4d:
            int r0 = androidx.compose.ui.text.input.ImeAction.Next
            boolean r0 = m5949equalsimpl0(r1, r0)
            if (r0 == 0) goto L58
            java.lang.String r1 = "Next"
            goto L65
        L58:
            int r0 = androidx.compose.ui.text.input.ImeAction.Done
            boolean r1 = m5949equalsimpl0(r1, r0)
            if (r1 == 0) goto L63
            java.lang.String r1 = "Done"
            goto L65
        L63:
            java.lang.String r1 = "Invalid"
        L65:
            return r1
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m5948equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.value
            int r0 = m5950hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m5951toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m5952unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}

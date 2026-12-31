package androidx.compose.ui.autofill;
/* compiled from: ContentDataType.android.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0081@\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u0005J\u0010\u0010\u000f\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/autofill/ContentDataType;", "", "dataType", "", "constructor-impl", "(I)I", "getDataType", "()I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ContentDataType {
    public static final androidx.compose.ui.autofill.ContentDataType.Companion Companion = null;
    private static final int Date = 0;
    private static final int List = 0;
    private static final int None = 0;
    private static final int Text = 0;
    private static final int Toggle = 0;
    private final int dataType;

    /* compiled from: ContentDataType.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001d\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0012H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0019\u0010\f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006R\u0019\u0010\u000e\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000f\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/autofill/ContentDataType$Companion;", "", "()V", "Date", "Landroidx/compose/ui/autofill/ContentDataType;", "getDate-A48pgw8", "()I", "I", "List", "getList-A48pgw8", "None", "getNone-A48pgw8", "Text", "getText-A48pgw8", "Toggle", "getToggle-A48pgw8", "from", "value", "", "from-LGGHU18$ui_release", "(I)I", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: from-LGGHU18$ui_release  reason: not valid java name */
        public final int m3464fromLGGHU18$ui_release(int r4) {
                r3 = this;
                if (r4 == 0) goto L37
                r0 = 1
                if (r4 == r0) goto L32
                r0 = 2
                if (r4 == r0) goto L2d
                r0 = 3
                if (r4 == r0) goto L28
                r0 = 4
                if (r4 != r0) goto L13
                int r4 = r3.m3465getDateA48pgw8()
                goto L3b
            L13:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Invalid autofill type value: "
                r1.<init>(r2)
                java.lang.StringBuilder r4 = r1.append(r4)
                java.lang.String r4 = r4.toString()
                r0.<init>(r4)
                throw r0
            L28:
                int r4 = r3.m3466getListA48pgw8()
                goto L3b
            L2d:
                int r4 = r3.m3469getToggleA48pgw8()
                goto L3b
            L32:
                int r4 = r3.m3468getTextA48pgw8()
                goto L3b
            L37:
                int r4 = r3.m3467getNoneA48pgw8()
            L3b:
                return r4
        }

        /* renamed from: getDate-A48pgw8  reason: not valid java name */
        public final int m3465getDateA48pgw8() {
                r1 = this;
                int r0 = androidx.compose.ui.autofill.ContentDataType.access$getDate$cp()
                return r0
        }

        /* renamed from: getList-A48pgw8  reason: not valid java name */
        public final int m3466getListA48pgw8() {
                r1 = this;
                int r0 = androidx.compose.ui.autofill.ContentDataType.access$getList$cp()
                return r0
        }

        /* renamed from: getNone-A48pgw8  reason: not valid java name */
        public final int m3467getNoneA48pgw8() {
                r1 = this;
                int r0 = androidx.compose.ui.autofill.ContentDataType.access$getNone$cp()
                return r0
        }

        /* renamed from: getText-A48pgw8  reason: not valid java name */
        public final int m3468getTextA48pgw8() {
                r1 = this;
                int r0 = androidx.compose.ui.autofill.ContentDataType.access$getText$cp()
                return r0
        }

        /* renamed from: getToggle-A48pgw8  reason: not valid java name */
        public final int m3469getToggleA48pgw8() {
                r1 = this;
                int r0 = androidx.compose.ui.autofill.ContentDataType.access$getToggle$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.autofill.ContentDataType$Companion r0 = new androidx.compose.ui.autofill.ContentDataType$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentDataType.Companion = r0
            r0 = 1
            int r0 = m3458constructorimpl(r0)
            androidx.compose.ui.autofill.ContentDataType.Text = r0
            r0 = 3
            int r0 = m3458constructorimpl(r0)
            androidx.compose.ui.autofill.ContentDataType.List = r0
            r0 = 4
            int r0 = m3458constructorimpl(r0)
            androidx.compose.ui.autofill.ContentDataType.Date = r0
            r0 = 2
            int r0 = m3458constructorimpl(r0)
            androidx.compose.ui.autofill.ContentDataType.Toggle = r0
            r0 = 0
            int r0 = m3458constructorimpl(r0)
            androidx.compose.ui.autofill.ContentDataType.None = r0
            return
    }

    private /* synthetic */ ContentDataType(int r1) {
            r0 = this;
            r0.<init>()
            r0.dataType = r1
            return
    }

    public static final /* synthetic */ int access$getDate$cp() {
            int r0 = androidx.compose.ui.autofill.ContentDataType.Date
            return r0
    }

    public static final /* synthetic */ int access$getList$cp() {
            int r0 = androidx.compose.ui.autofill.ContentDataType.List
            return r0
    }

    public static final /* synthetic */ int access$getNone$cp() {
            int r0 = androidx.compose.ui.autofill.ContentDataType.None
            return r0
    }

    public static final /* synthetic */ int access$getText$cp() {
            int r0 = androidx.compose.ui.autofill.ContentDataType.Text
            return r0
    }

    public static final /* synthetic */ int access$getToggle$cp() {
            int r0 = androidx.compose.ui.autofill.ContentDataType.Toggle
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.autofill.ContentDataType m3457boximpl(int r1) {
            androidx.compose.ui.autofill.ContentDataType r0 = new androidx.compose.ui.autofill.ContentDataType
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static int m3458constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m3459equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.autofill.ContentDataType
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.autofill.ContentDataType r3 = (androidx.compose.ui.autofill.ContentDataType) r3
            int r3 = r3.m3463unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m3460equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m3461hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m3462toStringimpl(int r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ContentDataType(dataType="
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 41
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.dataType
            boolean r2 = m3459equalsimpl(r0, r2)
            return r2
    }

    public final int getDataType() {
            r1 = this;
            int r0 = r1.dataType
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.dataType
            int r0 = m3461hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.dataType
            java.lang.String r0 = m3462toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m3463unboximpl() {
            r1 = this;
            int r0 = r1.dataType
            return r0
    }
}

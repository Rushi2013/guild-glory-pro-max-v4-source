package androidx.compose.ui.text.input;
/* compiled from: KeyboardType.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/text/input/KeyboardType;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class KeyboardType {
    private static final int Ascii = 0;
    public static final androidx.compose.ui.text.input.KeyboardType.Companion Companion = null;
    private static final int Decimal = 0;
    private static final int Email = 0;
    private static final int Number = 0;
    private static final int NumberPassword = 0;
    private static final int Password = 0;
    private static final int Phone = 0;
    private static final int Text = 0;
    private static final int Unspecified = 0;
    private static final int Uri = 0;
    private final int value;

    /* compiled from: KeyboardType.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R$\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\u0007R$\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u0007R$\u0010\u000f\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0010\u0010\u0002\u001a\u0004\b\u0011\u0010\u0007R$\u0010\u0012\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0013\u0010\u0002\u001a\u0004\b\u0014\u0010\u0007R$\u0010\u0015\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0016\u0010\u0002\u001a\u0004\b\u0017\u0010\u0007R$\u0010\u0018\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0019\u0010\u0002\u001a\u0004\b\u001a\u0010\u0007R$\u0010\u001b\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u001c\u0010\u0002\u001a\u0004\b\u001d\u0010\u0007R$\u0010\u001e\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u001f\u0010\u0002\u001a\u0004\b \u0010\u0007R$\u0010!\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\"\u0010\u0002\u001a\u0004\b#\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006$"}, d2 = {"Landroidx/compose/ui/text/input/KeyboardType$Companion;", "", "()V", "Ascii", "Landroidx/compose/ui/text/input/KeyboardType;", "getAscii-PjHm6EE$annotations", "getAscii-PjHm6EE", "()I", "I", "Decimal", "getDecimal-PjHm6EE$annotations", "getDecimal-PjHm6EE", "Email", "getEmail-PjHm6EE$annotations", "getEmail-PjHm6EE", "Number", "getNumber-PjHm6EE$annotations", "getNumber-PjHm6EE", "NumberPassword", "getNumberPassword-PjHm6EE$annotations", "getNumberPassword-PjHm6EE", "Password", "getPassword-PjHm6EE$annotations", "getPassword-PjHm6EE", "Phone", "getPhone-PjHm6EE$annotations", "getPhone-PjHm6EE", "Text", "getText-PjHm6EE$annotations", "getText-PjHm6EE", "Unspecified", "getUnspecified-PjHm6EE$annotations", "getUnspecified-PjHm6EE", "Uri", "getUri-PjHm6EE$annotations", "getUri-PjHm6EE", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getAscii-PjHm6EE$annotations  reason: not valid java name */
        public static /* synthetic */ void m6006getAsciiPjHm6EE$annotations() {
                return
        }

        /* renamed from: getDecimal-PjHm6EE$annotations  reason: not valid java name */
        public static /* synthetic */ void m6007getDecimalPjHm6EE$annotations() {
                return
        }

        /* renamed from: getEmail-PjHm6EE$annotations  reason: not valid java name */
        public static /* synthetic */ void m6008getEmailPjHm6EE$annotations() {
                return
        }

        /* renamed from: getNumber-PjHm6EE$annotations  reason: not valid java name */
        public static /* synthetic */ void m6009getNumberPjHm6EE$annotations() {
                return
        }

        /* renamed from: getNumberPassword-PjHm6EE$annotations  reason: not valid java name */
        public static /* synthetic */ void m6010getNumberPasswordPjHm6EE$annotations() {
                return
        }

        /* renamed from: getPassword-PjHm6EE$annotations  reason: not valid java name */
        public static /* synthetic */ void m6011getPasswordPjHm6EE$annotations() {
                return
        }

        /* renamed from: getPhone-PjHm6EE$annotations  reason: not valid java name */
        public static /* synthetic */ void m6012getPhonePjHm6EE$annotations() {
                return
        }

        /* renamed from: getText-PjHm6EE$annotations  reason: not valid java name */
        public static /* synthetic */ void m6013getTextPjHm6EE$annotations() {
                return
        }

        /* renamed from: getUnspecified-PjHm6EE$annotations  reason: not valid java name */
        public static /* synthetic */ void m6014getUnspecifiedPjHm6EE$annotations() {
                return
        }

        /* renamed from: getUri-PjHm6EE$annotations  reason: not valid java name */
        public static /* synthetic */ void m6015getUriPjHm6EE$annotations() {
                return
        }

        /* renamed from: getAscii-PjHm6EE  reason: not valid java name */
        public final int m6016getAsciiPjHm6EE() {
                r1 = this;
                int r0 = androidx.compose.ui.text.input.KeyboardType.access$getAscii$cp()
                return r0
        }

        /* renamed from: getDecimal-PjHm6EE  reason: not valid java name */
        public final int m6017getDecimalPjHm6EE() {
                r1 = this;
                int r0 = androidx.compose.ui.text.input.KeyboardType.access$getDecimal$cp()
                return r0
        }

        /* renamed from: getEmail-PjHm6EE  reason: not valid java name */
        public final int m6018getEmailPjHm6EE() {
                r1 = this;
                int r0 = androidx.compose.ui.text.input.KeyboardType.access$getEmail$cp()
                return r0
        }

        /* renamed from: getNumber-PjHm6EE  reason: not valid java name */
        public final int m6019getNumberPjHm6EE() {
                r1 = this;
                int r0 = androidx.compose.ui.text.input.KeyboardType.access$getNumber$cp()
                return r0
        }

        /* renamed from: getNumberPassword-PjHm6EE  reason: not valid java name */
        public final int m6020getNumberPasswordPjHm6EE() {
                r1 = this;
                int r0 = androidx.compose.ui.text.input.KeyboardType.access$getNumberPassword$cp()
                return r0
        }

        /* renamed from: getPassword-PjHm6EE  reason: not valid java name */
        public final int m6021getPasswordPjHm6EE() {
                r1 = this;
                int r0 = androidx.compose.ui.text.input.KeyboardType.access$getPassword$cp()
                return r0
        }

        /* renamed from: getPhone-PjHm6EE  reason: not valid java name */
        public final int m6022getPhonePjHm6EE() {
                r1 = this;
                int r0 = androidx.compose.ui.text.input.KeyboardType.access$getPhone$cp()
                return r0
        }

        /* renamed from: getText-PjHm6EE  reason: not valid java name */
        public final int m6023getTextPjHm6EE() {
                r1 = this;
                int r0 = androidx.compose.ui.text.input.KeyboardType.access$getText$cp()
                return r0
        }

        /* renamed from: getUnspecified-PjHm6EE  reason: not valid java name */
        public final int m6024getUnspecifiedPjHm6EE() {
                r1 = this;
                int r0 = androidx.compose.ui.text.input.KeyboardType.access$getUnspecified$cp()
                return r0
        }

        /* renamed from: getUri-PjHm6EE  reason: not valid java name */
        public final int m6025getUriPjHm6EE() {
                r1 = this;
                int r0 = androidx.compose.ui.text.input.KeyboardType.access$getUri$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.text.input.KeyboardType$Companion r0 = new androidx.compose.ui.text.input.KeyboardType$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.input.KeyboardType.Companion = r0
            r0 = 0
            int r0 = m6000constructorimpl(r0)
            androidx.compose.ui.text.input.KeyboardType.Unspecified = r0
            r0 = 1
            int r0 = m6000constructorimpl(r0)
            androidx.compose.ui.text.input.KeyboardType.Text = r0
            r0 = 2
            int r0 = m6000constructorimpl(r0)
            androidx.compose.ui.text.input.KeyboardType.Ascii = r0
            r0 = 3
            int r0 = m6000constructorimpl(r0)
            androidx.compose.ui.text.input.KeyboardType.Number = r0
            r0 = 4
            int r0 = m6000constructorimpl(r0)
            androidx.compose.ui.text.input.KeyboardType.Phone = r0
            r0 = 5
            int r0 = m6000constructorimpl(r0)
            androidx.compose.ui.text.input.KeyboardType.Uri = r0
            r0 = 6
            int r0 = m6000constructorimpl(r0)
            androidx.compose.ui.text.input.KeyboardType.Email = r0
            r0 = 7
            int r0 = m6000constructorimpl(r0)
            androidx.compose.ui.text.input.KeyboardType.Password = r0
            r0 = 8
            int r0 = m6000constructorimpl(r0)
            androidx.compose.ui.text.input.KeyboardType.NumberPassword = r0
            r0 = 9
            int r0 = m6000constructorimpl(r0)
            androidx.compose.ui.text.input.KeyboardType.Decimal = r0
            return
    }

    private /* synthetic */ KeyboardType(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getAscii$cp() {
            int r0 = androidx.compose.ui.text.input.KeyboardType.Ascii
            return r0
    }

    public static final /* synthetic */ int access$getDecimal$cp() {
            int r0 = androidx.compose.ui.text.input.KeyboardType.Decimal
            return r0
    }

    public static final /* synthetic */ int access$getEmail$cp() {
            int r0 = androidx.compose.ui.text.input.KeyboardType.Email
            return r0
    }

    public static final /* synthetic */ int access$getNumber$cp() {
            int r0 = androidx.compose.ui.text.input.KeyboardType.Number
            return r0
    }

    public static final /* synthetic */ int access$getNumberPassword$cp() {
            int r0 = androidx.compose.ui.text.input.KeyboardType.NumberPassword
            return r0
    }

    public static final /* synthetic */ int access$getPassword$cp() {
            int r0 = androidx.compose.ui.text.input.KeyboardType.Password
            return r0
    }

    public static final /* synthetic */ int access$getPhone$cp() {
            int r0 = androidx.compose.ui.text.input.KeyboardType.Phone
            return r0
    }

    public static final /* synthetic */ int access$getText$cp() {
            int r0 = androidx.compose.ui.text.input.KeyboardType.Text
            return r0
    }

    public static final /* synthetic */ int access$getUnspecified$cp() {
            int r0 = androidx.compose.ui.text.input.KeyboardType.Unspecified
            return r0
    }

    public static final /* synthetic */ int access$getUri$cp() {
            int r0 = androidx.compose.ui.text.input.KeyboardType.Uri
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.text.input.KeyboardType m5999boximpl(int r1) {
            androidx.compose.ui.text.input.KeyboardType r0 = new androidx.compose.ui.text.input.KeyboardType
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    private static int m6000constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m6001equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.text.input.KeyboardType
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.text.input.KeyboardType r3 = (androidx.compose.ui.text.input.KeyboardType) r3
            int r3 = r3.m6005unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m6002equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m6003hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m6004toStringimpl(int r1) {
            int r0 = androidx.compose.ui.text.input.KeyboardType.Unspecified
            boolean r0 = m6002equalsimpl0(r1, r0)
            if (r0 == 0) goto Lc
            java.lang.String r1 = "Unspecified"
            goto L71
        Lc:
            int r0 = androidx.compose.ui.text.input.KeyboardType.Text
            boolean r0 = m6002equalsimpl0(r1, r0)
            if (r0 == 0) goto L17
            java.lang.String r1 = "Text"
            goto L71
        L17:
            int r0 = androidx.compose.ui.text.input.KeyboardType.Ascii
            boolean r0 = m6002equalsimpl0(r1, r0)
            if (r0 == 0) goto L22
            java.lang.String r1 = "Ascii"
            goto L71
        L22:
            int r0 = androidx.compose.ui.text.input.KeyboardType.Number
            boolean r0 = m6002equalsimpl0(r1, r0)
            if (r0 == 0) goto L2d
            java.lang.String r1 = "Number"
            goto L71
        L2d:
            int r0 = androidx.compose.ui.text.input.KeyboardType.Phone
            boolean r0 = m6002equalsimpl0(r1, r0)
            if (r0 == 0) goto L38
            java.lang.String r1 = "Phone"
            goto L71
        L38:
            int r0 = androidx.compose.ui.text.input.KeyboardType.Uri
            boolean r0 = m6002equalsimpl0(r1, r0)
            if (r0 == 0) goto L43
            java.lang.String r1 = "Uri"
            goto L71
        L43:
            int r0 = androidx.compose.ui.text.input.KeyboardType.Email
            boolean r0 = m6002equalsimpl0(r1, r0)
            if (r0 == 0) goto L4e
            java.lang.String r1 = "Email"
            goto L71
        L4e:
            int r0 = androidx.compose.ui.text.input.KeyboardType.Password
            boolean r0 = m6002equalsimpl0(r1, r0)
            if (r0 == 0) goto L59
            java.lang.String r1 = "Password"
            goto L71
        L59:
            int r0 = androidx.compose.ui.text.input.KeyboardType.NumberPassword
            boolean r0 = m6002equalsimpl0(r1, r0)
            if (r0 == 0) goto L64
            java.lang.String r1 = "NumberPassword"
            goto L71
        L64:
            int r0 = androidx.compose.ui.text.input.KeyboardType.Decimal
            boolean r1 = m6002equalsimpl0(r1, r0)
            if (r1 == 0) goto L6f
            java.lang.String r1 = "Decimal"
            goto L71
        L6f:
            java.lang.String r1 = "Invalid"
        L71:
            return r1
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m6001equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.value
            int r0 = m6003hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m6004toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m6005unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}

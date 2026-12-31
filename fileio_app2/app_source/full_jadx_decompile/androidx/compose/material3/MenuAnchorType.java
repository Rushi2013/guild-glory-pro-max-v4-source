package androidx.compose.material3;
/* compiled from: ExposedDropdownMenu.android.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/material3/MenuAnchorType;", "", "name", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "equals", "", "other", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", "toString", "toString-impl", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MenuAnchorType {
    public static final androidx.compose.material3.MenuAnchorType.Companion Companion = null;
    private static final java.lang.String PrimaryEditable = null;
    private static final java.lang.String PrimaryNotEditable = null;
    private static final java.lang.String SecondaryEditable = null;
    private final java.lang.String name;

    /* compiled from: ExposedDropdownMenu.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\f"}, d2 = {"Landroidx/compose/material3/MenuAnchorType$Companion;", "", "()V", "PrimaryEditable", "Landroidx/compose/material3/MenuAnchorType;", "getPrimaryEditable-Mg6Rgbw", "()Ljava/lang/String;", "Ljava/lang/String;", "PrimaryNotEditable", "getPrimaryNotEditable-Mg6Rgbw", "SecondaryEditable", "getSecondaryEditable-Mg6Rgbw", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getPrimaryEditable-Mg6Rgbw  reason: not valid java name */
        public final java.lang.String m1904getPrimaryEditableMg6Rgbw() {
                r1 = this;
                java.lang.String r0 = androidx.compose.material3.MenuAnchorType.access$getPrimaryEditable$cp()
                return r0
        }

        /* renamed from: getPrimaryNotEditable-Mg6Rgbw  reason: not valid java name */
        public final java.lang.String m1905getPrimaryNotEditableMg6Rgbw() {
                r1 = this;
                java.lang.String r0 = androidx.compose.material3.MenuAnchorType.access$getPrimaryNotEditable$cp()
                return r0
        }

        /* renamed from: getSecondaryEditable-Mg6Rgbw  reason: not valid java name */
        public final java.lang.String m1906getSecondaryEditableMg6Rgbw() {
                r1 = this;
                java.lang.String r0 = androidx.compose.material3.MenuAnchorType.access$getSecondaryEditable$cp()
                return r0
        }
    }

    static {
            androidx.compose.material3.MenuAnchorType$Companion r0 = new androidx.compose.material3.MenuAnchorType$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.material3.MenuAnchorType.Companion = r0
            java.lang.String r0 = "PrimaryNotEditable"
            java.lang.String r0 = m1898constructorimpl(r0)
            androidx.compose.material3.MenuAnchorType.PrimaryNotEditable = r0
            java.lang.String r0 = "PrimaryEditable"
            java.lang.String r0 = m1898constructorimpl(r0)
            androidx.compose.material3.MenuAnchorType.PrimaryEditable = r0
            java.lang.String r0 = "SecondaryEditable"
            java.lang.String r0 = m1898constructorimpl(r0)
            androidx.compose.material3.MenuAnchorType.SecondaryEditable = r0
            return
    }

    private /* synthetic */ MenuAnchorType(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.name = r1
            return
    }

    public static final /* synthetic */ java.lang.String access$getPrimaryEditable$cp() {
            java.lang.String r0 = androidx.compose.material3.MenuAnchorType.PrimaryEditable
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getPrimaryNotEditable$cp() {
            java.lang.String r0 = androidx.compose.material3.MenuAnchorType.PrimaryNotEditable
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getSecondaryEditable$cp() {
            java.lang.String r0 = androidx.compose.material3.MenuAnchorType.SecondaryEditable
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.material3.MenuAnchorType m1897boximpl(java.lang.String r1) {
            androidx.compose.material3.MenuAnchorType r0 = new androidx.compose.material3.MenuAnchorType
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    private static java.lang.String m1898constructorimpl(java.lang.String r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m1899equalsimpl(java.lang.String r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.material3.MenuAnchorType
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.material3.MenuAnchorType r3 = (androidx.compose.material3.MenuAnchorType) r3
            java.lang.String r3 = r3.m1903unboximpl()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L13
            return r1
        L13:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m1900equalsimpl0(java.lang.String r0, java.lang.String r1) {
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m1901hashCodeimpl(java.lang.String r0) {
            int r0 = r0.hashCode()
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m1902toStringimpl(java.lang.String r0) {
            return r0
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            java.lang.String r0 = r1.name
            boolean r2 = m1899equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.name
            int r0 = m1901hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = r1.name
            java.lang.String r0 = m1902toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ java.lang.String m1903unboximpl() {
            r1 = this;
            java.lang.String r0 = r1.name
            return r0
    }
}

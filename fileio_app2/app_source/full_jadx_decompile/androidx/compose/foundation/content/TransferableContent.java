package androidx.compose.foundation.content;
/* compiled from: TransferableContent.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0014B+\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/content/TransferableContent;", "", "clipEntry", "Landroidx/compose/ui/platform/ClipEntry;", "clipMetadata", "Landroidx/compose/ui/platform/ClipMetadata;", "source", "Landroidx/compose/foundation/content/TransferableContent$Source;", "platformTransferableContent", "Landroidx/compose/foundation/content/PlatformTransferableContent;", "(Landroidx/compose/ui/platform/ClipEntry;Landroidx/compose/ui/platform/ClipMetadata;ILandroidx/compose/foundation/content/PlatformTransferableContent;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getClipEntry", "()Landroidx/compose/ui/platform/ClipEntry;", "getClipMetadata", "()Landroidx/compose/ui/platform/ClipMetadata;", "getPlatformTransferableContent", "()Landroidx/compose/foundation/content/PlatformTransferableContent;", "getSource-kB6V9T0", "()I", "I", "Source", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TransferableContent {
    public static final int $stable = 8;
    private final androidx.compose.ui.platform.ClipEntry clipEntry;
    private final androidx.compose.ui.platform.ClipMetadata clipMetadata;
    private final androidx.compose.foundation.content.PlatformTransferableContent platformTransferableContent;
    private final int source;

    /* compiled from: TransferableContent.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/content/TransferableContent$Source;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @kotlin.jvm.JvmInline
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Source {
        private static final int Clipboard = 0;
        public static final androidx.compose.foundation.content.TransferableContent.Source.Companion Companion = null;
        private static final int DragAndDrop = 0;
        private static final int Keyboard = 0;
        private final int value;

        /* compiled from: TransferableContent.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/content/TransferableContent$Source$Companion;", "", "()V", "Clipboard", "Landroidx/compose/foundation/content/TransferableContent$Source;", "getClipboard-kB6V9T0", "()I", "I", "DragAndDrop", "getDragAndDrop-kB6V9T0", "Keyboard", "getKeyboard-kB6V9T0", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

            /* renamed from: getClipboard-kB6V9T0  reason: not valid java name */
            public final int m336getClipboardkB6V9T0() {
                    r1 = this;
                    int r0 = androidx.compose.foundation.content.TransferableContent.Source.access$getClipboard$cp()
                    return r0
            }

            /* renamed from: getDragAndDrop-kB6V9T0  reason: not valid java name */
            public final int m337getDragAndDropkB6V9T0() {
                    r1 = this;
                    int r0 = androidx.compose.foundation.content.TransferableContent.Source.access$getDragAndDrop$cp()
                    return r0
            }

            /* renamed from: getKeyboard-kB6V9T0  reason: not valid java name */
            public final int m338getKeyboardkB6V9T0() {
                    r1 = this;
                    int r0 = androidx.compose.foundation.content.TransferableContent.Source.access$getKeyboard$cp()
                    return r0
            }
        }

        static {
                androidx.compose.foundation.content.TransferableContent$Source$Companion r0 = new androidx.compose.foundation.content.TransferableContent$Source$Companion
                r1 = 0
                r0.<init>(r1)
                androidx.compose.foundation.content.TransferableContent.Source.Companion = r0
                r0 = 0
                int r0 = m330constructorimpl(r0)
                androidx.compose.foundation.content.TransferableContent.Source.Keyboard = r0
                r0 = 1
                int r0 = m330constructorimpl(r0)
                androidx.compose.foundation.content.TransferableContent.Source.DragAndDrop = r0
                r0 = 2
                int r0 = m330constructorimpl(r0)
                androidx.compose.foundation.content.TransferableContent.Source.Clipboard = r0
                return
        }

        private /* synthetic */ Source(int r1) {
                r0 = this;
                r0.<init>()
                r0.value = r1
                return
        }

        public static final /* synthetic */ int access$getClipboard$cp() {
                int r0 = androidx.compose.foundation.content.TransferableContent.Source.Clipboard
                return r0
        }

        public static final /* synthetic */ int access$getDragAndDrop$cp() {
                int r0 = androidx.compose.foundation.content.TransferableContent.Source.DragAndDrop
                return r0
        }

        public static final /* synthetic */ int access$getKeyboard$cp() {
                int r0 = androidx.compose.foundation.content.TransferableContent.Source.Keyboard
                return r0
        }

        /* renamed from: box-impl  reason: not valid java name */
        public static final /* synthetic */ androidx.compose.foundation.content.TransferableContent.Source m329boximpl(int r1) {
                androidx.compose.foundation.content.TransferableContent$Source r0 = new androidx.compose.foundation.content.TransferableContent$Source
                r0.<init>(r1)
                return r0
        }

        /* renamed from: constructor-impl  reason: not valid java name */
        public static int m330constructorimpl(int r0) {
                return r0
        }

        /* renamed from: equals-impl  reason: not valid java name */
        public static boolean m331equalsimpl(int r2, java.lang.Object r3) {
                boolean r0 = r3 instanceof androidx.compose.foundation.content.TransferableContent.Source
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                androidx.compose.foundation.content.TransferableContent$Source r3 = (androidx.compose.foundation.content.TransferableContent.Source) r3
                int r3 = r3.m335unboximpl()
                if (r2 == r3) goto Lf
                return r1
            Lf:
                r2 = 1
                return r2
        }

        /* renamed from: equals-impl0  reason: not valid java name */
        public static final boolean m332equalsimpl0(int r0, int r1) {
                if (r0 != r1) goto L4
                r0 = 1
                goto L5
            L4:
                r0 = 0
            L5:
                return r0
        }

        /* renamed from: hashCode-impl  reason: not valid java name */
        public static int m333hashCodeimpl(int r0) {
                int r0 = java.lang.Integer.hashCode(r0)
                return r0
        }

        /* renamed from: toString-impl  reason: not valid java name */
        public static java.lang.String m334toStringimpl(int r2) {
                int r0 = androidx.compose.foundation.content.TransferableContent.Source.Keyboard
                boolean r0 = m332equalsimpl0(r2, r0)
                if (r0 == 0) goto Lb
                java.lang.String r2 = "Source.Keyboard"
                goto L36
            Lb:
                int r0 = androidx.compose.foundation.content.TransferableContent.Source.DragAndDrop
                boolean r0 = m332equalsimpl0(r2, r0)
                if (r0 == 0) goto L16
                java.lang.String r2 = "Source.DragAndDrop"
                goto L36
            L16:
                int r0 = androidx.compose.foundation.content.TransferableContent.Source.Clipboard
                boolean r0 = m332equalsimpl0(r2, r0)
                if (r0 == 0) goto L21
                java.lang.String r2 = "Source.Clipboard"
                goto L36
            L21:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Invalid ("
                r0.<init>(r1)
                java.lang.StringBuilder r2 = r0.append(r2)
                r0 = 41
                java.lang.StringBuilder r2 = r2.append(r0)
                java.lang.String r2 = r2.toString()
            L36:
                return r2
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                int r0 = r1.value
                boolean r2 = m331equalsimpl(r0, r2)
                return r2
        }

        public int hashCode() {
                r1 = this;
                int r0 = r1.value
                int r0 = m333hashCodeimpl(r0)
                return r0
        }

        public java.lang.String toString() {
                r1 = this;
                int r0 = r1.value
                java.lang.String r0 = m334toStringimpl(r0)
                return r0
        }

        /* renamed from: unbox-impl  reason: not valid java name */
        public final /* synthetic */ int m335unboximpl() {
                r1 = this;
                int r0 = r1.value
                return r0
        }
    }

    static {
            return
    }

    private TransferableContent(androidx.compose.ui.platform.ClipEntry r1, androidx.compose.ui.platform.ClipMetadata r2, int r3, androidx.compose.foundation.content.PlatformTransferableContent r4) {
            r0 = this;
            r0.<init>()
            r0.clipEntry = r1
            r0.clipMetadata = r2
            r0.source = r3
            r0.platformTransferableContent = r4
            return
    }

    public /* synthetic */ TransferableContent(androidx.compose.ui.platform.ClipEntry r7, androidx.compose.ui.platform.ClipMetadata r8, int r9, androidx.compose.foundation.content.PlatformTransferableContent r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
            r6 = this;
            r11 = r11 & 8
            if (r11 == 0) goto L5
            r10 = 0
        L5:
            r4 = r10
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public /* synthetic */ TransferableContent(androidx.compose.ui.platform.ClipEntry r1, androidx.compose.ui.platform.ClipMetadata r2, int r3, androidx.compose.foundation.content.PlatformTransferableContent r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public final androidx.compose.ui.platform.ClipEntry getClipEntry() {
            r1 = this;
            androidx.compose.ui.platform.ClipEntry r0 = r1.clipEntry
            return r0
    }

    public final androidx.compose.ui.platform.ClipMetadata getClipMetadata() {
            r1 = this;
            androidx.compose.ui.platform.ClipMetadata r0 = r1.clipMetadata
            return r0
    }

    public final androidx.compose.foundation.content.PlatformTransferableContent getPlatformTransferableContent() {
            r1 = this;
            androidx.compose.foundation.content.PlatformTransferableContent r0 = r1.platformTransferableContent
            return r0
    }

    /* renamed from: getSource-kB6V9T0  reason: not valid java name */
    public final int m328getSourcekB6V9T0() {
            r1 = this;
            int r0 = r1.source
            return r0
    }
}

package androidx.compose.ui.text.style;
/* compiled from: TextDecoration.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0011\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0000H\u0086\u0002J\u0013\u0010\n\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\u0011\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000H\u0086\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/text/style/TextDecoration;", "", "mask", "", "(I)V", "getMask", "()I", "contains", "", "other", "equals", "hashCode", "plus", "decoration", "toString", "", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextDecoration {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.style.TextDecoration.Companion Companion = null;
    private static final androidx.compose.ui.text.style.TextDecoration LineThrough = null;
    private static final androidx.compose.ui.text.style.TextDecoration None = null;
    private static final androidx.compose.ui.text.style.TextDecoration Underline = null;
    private final int mask;

    /* compiled from: TextDecoration.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u000e\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0007R\u001c\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u0007¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/text/style/TextDecoration$Companion;", "", "()V", "LineThrough", "Landroidx/compose/ui/text/style/TextDecoration;", "getLineThrough$annotations", "getLineThrough", "()Landroidx/compose/ui/text/style/TextDecoration;", "None", "getNone$annotations", "getNone", "Underline", "getUnderline$annotations", "getUnderline", "combine", "decorations", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public static /* synthetic */ void getLineThrough$annotations() {
                return
        }

        public static /* synthetic */ void getNone$annotations() {
                return
        }

        public static /* synthetic */ void getUnderline$annotations() {
                return
        }

        public final androidx.compose.ui.text.style.TextDecoration combine(java.util.List<androidx.compose.ui.text.style.TextDecoration> r5) {
                r4 = this;
                r0 = 0
                java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                int r2 = r5.size()
            L9:
                if (r0 >= r2) goto L23
                java.lang.Object r3 = r5.get(r0)
                androidx.compose.ui.text.style.TextDecoration r3 = (androidx.compose.ui.text.style.TextDecoration) r3
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                int r3 = r3.getMask()
                r1 = r1 | r3
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r0 = r0 + 1
                goto L9
            L23:
                java.lang.Number r1 = (java.lang.Number) r1
                int r5 = r1.intValue()
                androidx.compose.ui.text.style.TextDecoration r0 = new androidx.compose.ui.text.style.TextDecoration
                r0.<init>(r5)
                return r0
        }

        public final androidx.compose.ui.text.style.TextDecoration getLineThrough() {
                r1 = this;
                androidx.compose.ui.text.style.TextDecoration r0 = androidx.compose.ui.text.style.TextDecoration.access$getLineThrough$cp()
                return r0
        }

        public final androidx.compose.ui.text.style.TextDecoration getNone() {
                r1 = this;
                androidx.compose.ui.text.style.TextDecoration r0 = androidx.compose.ui.text.style.TextDecoration.access$getNone$cp()
                return r0
        }

        public final androidx.compose.ui.text.style.TextDecoration getUnderline() {
                r1 = this;
                androidx.compose.ui.text.style.TextDecoration r0 = androidx.compose.ui.text.style.TextDecoration.access$getUnderline$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.text.style.TextDecoration$Companion r0 = new androidx.compose.ui.text.style.TextDecoration$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.style.TextDecoration.Companion = r0
            androidx.compose.ui.text.style.TextDecoration r0 = new androidx.compose.ui.text.style.TextDecoration
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.style.TextDecoration.None = r0
            androidx.compose.ui.text.style.TextDecoration r0 = new androidx.compose.ui.text.style.TextDecoration
            r1 = 1
            r0.<init>(r1)
            androidx.compose.ui.text.style.TextDecoration.Underline = r0
            androidx.compose.ui.text.style.TextDecoration r0 = new androidx.compose.ui.text.style.TextDecoration
            r1 = 2
            r0.<init>(r1)
            androidx.compose.ui.text.style.TextDecoration.LineThrough = r0
            return
    }

    public TextDecoration(int r1) {
            r0 = this;
            r0.<init>()
            r0.mask = r1
            return
    }

    public static final /* synthetic */ androidx.compose.ui.text.style.TextDecoration access$getLineThrough$cp() {
            androidx.compose.ui.text.style.TextDecoration r0 = androidx.compose.ui.text.style.TextDecoration.LineThrough
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.style.TextDecoration access$getNone$cp() {
            androidx.compose.ui.text.style.TextDecoration r0 = androidx.compose.ui.text.style.TextDecoration.None
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.style.TextDecoration access$getUnderline$cp() {
            androidx.compose.ui.text.style.TextDecoration r0 = androidx.compose.ui.text.style.TextDecoration.Underline
            return r0
    }

    public final boolean contains(androidx.compose.ui.text.style.TextDecoration r2) {
            r1 = this;
            int r0 = r1.mask
            int r2 = r2.mask
            r2 = r2 | r0
            if (r2 != r0) goto L9
            r2 = 1
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.text.style.TextDecoration
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            int r1 = r3.mask
            androidx.compose.ui.text.style.TextDecoration r4 = (androidx.compose.ui.text.style.TextDecoration) r4
            int r4 = r4.mask
            if (r1 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final int getMask() {
            r1 = this;
            int r0 = r1.mask
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.mask
            return r0
    }

    public final androidx.compose.ui.text.style.TextDecoration plus(androidx.compose.ui.text.style.TextDecoration r3) {
            r2 = this;
            androidx.compose.ui.text.style.TextDecoration r0 = new androidx.compose.ui.text.style.TextDecoration
            int r1 = r2.mask
            int r3 = r3.mask
            r3 = r3 | r1
            r0.<init>(r3)
            return r0
    }

    public java.lang.String toString() {
            r10 = this;
            int r0 = r10.mask
            if (r0 != 0) goto L7
            java.lang.String r0 = "TextDecoration.None"
            return r0
        L7:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = r0
            java.util.List r1 = (java.util.List) r1
            int r0 = r10.mask
            androidx.compose.ui.text.style.TextDecoration r2 = androidx.compose.ui.text.style.TextDecoration.Underline
            int r2 = r2.mask
            r0 = r0 & r2
            if (r0 == 0) goto L1d
            java.lang.String r0 = "Underline"
            r1.add(r0)
        L1d:
            int r0 = r10.mask
            androidx.compose.ui.text.style.TextDecoration r2 = androidx.compose.ui.text.style.TextDecoration.LineThrough
            int r2 = r2.mask
            r0 = r0 & r2
            if (r0 == 0) goto L2b
            java.lang.String r0 = "LineThrough"
            r1.add(r0)
        L2b:
            int r0 = r1.size()
            r2 = 1
            if (r0 != r2) goto L49
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "TextDecoration."
            r0.<init>(r2)
            r2 = 0
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        L49:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "TextDecoration["
            r0.<init>(r2)
            java.lang.String r2 = ", "
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r8 = 62
            r9 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            java.lang.String r1 = androidx.compose.ui.util.ListUtilsKt.fastJoinToString$default(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 93
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}

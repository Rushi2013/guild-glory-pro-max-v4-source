package androidx.compose.ui.text;
/* compiled from: LinkAnnotation.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Landroidx/compose/ui/text/LinkAnnotation;", "", "()V", "linkInteractionListener", "Landroidx/compose/ui/text/LinkInteractionListener;", "getLinkInteractionListener", "()Landroidx/compose/ui/text/LinkInteractionListener;", "styles", "Landroidx/compose/ui/text/TextLinkStyles;", "getStyles", "()Landroidx/compose/ui/text/TextLinkStyles;", "Clickable", "Url", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class LinkAnnotation {
    public static final int $stable = 0;

    /* compiled from: LinkAnnotation.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0016R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/text/LinkAnnotation$Clickable;", "Landroidx/compose/ui/text/LinkAnnotation;", "tag", "", "styles", "Landroidx/compose/ui/text/TextLinkStyles;", "linkInteractionListener", "Landroidx/compose/ui/text/LinkInteractionListener;", "(Ljava/lang/String;Landroidx/compose/ui/text/TextLinkStyles;Landroidx/compose/ui/text/LinkInteractionListener;)V", "getLinkInteractionListener", "()Landroidx/compose/ui/text/LinkInteractionListener;", "getStyles", "()Landroidx/compose/ui/text/TextLinkStyles;", "getTag", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "", "toString", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Clickable extends androidx.compose.ui.text.LinkAnnotation {
        public static final int $stable = 8;
        private final androidx.compose.ui.text.LinkInteractionListener linkInteractionListener;
        private final androidx.compose.ui.text.TextLinkStyles styles;
        private final java.lang.String tag;

        static {
                return
        }

        public Clickable(java.lang.String r2, androidx.compose.ui.text.TextLinkStyles r3, androidx.compose.ui.text.LinkInteractionListener r4) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.tag = r2
                r1.styles = r3
                r1.linkInteractionListener = r4
                return
        }

        public /* synthetic */ Clickable(java.lang.String r1, androidx.compose.ui.text.TextLinkStyles r2, androidx.compose.ui.text.LinkInteractionListener r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
                r0 = this;
                r4 = r4 & 2
                if (r4 == 0) goto L5
                r2 = 0
            L5:
                r0.<init>(r1, r2, r3)
                return
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.ui.text.LinkAnnotation.Clickable
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                java.lang.String r1 = r4.tag
                androidx.compose.ui.text.LinkAnnotation$Clickable r5 = (androidx.compose.ui.text.LinkAnnotation.Clickable) r5
                java.lang.String r3 = r5.tag
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                androidx.compose.ui.text.TextLinkStyles r1 = r4.getStyles()
                androidx.compose.ui.text.TextLinkStyles r3 = r5.getStyles()
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 != 0) goto L26
                return r2
            L26:
                androidx.compose.ui.text.LinkInteractionListener r1 = r4.getLinkInteractionListener()
                androidx.compose.ui.text.LinkInteractionListener r5 = r5.getLinkInteractionListener()
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
                if (r5 != 0) goto L35
                return r2
            L35:
                return r0
        }

        @Override // androidx.compose.ui.text.LinkAnnotation
        public androidx.compose.ui.text.LinkInteractionListener getLinkInteractionListener() {
                r1 = this;
                androidx.compose.ui.text.LinkInteractionListener r0 = r1.linkInteractionListener
                return r0
        }

        @Override // androidx.compose.ui.text.LinkAnnotation
        public androidx.compose.ui.text.TextLinkStyles getStyles() {
                r1 = this;
                androidx.compose.ui.text.TextLinkStyles r0 = r1.styles
                return r0
        }

        public final java.lang.String getTag() {
                r1 = this;
                java.lang.String r0 = r1.tag
                return r0
        }

        public int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.tag
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                androidx.compose.ui.text.TextLinkStyles r1 = r3.getStyles()
                r2 = 0
                if (r1 == 0) goto L14
                int r1 = r1.hashCode()
                goto L15
            L14:
                r1 = r2
            L15:
                int r0 = r0 + r1
                int r0 = r0 * 31
                androidx.compose.ui.text.LinkInteractionListener r1 = r3.getLinkInteractionListener()
                if (r1 == 0) goto L22
                int r2 = r1.hashCode()
            L22:
                int r0 = r0 + r2
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "LinkAnnotation.Clickable(tag="
                r0.<init>(r1)
                java.lang.String r1 = r2.tag
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: LinkAnnotation.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0016R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/text/LinkAnnotation$Url;", "Landroidx/compose/ui/text/LinkAnnotation;", "url", "", "styles", "Landroidx/compose/ui/text/TextLinkStyles;", "linkInteractionListener", "Landroidx/compose/ui/text/LinkInteractionListener;", "(Ljava/lang/String;Landroidx/compose/ui/text/TextLinkStyles;Landroidx/compose/ui/text/LinkInteractionListener;)V", "getLinkInteractionListener", "()Landroidx/compose/ui/text/LinkInteractionListener;", "getStyles", "()Landroidx/compose/ui/text/TextLinkStyles;", "getUrl", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "", "toString", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Url extends androidx.compose.ui.text.LinkAnnotation {
        public static final int $stable = 8;
        private final androidx.compose.ui.text.LinkInteractionListener linkInteractionListener;
        private final androidx.compose.ui.text.TextLinkStyles styles;
        private final java.lang.String url;

        static {
                return
        }

        public Url(java.lang.String r2, androidx.compose.ui.text.TextLinkStyles r3, androidx.compose.ui.text.LinkInteractionListener r4) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.url = r2
                r1.styles = r3
                r1.linkInteractionListener = r4
                return
        }

        public /* synthetic */ Url(java.lang.String r2, androidx.compose.ui.text.TextLinkStyles r3, androidx.compose.ui.text.LinkInteractionListener r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
                r1 = this;
                r6 = r5 & 2
                r0 = 0
                if (r6 == 0) goto L6
                r3 = r0
            L6:
                r5 = r5 & 4
                if (r5 == 0) goto Lb
                r4 = r0
            Lb:
                r1.<init>(r2, r3, r4)
                return
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.ui.text.LinkAnnotation.Url
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                java.lang.String r1 = r4.url
                androidx.compose.ui.text.LinkAnnotation$Url r5 = (androidx.compose.ui.text.LinkAnnotation.Url) r5
                java.lang.String r3 = r5.url
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                androidx.compose.ui.text.TextLinkStyles r1 = r4.getStyles()
                androidx.compose.ui.text.TextLinkStyles r3 = r5.getStyles()
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 != 0) goto L26
                return r2
            L26:
                androidx.compose.ui.text.LinkInteractionListener r1 = r4.getLinkInteractionListener()
                androidx.compose.ui.text.LinkInteractionListener r5 = r5.getLinkInteractionListener()
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
                if (r5 != 0) goto L35
                return r2
            L35:
                return r0
        }

        @Override // androidx.compose.ui.text.LinkAnnotation
        public androidx.compose.ui.text.LinkInteractionListener getLinkInteractionListener() {
                r1 = this;
                androidx.compose.ui.text.LinkInteractionListener r0 = r1.linkInteractionListener
                return r0
        }

        @Override // androidx.compose.ui.text.LinkAnnotation
        public androidx.compose.ui.text.TextLinkStyles getStyles() {
                r1 = this;
                androidx.compose.ui.text.TextLinkStyles r0 = r1.styles
                return r0
        }

        public final java.lang.String getUrl() {
                r1 = this;
                java.lang.String r0 = r1.url
                return r0
        }

        public int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.url
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                androidx.compose.ui.text.TextLinkStyles r1 = r3.getStyles()
                r2 = 0
                if (r1 == 0) goto L14
                int r1 = r1.hashCode()
                goto L15
            L14:
                r1 = r2
            L15:
                int r0 = r0 + r1
                int r0 = r0 * 31
                androidx.compose.ui.text.LinkInteractionListener r1 = r3.getLinkInteractionListener()
                if (r1 == 0) goto L22
                int r2 = r1.hashCode()
            L22:
                int r0 = r0 + r2
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "LinkAnnotation.Url(url="
                r0.<init>(r1)
                java.lang.String r1 = r2.url
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    static {
            return
    }

    private LinkAnnotation() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ LinkAnnotation(kotlin.jvm.internal.DefaultConstructorMarker r1) {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract androidx.compose.ui.text.LinkInteractionListener getLinkInteractionListener();

    public abstract androidx.compose.ui.text.TextLinkStyles getStyles();
}

package androidx.compose.ui.text.font;
/* compiled from: FontFamily.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \t2\u00020\u0001:\u0002\t\nB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0019\u0010\u0002\u001a\u00020\u00038G¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/text/font/FontFamily;", "", "canLoadSynchronously", "", "(Z)V", "getCanLoadSynchronously$annotations", "()V", "getCanLoadSynchronously", "()Z", "Companion", "Resolver", "Landroidx/compose/ui/text/font/FileBasedFontFamily;", "Landroidx/compose/ui/text/font/LoadedFontFamily;", "Landroidx/compose/ui/text/font/SystemFontFamily;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class FontFamily {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.font.FontFamily.Companion Companion = null;
    private static final androidx.compose.ui.text.font.GenericFontFamily Cursive = null;
    private static final androidx.compose.ui.text.font.SystemFontFamily Default = null;
    private static final androidx.compose.ui.text.font.GenericFontFamily Monospace = null;
    private static final androidx.compose.ui.text.font.GenericFontFamily SansSerif = null;
    private static final androidx.compose.ui.text.font.GenericFontFamily Serif = null;
    private final boolean canLoadSynchronously;

    /* compiled from: FontFamily.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0011\u0010\u000f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/text/font/FontFamily$Companion;", "", "()V", "Cursive", "Landroidx/compose/ui/text/font/GenericFontFamily;", "getCursive", "()Landroidx/compose/ui/text/font/GenericFontFamily;", "Default", "Landroidx/compose/ui/text/font/SystemFontFamily;", "getDefault", "()Landroidx/compose/ui/text/font/SystemFontFamily;", "Monospace", "getMonospace", "SansSerif", "getSansSerif", "Serif", "getSerif", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.ui.text.font.GenericFontFamily getCursive() {
                r1 = this;
                androidx.compose.ui.text.font.GenericFontFamily r0 = androidx.compose.ui.text.font.FontFamily.access$getCursive$cp()
                return r0
        }

        public final androidx.compose.ui.text.font.SystemFontFamily getDefault() {
                r1 = this;
                androidx.compose.ui.text.font.SystemFontFamily r0 = androidx.compose.ui.text.font.FontFamily.access$getDefault$cp()
                return r0
        }

        public final androidx.compose.ui.text.font.GenericFontFamily getMonospace() {
                r1 = this;
                androidx.compose.ui.text.font.GenericFontFamily r0 = androidx.compose.ui.text.font.FontFamily.access$getMonospace$cp()
                return r0
        }

        public final androidx.compose.ui.text.font.GenericFontFamily getSansSerif() {
                r1 = this;
                androidx.compose.ui.text.font.GenericFontFamily r0 = androidx.compose.ui.text.font.FontFamily.access$getSansSerif$cp()
                return r0
        }

        public final androidx.compose.ui.text.font.GenericFontFamily getSerif() {
                r1 = this;
                androidx.compose.ui.text.font.GenericFontFamily r0 = androidx.compose.ui.text.font.FontFamily.access$getSerif$cp()
                return r0
        }
    }

    /* compiled from: FontFamily.kt */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006JB\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH&ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0001\u0001\u0011ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/font/FontFamily$Resolver;", "", "preload", "", "fontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "(Landroidx/compose/ui/text/font/FontFamily;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolve", "Landroidx/compose/runtime/State;", "fontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "fontStyle", "Landroidx/compose/ui/text/font/FontStyle;", "fontSynthesis", "Landroidx/compose/ui/text/font/FontSynthesis;", "resolve-DPcqOEQ", "(Landroidx/compose/ui/text/font/FontFamily;Landroidx/compose/ui/text/font/FontWeight;II)Landroidx/compose/runtime/State;", "Landroidx/compose/ui/text/font/FontFamilyResolverImpl;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface Resolver {
        /* renamed from: resolve-DPcqOEQ$default  reason: not valid java name */
        static /* synthetic */ androidx.compose.runtime.State m5868resolveDPcqOEQ$default(androidx.compose.ui.text.font.FontFamily.Resolver r0, androidx.compose.ui.text.font.FontFamily r1, androidx.compose.ui.text.font.FontWeight r2, int r3, int r4, int r5, java.lang.Object r6) {
                if (r6 != 0) goto L2a
                r6 = r5 & 1
                if (r6 == 0) goto L7
                r1 = 0
            L7:
                r6 = r5 & 2
                if (r6 == 0) goto L11
                androidx.compose.ui.text.font.FontWeight$Companion r2 = androidx.compose.ui.text.font.FontWeight.Companion
                androidx.compose.ui.text.font.FontWeight r2 = r2.getNormal()
            L11:
                r6 = r5 & 4
                if (r6 == 0) goto L1b
                androidx.compose.ui.text.font.FontStyle$Companion r3 = androidx.compose.ui.text.font.FontStyle.Companion
                int r3 = r3.m5901getNormal_LCdwA()
            L1b:
                r5 = r5 & 8
                if (r5 == 0) goto L25
                androidx.compose.ui.text.font.FontSynthesis$Companion r4 = androidx.compose.ui.text.font.FontSynthesis.Companion
                int r4 = r4.m5911getAllGVVA2EU()
            L25:
                androidx.compose.runtime.State r0 = r0.mo5869resolveDPcqOEQ(r1, r2, r3, r4)
                return r0
            L2a:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Super calls with default arguments not supported in this target, function: resolve-DPcqOEQ"
                r0.<init>(r1)
                throw r0
        }

        java.lang.Object preload(androidx.compose.ui.text.font.FontFamily r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2);

        /* renamed from: resolve-DPcqOEQ  reason: not valid java name */
        androidx.compose.runtime.State<java.lang.Object> mo5869resolveDPcqOEQ(androidx.compose.ui.text.font.FontFamily r1, androidx.compose.ui.text.font.FontWeight r2, int r3, int r4);
    }

    static {
            androidx.compose.ui.text.font.FontFamily$Companion r0 = new androidx.compose.ui.text.font.FontFamily$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.font.FontFamily.Companion = r0
            androidx.compose.ui.text.font.DefaultFontFamily r0 = new androidx.compose.ui.text.font.DefaultFontFamily
            r0.<init>()
            androidx.compose.ui.text.font.SystemFontFamily r0 = (androidx.compose.ui.text.font.SystemFontFamily) r0
            androidx.compose.ui.text.font.FontFamily.Default = r0
            androidx.compose.ui.text.font.GenericFontFamily r0 = new androidx.compose.ui.text.font.GenericFontFamily
            java.lang.String r1 = "sans-serif"
            java.lang.String r2 = "FontFamily.SansSerif"
            r0.<init>(r1, r2)
            androidx.compose.ui.text.font.FontFamily.SansSerif = r0
            androidx.compose.ui.text.font.GenericFontFamily r0 = new androidx.compose.ui.text.font.GenericFontFamily
            java.lang.String r1 = "serif"
            java.lang.String r2 = "FontFamily.Serif"
            r0.<init>(r1, r2)
            androidx.compose.ui.text.font.FontFamily.Serif = r0
            androidx.compose.ui.text.font.GenericFontFamily r0 = new androidx.compose.ui.text.font.GenericFontFamily
            java.lang.String r1 = "monospace"
            java.lang.String r2 = "FontFamily.Monospace"
            r0.<init>(r1, r2)
            androidx.compose.ui.text.font.FontFamily.Monospace = r0
            androidx.compose.ui.text.font.GenericFontFamily r0 = new androidx.compose.ui.text.font.GenericFontFamily
            java.lang.String r1 = "cursive"
            java.lang.String r2 = "FontFamily.Cursive"
            r0.<init>(r1, r2)
            androidx.compose.ui.text.font.FontFamily.Cursive = r0
            return
    }

    private FontFamily(boolean r1) {
            r0 = this;
            r0.<init>()
            r0.canLoadSynchronously = r1
            return
    }

    public /* synthetic */ FontFamily(boolean r1, kotlin.jvm.internal.DefaultConstructorMarker r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.GenericFontFamily access$getCursive$cp() {
            androidx.compose.ui.text.font.GenericFontFamily r0 = androidx.compose.ui.text.font.FontFamily.Cursive
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.SystemFontFamily access$getDefault$cp() {
            androidx.compose.ui.text.font.SystemFontFamily r0 = androidx.compose.ui.text.font.FontFamily.Default
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.GenericFontFamily access$getMonospace$cp() {
            androidx.compose.ui.text.font.GenericFontFamily r0 = androidx.compose.ui.text.font.FontFamily.Monospace
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.GenericFontFamily access$getSansSerif$cp() {
            androidx.compose.ui.text.font.GenericFontFamily r0 = androidx.compose.ui.text.font.FontFamily.SansSerif
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.GenericFontFamily access$getSerif$cp() {
            androidx.compose.ui.text.font.GenericFontFamily r0 = androidx.compose.ui.text.font.FontFamily.Serif
            return r0
    }

    public static /* synthetic */ void getCanLoadSynchronously$annotations() {
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.ERROR, message = "Unused property that has no meaning. Do not use.")
    public final boolean getCanLoadSynchronously() {
            r1 = this;
            boolean r0 = r1.canLoadSynchronously
            return r0
    }
}

package androidx.compose.ui.text.font;
/* compiled from: FontWeight.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0011\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0000H\u0096\u0002J\u0013\u0010\t\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\b\u0010\f\u001a\u00020\u0003H\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/text/font/FontWeight;", "", "weight", "", "(I)V", "getWeight", "()I", "compareTo", "other", "equals", "", "", "hashCode", "toString", "", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FontWeight implements java.lang.Comparable<androidx.compose.ui.text.font.FontWeight> {
    public static final int $stable = 0;
    private static final androidx.compose.ui.text.font.FontWeight Black = null;
    private static final androidx.compose.ui.text.font.FontWeight Bold = null;
    public static final androidx.compose.ui.text.font.FontWeight.Companion Companion = null;
    private static final androidx.compose.ui.text.font.FontWeight ExtraBold = null;
    private static final androidx.compose.ui.text.font.FontWeight ExtraLight = null;
    private static final androidx.compose.ui.text.font.FontWeight Light = null;
    private static final androidx.compose.ui.text.font.FontWeight Medium = null;
    private static final androidx.compose.ui.text.font.FontWeight Normal = null;
    private static final androidx.compose.ui.text.font.FontWeight SemiBold = null;
    private static final androidx.compose.ui.text.font.FontWeight Thin = null;
    private static final androidx.compose.ui.text.font.FontWeight W100 = null;
    private static final androidx.compose.ui.text.font.FontWeight W200 = null;
    private static final androidx.compose.ui.text.font.FontWeight W300 = null;
    private static final androidx.compose.ui.text.font.FontWeight W400 = null;
    private static final androidx.compose.ui.text.font.FontWeight W500 = null;
    private static final androidx.compose.ui.text.font.FontWeight W600 = null;
    private static final androidx.compose.ui.text.font.FontWeight W700 = null;
    private static final androidx.compose.ui.text.font.FontWeight W800 = null;
    private static final androidx.compose.ui.text.font.FontWeight W900 = null;
    private static final java.util.List<androidx.compose.ui.text.font.FontWeight> values = null;
    private final int weight;

    /* compiled from: FontWeight.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0007R\u001c\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u0007R\u001c\u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0007R\u001c\u0010\u0011\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0002\u001a\u0004\b\u0013\u0010\u0007R\u001c\u0010\u0014\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0002\u001a\u0004\b\u0016\u0010\u0007R\u001c\u0010\u0017\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0002\u001a\u0004\b\u0019\u0010\u0007R\u001c\u0010\u001a\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0002\u001a\u0004\b\u001c\u0010\u0007R\u001c\u0010\u001d\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0002\u001a\u0004\b\u001f\u0010\u0007R\u001c\u0010 \u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0002\u001a\u0004\b\"\u0010\u0007R\u001c\u0010#\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0002\u001a\u0004\b%\u0010\u0007R\u001c\u0010&\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010\u0002\u001a\u0004\b(\u0010\u0007R\u001c\u0010)\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b*\u0010\u0002\u001a\u0004\b+\u0010\u0007R\u001c\u0010,\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b-\u0010\u0002\u001a\u0004\b.\u0010\u0007R\u001c\u0010/\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b0\u0010\u0002\u001a\u0004\b1\u0010\u0007R\u001c\u00102\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b3\u0010\u0002\u001a\u0004\b4\u0010\u0007R\u001c\u00105\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b6\u0010\u0002\u001a\u0004\b7\u0010\u0007R\u001c\u00108\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b9\u0010\u0002\u001a\u0004\b:\u0010\u0007R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00040<X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>¨\u0006?"}, d2 = {"Landroidx/compose/ui/text/font/FontWeight$Companion;", "", "()V", "Black", "Landroidx/compose/ui/text/font/FontWeight;", "getBlack$annotations", "getBlack", "()Landroidx/compose/ui/text/font/FontWeight;", "Bold", "getBold$annotations", "getBold", "ExtraBold", "getExtraBold$annotations", "getExtraBold", "ExtraLight", "getExtraLight$annotations", "getExtraLight", "Light", "getLight$annotations", "getLight", "Medium", "getMedium$annotations", "getMedium", "Normal", "getNormal$annotations", "getNormal", "SemiBold", "getSemiBold$annotations", "getSemiBold", "Thin", "getThin$annotations", "getThin", "W100", "getW100$annotations", "getW100", "W200", "getW200$annotations", "getW200", "W300", "getW300$annotations", "getW300", "W400", "getW400$annotations", "getW400", "W500", "getW500$annotations", "getW500", "W600", "getW600$annotations", "getW600", "W700", "getW700$annotations", "getW700", "W800", "getW800$annotations", "getW800", "W900", "getW900$annotations", "getW900", "values", "", "getValues$ui_text_release", "()Ljava/util/List;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public static /* synthetic */ void getBlack$annotations() {
                return
        }

        public static /* synthetic */ void getBold$annotations() {
                return
        }

        public static /* synthetic */ void getExtraBold$annotations() {
                return
        }

        public static /* synthetic */ void getExtraLight$annotations() {
                return
        }

        public static /* synthetic */ void getLight$annotations() {
                return
        }

        public static /* synthetic */ void getMedium$annotations() {
                return
        }

        public static /* synthetic */ void getNormal$annotations() {
                return
        }

        public static /* synthetic */ void getSemiBold$annotations() {
                return
        }

        public static /* synthetic */ void getThin$annotations() {
                return
        }

        public static /* synthetic */ void getW100$annotations() {
                return
        }

        public static /* synthetic */ void getW200$annotations() {
                return
        }

        public static /* synthetic */ void getW300$annotations() {
                return
        }

        public static /* synthetic */ void getW400$annotations() {
                return
        }

        public static /* synthetic */ void getW500$annotations() {
                return
        }

        public static /* synthetic */ void getW600$annotations() {
                return
        }

        public static /* synthetic */ void getW700$annotations() {
                return
        }

        public static /* synthetic */ void getW800$annotations() {
                return
        }

        public static /* synthetic */ void getW900$annotations() {
                return
        }

        public final androidx.compose.ui.text.font.FontWeight getBlack() {
                r1 = this;
                androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.access$getBlack$cp()
                return r0
        }

        public final androidx.compose.ui.text.font.FontWeight getBold() {
                r1 = this;
                androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.access$getBold$cp()
                return r0
        }

        public final androidx.compose.ui.text.font.FontWeight getExtraBold() {
                r1 = this;
                androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.access$getExtraBold$cp()
                return r0
        }

        public final androidx.compose.ui.text.font.FontWeight getExtraLight() {
                r1 = this;
                androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.access$getExtraLight$cp()
                return r0
        }

        public final androidx.compose.ui.text.font.FontWeight getLight() {
                r1 = this;
                androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.access$getLight$cp()
                return r0
        }

        public final androidx.compose.ui.text.font.FontWeight getMedium() {
                r1 = this;
                androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.access$getMedium$cp()
                return r0
        }

        public final androidx.compose.ui.text.font.FontWeight getNormal() {
                r1 = this;
                androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.access$getNormal$cp()
                return r0
        }

        public final androidx.compose.ui.text.font.FontWeight getSemiBold() {
                r1 = this;
                androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.access$getSemiBold$cp()
                return r0
        }

        public final androidx.compose.ui.text.font.FontWeight getThin() {
                r1 = this;
                androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.access$getThin$cp()
                return r0
        }

        public final java.util.List<androidx.compose.ui.text.font.FontWeight> getValues$ui_text_release() {
                r1 = this;
                java.util.List r0 = androidx.compose.ui.text.font.FontWeight.access$getValues$cp()
                return r0
        }

        public final androidx.compose.ui.text.font.FontWeight getW100() {
                r1 = this;
                androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.access$getW100$cp()
                return r0
        }

        public final androidx.compose.ui.text.font.FontWeight getW200() {
                r1 = this;
                androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.access$getW200$cp()
                return r0
        }

        public final androidx.compose.ui.text.font.FontWeight getW300() {
                r1 = this;
                androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.access$getW300$cp()
                return r0
        }

        public final androidx.compose.ui.text.font.FontWeight getW400() {
                r1 = this;
                androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.access$getW400$cp()
                return r0
        }

        public final androidx.compose.ui.text.font.FontWeight getW500() {
                r1 = this;
                androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.access$getW500$cp()
                return r0
        }

        public final androidx.compose.ui.text.font.FontWeight getW600() {
                r1 = this;
                androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.access$getW600$cp()
                return r0
        }

        public final androidx.compose.ui.text.font.FontWeight getW700() {
                r1 = this;
                androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.access$getW700$cp()
                return r0
        }

        public final androidx.compose.ui.text.font.FontWeight getW800() {
                r1 = this;
                androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.access$getW800$cp()
                return r0
        }

        public final androidx.compose.ui.text.font.FontWeight getW900() {
                r1 = this;
                androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.access$getW900$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.text.font.FontWeight$Companion r0 = new androidx.compose.ui.text.font.FontWeight$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.font.FontWeight.Companion = r0
            androidx.compose.ui.text.font.FontWeight r2 = new androidx.compose.ui.text.font.FontWeight
            r0 = 100
            r2.<init>(r0)
            androidx.compose.ui.text.font.FontWeight.W100 = r2
            androidx.compose.ui.text.font.FontWeight r3 = new androidx.compose.ui.text.font.FontWeight
            r0 = 200(0xc8, float:2.8E-43)
            r3.<init>(r0)
            androidx.compose.ui.text.font.FontWeight.W200 = r3
            androidx.compose.ui.text.font.FontWeight r4 = new androidx.compose.ui.text.font.FontWeight
            r0 = 300(0x12c, float:4.2E-43)
            r4.<init>(r0)
            androidx.compose.ui.text.font.FontWeight.W300 = r4
            androidx.compose.ui.text.font.FontWeight r5 = new androidx.compose.ui.text.font.FontWeight
            r0 = 400(0x190, float:5.6E-43)
            r5.<init>(r0)
            androidx.compose.ui.text.font.FontWeight.W400 = r5
            androidx.compose.ui.text.font.FontWeight r6 = new androidx.compose.ui.text.font.FontWeight
            r0 = 500(0x1f4, float:7.0E-43)
            r6.<init>(r0)
            androidx.compose.ui.text.font.FontWeight.W500 = r6
            androidx.compose.ui.text.font.FontWeight r7 = new androidx.compose.ui.text.font.FontWeight
            r0 = 600(0x258, float:8.41E-43)
            r7.<init>(r0)
            androidx.compose.ui.text.font.FontWeight.W600 = r7
            androidx.compose.ui.text.font.FontWeight r8 = new androidx.compose.ui.text.font.FontWeight
            r0 = 700(0x2bc, float:9.81E-43)
            r8.<init>(r0)
            androidx.compose.ui.text.font.FontWeight.W700 = r8
            androidx.compose.ui.text.font.FontWeight r9 = new androidx.compose.ui.text.font.FontWeight
            r0 = 800(0x320, float:1.121E-42)
            r9.<init>(r0)
            androidx.compose.ui.text.font.FontWeight.W800 = r9
            androidx.compose.ui.text.font.FontWeight r10 = new androidx.compose.ui.text.font.FontWeight
            r0 = 900(0x384, float:1.261E-42)
            r10.<init>(r0)
            androidx.compose.ui.text.font.FontWeight.W900 = r10
            androidx.compose.ui.text.font.FontWeight.Thin = r2
            androidx.compose.ui.text.font.FontWeight.ExtraLight = r3
            androidx.compose.ui.text.font.FontWeight.Light = r4
            androidx.compose.ui.text.font.FontWeight.Normal = r5
            androidx.compose.ui.text.font.FontWeight.Medium = r6
            androidx.compose.ui.text.font.FontWeight.SemiBold = r7
            androidx.compose.ui.text.font.FontWeight.Bold = r8
            androidx.compose.ui.text.font.FontWeight.ExtraBold = r9
            androidx.compose.ui.text.font.FontWeight.Black = r10
            androidx.compose.ui.text.font.FontWeight[] r0 = new androidx.compose.ui.text.font.FontWeight[]{r2, r3, r4, r5, r6, r7, r8, r9, r10}
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            androidx.compose.ui.text.font.FontWeight.values = r0
            return
    }

    public FontWeight(int r3) {
            r2 = this;
            r2.<init>()
            r2.weight = r3
            r0 = 1
            if (r0 > r3) goto Ld
            r0 = 1001(0x3e9, float:1.403E-42)
            if (r3 >= r0) goto Ld
            return
        Ld:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Font weight can be in range [1, 1000]. Current value: "
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.FontWeight access$getBlack$cp() {
            androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.Black
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.FontWeight access$getBold$cp() {
            androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.Bold
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.FontWeight access$getExtraBold$cp() {
            androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.ExtraBold
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.FontWeight access$getExtraLight$cp() {
            androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.ExtraLight
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.FontWeight access$getLight$cp() {
            androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.Light
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.FontWeight access$getMedium$cp() {
            androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.Medium
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.FontWeight access$getNormal$cp() {
            androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.Normal
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.FontWeight access$getSemiBold$cp() {
            androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.SemiBold
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.FontWeight access$getThin$cp() {
            androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.Thin
            return r0
    }

    public static final /* synthetic */ java.util.List access$getValues$cp() {
            java.util.List<androidx.compose.ui.text.font.FontWeight> r0 = androidx.compose.ui.text.font.FontWeight.values
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.FontWeight access$getW100$cp() {
            androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.W100
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.FontWeight access$getW200$cp() {
            androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.W200
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.FontWeight access$getW300$cp() {
            androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.W300
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.FontWeight access$getW400$cp() {
            androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.W400
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.FontWeight access$getW500$cp() {
            androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.W500
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.FontWeight access$getW600$cp() {
            androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.W600
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.FontWeight access$getW700$cp() {
            androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.W700
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.FontWeight access$getW800$cp() {
            androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.W800
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.FontWeight access$getW900$cp() {
            androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.FontWeight.W900
            return r0
    }

    /* renamed from: compareTo  reason: avoid collision after fix types in other method */
    public int compareTo2(androidx.compose.ui.text.font.FontWeight r2) {
            r1 = this;
            int r0 = r1.weight
            int r2 = r2.weight
            int r2 = kotlin.jvm.internal.Intrinsics.compare(r0, r2)
            return r2
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(androidx.compose.ui.text.font.FontWeight r1) {
            r0 = this;
            androidx.compose.ui.text.font.FontWeight r1 = (androidx.compose.ui.text.font.FontWeight) r1
            int r1 = r0.compareTo2(r1)
            return r1
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.text.font.FontWeight
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            int r1 = r3.weight
            androidx.compose.ui.text.font.FontWeight r4 = (androidx.compose.ui.text.font.FontWeight) r4
            int r4 = r4.weight
            if (r1 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final int getWeight() {
            r1 = this;
            int r0 = r1.weight
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.weight
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FontWeight(weight="
            r0.<init>(r1)
            int r1 = r2.weight
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}

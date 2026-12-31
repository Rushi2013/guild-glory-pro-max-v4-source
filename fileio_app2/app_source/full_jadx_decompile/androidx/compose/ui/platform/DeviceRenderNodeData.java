package androidx.compose.ui.platform;
/* compiled from: DeviceRenderNode.android.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bW\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001BÏ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\f\u0012\u0006\u0010\u0014\u001a\u00020\f\u0012\u0006\u0010\u0015\u001a\u00020\f\u0012\u0006\u0010\u0016\u001a\u00020\f\u0012\u0006\u0010\u0017\u001a\u00020\f\u0012\u0006\u0010\u0018\u001a\u00020\f\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001c\u001a\u00020\f\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\u0006\u0010\u001f\u001a\u00020 ¢\u0006\u0002\u0010!J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\fHÆ\u0003J\t\u0010Y\u001a\u00020\fHÆ\u0003J\t\u0010Z\u001a\u00020\fHÆ\u0003J\t\u0010[\u001a\u00020\u0005HÆ\u0003J\t\u0010\\\u001a\u00020\u0005HÆ\u0003J\t\u0010]\u001a\u00020\fHÆ\u0003J\t\u0010^\u001a\u00020\fHÆ\u0003J\t\u0010_\u001a\u00020\fHÆ\u0003J\t\u0010`\u001a\u00020\fHÆ\u0003J\t\u0010a\u001a\u00020\fHÆ\u0003J\t\u0010b\u001a\u00020\u0005HÆ\u0003J\t\u0010c\u001a\u00020\fHÆ\u0003J\t\u0010d\u001a\u00020\u001aHÆ\u0003J\t\u0010e\u001a\u00020\u001aHÆ\u0003J\t\u0010f\u001a\u00020\fHÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u001eHÆ\u0003J\u0016\u0010h\u001a\u00020 HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bi\u0010'J\t\u0010j\u001a\u00020\u0005HÆ\u0003J\t\u0010k\u001a\u00020\u0005HÆ\u0003J\t\u0010l\u001a\u00020\u0005HÆ\u0003J\t\u0010m\u001a\u00020\u0005HÆ\u0003J\t\u0010n\u001a\u00020\u0005HÆ\u0003J\t\u0010o\u001a\u00020\fHÆ\u0003J\t\u0010p\u001a\u00020\fHÆ\u0003J\u008f\u0002\u0010q\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\f2\b\b\u0002\u0010\u0016\u001a\u00020\f2\b\b\u0002\u0010\u0017\u001a\u00020\f2\b\b\u0002\u0010\u0018\u001a\u00020\f2\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\f2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 HÆ\u0001ø\u0001\u0000¢\u0006\u0004\br\u0010sJ\u0013\u0010t\u001a\u00020\u001a2\b\u0010u\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010v\u001a\u00020\u0005HÖ\u0001J\t\u0010w\u001a\u00020xHÖ\u0001R\u001a\u0010\u001c\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\u0011\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010'R\u001a\u0010\u0016\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010#\"\u0004\b,\u0010%R\u001a\u0010\u001b\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010.\"\u0004\b2\u00100R\"\u0010\u001f\u001a\u00020 X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u00105\u001a\u0004\b3\u0010'\"\u0004\b4\u0010)R\u001a\u0010\u0010\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010#\"\u0004\b7\u0010%R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010'R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b9\u0010'R\u001a\u0010\u0017\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010#\"\u0004\b;\u0010%R\u001a\u0010\u0018\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010#\"\u0004\b=\u0010%R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bB\u0010'R\u001a\u0010\u0014\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010#\"\u0004\bD\u0010%R\u001a\u0010\u0015\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010#\"\u0004\bF\u0010%R\u001a\u0010\u0013\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010#\"\u0004\bH\u0010%R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010#\"\u0004\bJ\u0010%R\u001a\u0010\r\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010#\"\u0004\bL\u0010%R\u001a\u0010\u0012\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010'\"\u0004\bN\u0010)R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bO\u0010'R\u001a\u0010\u000e\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010#\"\u0004\bQ\u0010%R\u001a\u0010\u000f\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010#\"\u0004\bS\u0010%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bV\u0010'\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006y"}, d2 = {"Landroidx/compose/ui/platform/DeviceRenderNodeData;", "", "uniqueId", "", "left", "", "top", "right", "bottom", "width", "height", "scaleX", "", "scaleY", "translationX", "translationY", "elevation", "ambientShadowColor", "spotShadowColor", "rotationZ", "rotationX", "rotationY", "cameraDistance", "pivotX", "pivotY", "clipToOutline", "", "clipToBounds", "alpha", "renderEffect", "Landroidx/compose/ui/graphics/RenderEffect;", "compositingStrategy", "Landroidx/compose/ui/graphics/CompositingStrategy;", "(JIIIIIIFFFFFIIFFFFFFZZFLandroidx/compose/ui/graphics/RenderEffect;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAlpha", "()F", "setAlpha", "(F)V", "getAmbientShadowColor", "()I", "setAmbientShadowColor", "(I)V", "getBottom", "getCameraDistance", "setCameraDistance", "getClipToBounds", "()Z", "setClipToBounds", "(Z)V", "getClipToOutline", "setClipToOutline", "getCompositingStrategy--NrFUSI", "setCompositingStrategy-aDBOjCE", "I", "getElevation", "setElevation", "getHeight", "getLeft", "getPivotX", "setPivotX", "getPivotY", "setPivotY", "getRenderEffect", "()Landroidx/compose/ui/graphics/RenderEffect;", "setRenderEffect", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "getRight", "getRotationX", "setRotationX", "getRotationY", "setRotationY", "getRotationZ", "setRotationZ", "getScaleX", "setScaleX", "getScaleY", "setScaleY", "getSpotShadowColor", "setSpotShadowColor", "getTop", "getTranslationX", "setTranslationX", "getTranslationY", "setTranslationY", "getUniqueId", "()J", "getWidth", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component25--NrFUSI", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "copy-fuCbV5c", "(JIIIIIIFFFFFIIFFFFFFZZFLandroidx/compose/ui/graphics/RenderEffect;I)Landroidx/compose/ui/platform/DeviceRenderNodeData;", "equals", "other", "hashCode", "toString", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DeviceRenderNodeData {
    public static final int $stable = 8;
    private float alpha;
    private int ambientShadowColor;
    private final int bottom;
    private float cameraDistance;
    private boolean clipToBounds;
    private boolean clipToOutline;
    private int compositingStrategy;
    private float elevation;
    private final int height;
    private final int left;
    private float pivotX;
    private float pivotY;
    private androidx.compose.ui.graphics.RenderEffect renderEffect;
    private final int right;
    private float rotationX;
    private float rotationY;
    private float rotationZ;
    private float scaleX;
    private float scaleY;
    private int spotShadowColor;
    private final int top;
    private float translationX;
    private float translationY;
    private final long uniqueId;
    private final int width;

    static {
            return
    }

    private DeviceRenderNodeData(long r4, int r6, int r7, int r8, int r9, int r10, int r11, float r12, float r13, float r14, float r15, float r16, int r17, int r18, float r19, float r20, float r21, float r22, float r23, float r24, boolean r25, boolean r26, float r27, androidx.compose.ui.graphics.RenderEffect r28, int r29) {
            r3 = this;
            r0 = r3
            r3.<init>()
            r1 = r4
            r0.uniqueId = r1
            r1 = r6
            r0.left = r1
            r1 = r7
            r0.top = r1
            r1 = r8
            r0.right = r1
            r1 = r9
            r0.bottom = r1
            r1 = r10
            r0.width = r1
            r1 = r11
            r0.height = r1
            r1 = r12
            r0.scaleX = r1
            r1 = r13
            r0.scaleY = r1
            r1 = r14
            r0.translationX = r1
            r1 = r15
            r0.translationY = r1
            r1 = r16
            r0.elevation = r1
            r1 = r17
            r0.ambientShadowColor = r1
            r1 = r18
            r0.spotShadowColor = r1
            r1 = r19
            r0.rotationZ = r1
            r1 = r20
            r0.rotationX = r1
            r1 = r21
            r0.rotationY = r1
            r1 = r22
            r0.cameraDistance = r1
            r1 = r23
            r0.pivotX = r1
            r1 = r24
            r0.pivotY = r1
            r1 = r25
            r0.clipToOutline = r1
            r1 = r26
            r0.clipToBounds = r1
            r1 = r27
            r0.alpha = r1
            r1 = r28
            r0.renderEffect = r1
            r1 = r29
            r0.compositingStrategy = r1
            return
    }

    public /* synthetic */ DeviceRenderNodeData(long r1, int r3, int r4, int r5, int r6, int r7, int r8, float r9, float r10, float r11, float r12, float r13, int r14, int r15, float r16, float r17, float r18, float r19, float r20, float r21, boolean r22, boolean r23, float r24, androidx.compose.ui.graphics.RenderEffect r25, int r26, kotlin.jvm.internal.DefaultConstructorMarker r27) {
            r0 = this;
            r0.<init>(r1, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return
    }

    /* renamed from: copy-fuCbV5c$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.platform.DeviceRenderNodeData m5527copyfuCbV5c$default(androidx.compose.ui.platform.DeviceRenderNodeData r17, long r18, int r20, int r21, int r22, int r23, int r24, int r25, float r26, float r27, float r28, float r29, float r30, int r31, int r32, float r33, float r34, float r35, float r36, float r37, float r38, boolean r39, boolean r40, float r41, androidx.compose.ui.graphics.RenderEffect r42, int r43, int r44, java.lang.Object r45) {
            r0 = r17
            r1 = r44
            r2 = r1 & 1
            if (r2 == 0) goto Lb
            long r2 = r0.uniqueId
            goto Ld
        Lb:
            r2 = r18
        Ld:
            r4 = r1 & 2
            if (r4 == 0) goto L14
            int r4 = r0.left
            goto L16
        L14:
            r4 = r20
        L16:
            r5 = r1 & 4
            if (r5 == 0) goto L1d
            int r5 = r0.top
            goto L1f
        L1d:
            r5 = r21
        L1f:
            r6 = r1 & 8
            if (r6 == 0) goto L26
            int r6 = r0.right
            goto L28
        L26:
            r6 = r22
        L28:
            r7 = r1 & 16
            if (r7 == 0) goto L2f
            int r7 = r0.bottom
            goto L31
        L2f:
            r7 = r23
        L31:
            r8 = r1 & 32
            if (r8 == 0) goto L38
            int r8 = r0.width
            goto L3a
        L38:
            r8 = r24
        L3a:
            r9 = r1 & 64
            if (r9 == 0) goto L41
            int r9 = r0.height
            goto L43
        L41:
            r9 = r25
        L43:
            r10 = r1 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L4a
            float r10 = r0.scaleX
            goto L4c
        L4a:
            r10 = r26
        L4c:
            r11 = r1 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L53
            float r11 = r0.scaleY
            goto L55
        L53:
            r11 = r27
        L55:
            r12 = r1 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto L5c
            float r12 = r0.translationX
            goto L5e
        L5c:
            r12 = r28
        L5e:
            r13 = r1 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L65
            float r13 = r0.translationY
            goto L67
        L65:
            r13 = r29
        L67:
            r14 = r1 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L6e
            float r14 = r0.elevation
            goto L70
        L6e:
            r14 = r30
        L70:
            r15 = r1 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto L77
            int r15 = r0.ambientShadowColor
            goto L79
        L77:
            r15 = r31
        L79:
            r31 = r15
            r15 = r1 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L82
            int r15 = r0.spotShadowColor
            goto L84
        L82:
            r15 = r32
        L84:
            r32 = r15
            r15 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r15 == 0) goto L8d
            float r15 = r0.rotationZ
            goto L8f
        L8d:
            r15 = r33
        L8f:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r1 & r16
            r33 = r15
            if (r16 == 0) goto L9b
            float r15 = r0.rotationX
            goto L9d
        L9b:
            r15 = r34
        L9d:
            r16 = 65536(0x10000, float:9.1835E-41)
            r16 = r1 & r16
            r34 = r15
            if (r16 == 0) goto La8
            float r15 = r0.rotationY
            goto Laa
        La8:
            r15 = r35
        Laa:
            r16 = 131072(0x20000, float:1.83671E-40)
            r16 = r1 & r16
            r35 = r15
            if (r16 == 0) goto Lb5
            float r15 = r0.cameraDistance
            goto Lb7
        Lb5:
            r15 = r36
        Lb7:
            r16 = 262144(0x40000, float:3.67342E-40)
            r16 = r1 & r16
            r36 = r15
            if (r16 == 0) goto Lc2
            float r15 = r0.pivotX
            goto Lc4
        Lc2:
            r15 = r37
        Lc4:
            r16 = 524288(0x80000, float:7.34684E-40)
            r16 = r1 & r16
            r37 = r15
            if (r16 == 0) goto Lcf
            float r15 = r0.pivotY
            goto Ld1
        Lcf:
            r15 = r38
        Ld1:
            r16 = 1048576(0x100000, float:1.469368E-39)
            r16 = r1 & r16
            r38 = r15
            if (r16 == 0) goto Ldc
            boolean r15 = r0.clipToOutline
            goto Lde
        Ldc:
            r15 = r39
        Lde:
            r16 = 2097152(0x200000, float:2.938736E-39)
            r16 = r1 & r16
            r39 = r15
            if (r16 == 0) goto Le9
            boolean r15 = r0.clipToBounds
            goto Leb
        Le9:
            r15 = r40
        Leb:
            r16 = 4194304(0x400000, float:5.877472E-39)
            r16 = r1 & r16
            r40 = r15
            if (r16 == 0) goto Lf6
            float r15 = r0.alpha
            goto Lf8
        Lf6:
            r15 = r41
        Lf8:
            r16 = 8388608(0x800000, float:1.1754944E-38)
            r16 = r1 & r16
            r41 = r15
            if (r16 == 0) goto L103
            androidx.compose.ui.graphics.RenderEffect r15 = r0.renderEffect
            goto L105
        L103:
            r15 = r42
        L105:
            r16 = 16777216(0x1000000, float:2.3509887E-38)
            r1 = r1 & r16
            if (r1 == 0) goto L10e
            int r1 = r0.compositingStrategy
            goto L110
        L10e:
            r1 = r43
        L110:
            r18 = r2
            r20 = r4
            r21 = r5
            r22 = r6
            r23 = r7
            r24 = r8
            r25 = r9
            r26 = r10
            r27 = r11
            r28 = r12
            r29 = r13
            r30 = r14
            r42 = r15
            r43 = r1
            androidx.compose.ui.platform.DeviceRenderNodeData r0 = r17.m5529copyfuCbV5c(r18, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43)
            return r0
    }

    public final long component1() {
            r2 = this;
            long r0 = r2.uniqueId
            return r0
    }

    public final float component10() {
            r1 = this;
            float r0 = r1.translationX
            return r0
    }

    public final float component11() {
            r1 = this;
            float r0 = r1.translationY
            return r0
    }

    public final float component12() {
            r1 = this;
            float r0 = r1.elevation
            return r0
    }

    public final int component13() {
            r1 = this;
            int r0 = r1.ambientShadowColor
            return r0
    }

    public final int component14() {
            r1 = this;
            int r0 = r1.spotShadowColor
            return r0
    }

    public final float component15() {
            r1 = this;
            float r0 = r1.rotationZ
            return r0
    }

    public final float component16() {
            r1 = this;
            float r0 = r1.rotationX
            return r0
    }

    public final float component17() {
            r1 = this;
            float r0 = r1.rotationY
            return r0
    }

    public final float component18() {
            r1 = this;
            float r0 = r1.cameraDistance
            return r0
    }

    public final float component19() {
            r1 = this;
            float r0 = r1.pivotX
            return r0
    }

    public final int component2() {
            r1 = this;
            int r0 = r1.left
            return r0
    }

    public final float component20() {
            r1 = this;
            float r0 = r1.pivotY
            return r0
    }

    public final boolean component21() {
            r1 = this;
            boolean r0 = r1.clipToOutline
            return r0
    }

    public final boolean component22() {
            r1 = this;
            boolean r0 = r1.clipToBounds
            return r0
    }

    public final float component23() {
            r1 = this;
            float r0 = r1.alpha
            return r0
    }

    public final androidx.compose.ui.graphics.RenderEffect component24() {
            r1 = this;
            androidx.compose.ui.graphics.RenderEffect r0 = r1.renderEffect
            return r0
    }

    /* renamed from: component25--NrFUSI  reason: not valid java name */
    public final int m5528component25NrFUSI() {
            r1 = this;
            int r0 = r1.compositingStrategy
            return r0
    }

    public final int component3() {
            r1 = this;
            int r0 = r1.top
            return r0
    }

    public final int component4() {
            r1 = this;
            int r0 = r1.right
            return r0
    }

    public final int component5() {
            r1 = this;
            int r0 = r1.bottom
            return r0
    }

    public final int component6() {
            r1 = this;
            int r0 = r1.width
            return r0
    }

    public final int component7() {
            r1 = this;
            int r0 = r1.height
            return r0
    }

    public final float component8() {
            r1 = this;
            float r0 = r1.scaleX
            return r0
    }

    public final float component9() {
            r1 = this;
            float r0 = r1.scaleY
            return r0
    }

    /* renamed from: copy-fuCbV5c  reason: not valid java name */
    public final androidx.compose.ui.platform.DeviceRenderNodeData m5529copyfuCbV5c(long r30, int r32, int r33, int r34, int r35, int r36, int r37, float r38, float r39, float r40, float r41, float r42, int r43, int r44, float r45, float r46, float r47, float r48, float r49, float r50, boolean r51, boolean r52, float r53, androidx.compose.ui.graphics.RenderEffect r54, int r55) {
            r29 = this;
            r1 = r30
            r3 = r32
            r4 = r33
            r5 = r34
            r6 = r35
            r7 = r36
            r8 = r37
            r9 = r38
            r10 = r39
            r11 = r40
            r12 = r41
            r13 = r42
            r14 = r43
            r15 = r44
            r16 = r45
            r17 = r46
            r18 = r47
            r19 = r48
            r20 = r49
            r21 = r50
            r22 = r51
            r23 = r52
            r24 = r53
            r25 = r54
            r26 = r55
            androidx.compose.ui.platform.DeviceRenderNodeData r28 = new androidx.compose.ui.platform.DeviceRenderNodeData
            r0 = r28
            r27 = 0
            r0.<init>(r1, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            return r28
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.ui.platform.DeviceRenderNodeData
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.platform.DeviceRenderNodeData r8 = (androidx.compose.ui.platform.DeviceRenderNodeData) r8
            long r3 = r7.uniqueId
            long r5 = r8.uniqueId
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L15
            return r2
        L15:
            int r1 = r7.left
            int r3 = r8.left
            if (r1 == r3) goto L1c
            return r2
        L1c:
            int r1 = r7.top
            int r3 = r8.top
            if (r1 == r3) goto L23
            return r2
        L23:
            int r1 = r7.right
            int r3 = r8.right
            if (r1 == r3) goto L2a
            return r2
        L2a:
            int r1 = r7.bottom
            int r3 = r8.bottom
            if (r1 == r3) goto L31
            return r2
        L31:
            int r1 = r7.width
            int r3 = r8.width
            if (r1 == r3) goto L38
            return r2
        L38:
            int r1 = r7.height
            int r3 = r8.height
            if (r1 == r3) goto L3f
            return r2
        L3f:
            float r1 = r7.scaleX
            float r3 = r8.scaleX
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L4a
            return r2
        L4a:
            float r1 = r7.scaleY
            float r3 = r8.scaleY
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L55
            return r2
        L55:
            float r1 = r7.translationX
            float r3 = r8.translationX
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L60
            return r2
        L60:
            float r1 = r7.translationY
            float r3 = r8.translationY
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L6b
            return r2
        L6b:
            float r1 = r7.elevation
            float r3 = r8.elevation
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L76
            return r2
        L76:
            int r1 = r7.ambientShadowColor
            int r3 = r8.ambientShadowColor
            if (r1 == r3) goto L7d
            return r2
        L7d:
            int r1 = r7.spotShadowColor
            int r3 = r8.spotShadowColor
            if (r1 == r3) goto L84
            return r2
        L84:
            float r1 = r7.rotationZ
            float r3 = r8.rotationZ
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L8f
            return r2
        L8f:
            float r1 = r7.rotationX
            float r3 = r8.rotationX
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L9a
            return r2
        L9a:
            float r1 = r7.rotationY
            float r3 = r8.rotationY
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto La5
            return r2
        La5:
            float r1 = r7.cameraDistance
            float r3 = r8.cameraDistance
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto Lb0
            return r2
        Lb0:
            float r1 = r7.pivotX
            float r3 = r8.pivotX
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto Lbb
            return r2
        Lbb:
            float r1 = r7.pivotY
            float r3 = r8.pivotY
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto Lc6
            return r2
        Lc6:
            boolean r1 = r7.clipToOutline
            boolean r3 = r8.clipToOutline
            if (r1 == r3) goto Lcd
            return r2
        Lcd:
            boolean r1 = r7.clipToBounds
            boolean r3 = r8.clipToBounds
            if (r1 == r3) goto Ld4
            return r2
        Ld4:
            float r1 = r7.alpha
            float r3 = r8.alpha
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto Ldf
            return r2
        Ldf:
            androidx.compose.ui.graphics.RenderEffect r1 = r7.renderEffect
            androidx.compose.ui.graphics.RenderEffect r3 = r8.renderEffect
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto Lea
            return r2
        Lea:
            int r1 = r7.compositingStrategy
            int r8 = r8.compositingStrategy
            boolean r8 = androidx.compose.ui.graphics.CompositingStrategy.m3925equalsimpl0(r1, r8)
            if (r8 != 0) goto Lf5
            return r2
        Lf5:
            return r0
    }

    public final float getAlpha() {
            r1 = this;
            float r0 = r1.alpha
            return r0
    }

    public final int getAmbientShadowColor() {
            r1 = this;
            int r0 = r1.ambientShadowColor
            return r0
    }

    public final int getBottom() {
            r1 = this;
            int r0 = r1.bottom
            return r0
    }

    public final float getCameraDistance() {
            r1 = this;
            float r0 = r1.cameraDistance
            return r0
    }

    public final boolean getClipToBounds() {
            r1 = this;
            boolean r0 = r1.clipToBounds
            return r0
    }

    public final boolean getClipToOutline() {
            r1 = this;
            boolean r0 = r1.clipToOutline
            return r0
    }

    /* renamed from: getCompositingStrategy--NrFUSI  reason: not valid java name */
    public final int m5530getCompositingStrategyNrFUSI() {
            r1 = this;
            int r0 = r1.compositingStrategy
            return r0
    }

    public final float getElevation() {
            r1 = this;
            float r0 = r1.elevation
            return r0
    }

    public final int getHeight() {
            r1 = this;
            int r0 = r1.height
            return r0
    }

    public final int getLeft() {
            r1 = this;
            int r0 = r1.left
            return r0
    }

    public final float getPivotX() {
            r1 = this;
            float r0 = r1.pivotX
            return r0
    }

    public final float getPivotY() {
            r1 = this;
            float r0 = r1.pivotY
            return r0
    }

    public final androidx.compose.ui.graphics.RenderEffect getRenderEffect() {
            r1 = this;
            androidx.compose.ui.graphics.RenderEffect r0 = r1.renderEffect
            return r0
    }

    public final int getRight() {
            r1 = this;
            int r0 = r1.right
            return r0
    }

    public final float getRotationX() {
            r1 = this;
            float r0 = r1.rotationX
            return r0
    }

    public final float getRotationY() {
            r1 = this;
            float r0 = r1.rotationY
            return r0
    }

    public final float getRotationZ() {
            r1 = this;
            float r0 = r1.rotationZ
            return r0
    }

    public final float getScaleX() {
            r1 = this;
            float r0 = r1.scaleX
            return r0
    }

    public final float getScaleY() {
            r1 = this;
            float r0 = r1.scaleY
            return r0
    }

    public final int getSpotShadowColor() {
            r1 = this;
            int r0 = r1.spotShadowColor
            return r0
    }

    public final int getTop() {
            r1 = this;
            int r0 = r1.top
            return r0
    }

    public final float getTranslationX() {
            r1 = this;
            float r0 = r1.translationX
            return r0
    }

    public final float getTranslationY() {
            r1 = this;
            float r0 = r1.translationY
            return r0
    }

    public final long getUniqueId() {
            r2 = this;
            long r0 = r2.uniqueId
            return r0
    }

    public final int getWidth() {
            r1 = this;
            int r0 = r1.width
            return r0
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.uniqueId
            int r0 = java.lang.Long.hashCode(r0)
            int r0 = r0 * 31
            int r1 = r2.left
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.top
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.right
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.bottom
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.width
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.height
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.scaleX
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.scaleY
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.translationX
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.translationY
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.elevation
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.ambientShadowColor
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.spotShadowColor
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.rotationZ
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.rotationX
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.rotationY
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.cameraDistance
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.pivotX
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.pivotY
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.clipToOutline
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.clipToBounds
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.alpha
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.graphics.RenderEffect r1 = r2.renderEffect
            if (r1 != 0) goto Ld4
            r1 = 0
            goto Ld8
        Ld4:
            int r1 = r1.hashCode()
        Ld8:
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.compositingStrategy
            int r1 = androidx.compose.ui.graphics.CompositingStrategy.m3926hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    public final void setAlpha(float r1) {
            r0 = this;
            r0.alpha = r1
            return
    }

    public final void setAmbientShadowColor(int r1) {
            r0 = this;
            r0.ambientShadowColor = r1
            return
    }

    public final void setCameraDistance(float r1) {
            r0 = this;
            r0.cameraDistance = r1
            return
    }

    public final void setClipToBounds(boolean r1) {
            r0 = this;
            r0.clipToBounds = r1
            return
    }

    public final void setClipToOutline(boolean r1) {
            r0 = this;
            r0.clipToOutline = r1
            return
    }

    /* renamed from: setCompositingStrategy-aDBOjCE  reason: not valid java name */
    public final void m5531setCompositingStrategyaDBOjCE(int r1) {
            r0 = this;
            r0.compositingStrategy = r1
            return
    }

    public final void setElevation(float r1) {
            r0 = this;
            r0.elevation = r1
            return
    }

    public final void setPivotX(float r1) {
            r0 = this;
            r0.pivotX = r1
            return
    }

    public final void setPivotY(float r1) {
            r0 = this;
            r0.pivotY = r1
            return
    }

    public final void setRenderEffect(androidx.compose.ui.graphics.RenderEffect r1) {
            r0 = this;
            r0.renderEffect = r1
            return
    }

    public final void setRotationX(float r1) {
            r0 = this;
            r0.rotationX = r1
            return
    }

    public final void setRotationY(float r1) {
            r0 = this;
            r0.rotationY = r1
            return
    }

    public final void setRotationZ(float r1) {
            r0 = this;
            r0.rotationZ = r1
            return
    }

    public final void setScaleX(float r1) {
            r0 = this;
            r0.scaleX = r1
            return
    }

    public final void setScaleY(float r1) {
            r0 = this;
            r0.scaleY = r1
            return
    }

    public final void setSpotShadowColor(int r1) {
            r0 = this;
            r0.spotShadowColor = r1
            return
    }

    public final void setTranslationX(float r1) {
            r0 = this;
            r0.translationX = r1
            return
    }

    public final void setTranslationY(float r1) {
            r0 = this;
            r0.translationY = r1
            return
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DeviceRenderNodeData(uniqueId="
            r0.<init>(r1)
            long r1 = r3.uniqueId
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.String r2 = ", left="
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r3.left
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", top="
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r3.top
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", right="
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r3.right
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", bottom="
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r3.bottom
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", width="
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r3.width
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", height="
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r3.height
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", scaleX="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r3.scaleX
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", scaleY="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r3.scaleY
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", translationX="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r3.translationX
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", translationY="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r3.translationY
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", elevation="
            r1.append(r2)
            float r1 = r3.elevation
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.String r2 = ", ambientShadowColor="
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r3.ambientShadowColor
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", spotShadowColor="
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r3.spotShadowColor
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", rotationZ="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r3.rotationZ
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", rotationX="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r3.rotationX
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", rotationY="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r3.rotationY
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", cameraDistance="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r3.cameraDistance
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", pivotX="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r3.pivotX
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", pivotY="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r3.pivotY
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", clipToOutline="
            java.lang.StringBuilder r1 = r1.append(r2)
            boolean r2 = r3.clipToOutline
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", clipToBounds="
            java.lang.StringBuilder r1 = r1.append(r2)
            boolean r2 = r3.clipToBounds
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", alpha="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r3.alpha
            r1.append(r2)
            java.lang.String r1 = ", renderEffect="
            java.lang.StringBuilder r1 = r0.append(r1)
            androidx.compose.ui.graphics.RenderEffect r2 = r3.renderEffect
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", compositingStrategy="
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r3.compositingStrategy
            java.lang.String r2 = androidx.compose.ui.graphics.CompositingStrategy.m3927toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            r2 = 41
            r1.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
    }
}

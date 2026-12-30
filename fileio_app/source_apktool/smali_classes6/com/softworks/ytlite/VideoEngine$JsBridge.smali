.class final Lcom/softworks/ytlite/VideoEngine$JsBridge;
.super Ljava/lang/Object;
.source "VideoEngine.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/softworks/ytlite/VideoEngine;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "JsBridge"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nVideoEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEngine.kt\ncom/softworks/ytlite/VideoEngine$JsBridge\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3874:1\n1#2:3875\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\u000e\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0008H\u0007J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0007J0\u0010\u000c\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00082\u0006\u0010\u000e\u001a\u00020\u00082\u0006\u0010\u000f\u001a\u00020\u00082\u0006\u0010\u0010\u001a\u00020\u00082\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J \u0010\u0013\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00082\u0006\u0010\u000e\u001a\u00020\u00082\u0006\u0010\u0014\u001a\u00020\u0008H\u0007J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u000bH\u0007J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u000bH\u0007J\u0008\u0010\u0019\u001a\u00020\u0004H\u0007J\u0008\u0010\u001a\u001a\u00020\u0004H\u0007J\u0008\u0010\u001b\u001a\u00020\u0004H\u0007J\u0008\u0010\u001c\u001a\u00020\u0004H\u0007J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0012H\u0007J\u0008\u0010\u001f\u001a\u00020\u0004H\u0007\u00a8\u0006 "
    }
    d2 = {
        "Lcom/softworks/ytlite/VideoEngine$JsBridge;",
        "",
        "(Lcom/softworks/ytlite/VideoEngine;)V",
        "heartbeat",
        "",
        "paused",
        "",
        "currentSec",
        "",
        "log",
        "msg",
        "",
        "nativeMove",
        "x",
        "y",
        "x2",
        "y2",
        "steps",
        "",
        "nativeTap",
        "durMs",
        "onBrowseVideoSeen",
        "vid",
        "onDescription",
        "json",
        "onPlayFinished",
        "onPlayStarted",
        "onRelatedTargetFound",
        "onSearchMissed",
        "onTypedSearchDone",
        "gen",
        "onVideoClicked",
        "app_debug"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic this$0:Lcom/softworks/ytlite/VideoEngine;


# direct methods
.method public static synthetic $r8$lambda$1XcsGsBgVAjJTexR6P_aorSOhxQ(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 0

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->onPlayFinished$lambda$9(Lcom/softworks/ytlite/VideoEngine;)V

    return-void
.end method

.method public static synthetic $r8$lambda$7dpShhE44ID3tbGBu_ZwXeEnjfY(Lcom/softworks/ytlite/VideoEngine;IDDDD)V
    .locals 0

    invoke-static/range {p0 .. p9}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->nativeMove$lambda$16(Lcom/softworks/ytlite/VideoEngine;IDDDD)V

    return-void
.end method

.method public static synthetic $r8$lambda$A2DBptHKMucsxG-rzANexy-UTBs(Lcom/softworks/ytlite/VideoEngine;Lcom/softworks/ytlite/VideoEngine$JsBridge;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->onVideoClicked$lambda$2(Lcom/softworks/ytlite/VideoEngine;Lcom/softworks/ytlite/VideoEngine$JsBridge;)V

    return-void
.end method

.method public static synthetic $r8$lambda$D6gPx7K9NEZ9G2pBoSJVomTVM2M(Lcom/softworks/ytlite/VideoEngine;Lcom/softworks/ytlite/VideoEngine$JsBridge;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->onRelatedTargetFound$lambda$12$lambda$11(Lcom/softworks/ytlite/VideoEngine;Lcom/softworks/ytlite/VideoEngine$JsBridge;)V

    return-void
.end method

.method public static synthetic $r8$lambda$HcD5R7_IkuJeR4XULXz57mMYosg(Lcom/softworks/ytlite/VideoEngine;Lkotlin/Pair;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->onSearchMissed$lambda$7$lambda$6(Lcom/softworks/ytlite/VideoEngine;Lkotlin/Pair;)V

    return-void
.end method

.method public static synthetic $r8$lambda$ODUWD06NGzduirhA3JOfSH5AgPM(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;Lcom/softworks/ytlite/VideoEngine$JsBridge;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->onBrowseVideoSeen$lambda$3(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;Lcom/softworks/ytlite/VideoEngine$JsBridge;)V

    return-void
.end method

.method public static synthetic $r8$lambda$hCcNV54BJO8gLFpnesCcLofTEr0(Lcom/softworks/ytlite/VideoEngine;Lcom/softworks/ytlite/VideoEngine$JsBridge;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->onRelatedTargetFound$lambda$12(Lcom/softworks/ytlite/VideoEngine;Lcom/softworks/ytlite/VideoEngine$JsBridge;)V

    return-void
.end method

.method public static synthetic $r8$lambda$lYBLxmO0Tj8sBWhz2Ed823O2khI(Lcom/softworks/ytlite/VideoEngine;Lcom/softworks/ytlite/VideoEngine$JsBridge;Ljava/lang/String;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->onDescription$lambda$0(Lcom/softworks/ytlite/VideoEngine;Lcom/softworks/ytlite/VideoEngine$JsBridge;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic $r8$lambda$mLxqmTYFAIFjRlxbAoXYtTmZZZ8(Lcom/softworks/ytlite/VideoEngine;DDD)V
    .locals 0

    invoke-static/range {p0 .. p6}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->nativeTap$lambda$14(Lcom/softworks/ytlite/VideoEngine;DDD)V

    return-void
.end method

.method public static synthetic $r8$lambda$wHogJMYNTiJdGnKIVSAAJLQhMRQ(Lcom/softworks/ytlite/VideoEngine;Lcom/softworks/ytlite/VideoEngine$JsBridge;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->onSearchMissed$lambda$7(Lcom/softworks/ytlite/VideoEngine;Lcom/softworks/ytlite/VideoEngine$JsBridge;)V

    return-void
.end method

.method public constructor <init>(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 0
    .param p1, "this$0"    # Lcom/softworks/ytlite/VideoEngine;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 2103
    iput-object p1, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static final nativeMove$lambda$16(Lcom/softworks/ytlite/VideoEngine;IDDDD)V
    .locals 23
    .param p0, "this$0"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "$steps"    # I
    .param p2, "$x"    # D
    .param p4, "$y"    # D
    .param p6, "$x2"    # D
    .param p8, "$y2"    # D

    move-object/from16 v1, p0

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v2, 0x8

    new-array v2, v2, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2535
    nop

    .line 2536
    :try_start_0
    invoke-static/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->access$getWebView$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/webkit/WebView;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2537
    .local v0, "wv":Landroid/webkit/WebView;
    :cond_0
    invoke-virtual {v0}, Landroid/webkit/WebView;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    if-nez v2, :cond_1

    return-void

    .line 2538
    :cond_1
    invoke-static/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v2

    iget v2, v2, Landroid/util/DisplayMetrics;->density:F

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    .line 3875
    .local v3, "it":F
    const/4 v4, 0x0

    .line 2538
    .local v4, "$i$a$-takeIf-VideoEngine$JsBridge$nativeMove$1$density$1":I
    const/4 v5, 0x0

    cmpl-float v5, v3, v5

    if-lez v5, :cond_2

    const/4 v5, 0x1

    goto :goto_0

    :cond_2
    const/4 v5, 0x0

    .end local v3    # "it":F
    .end local v4    # "$i$a$-takeIf-VideoEngine$JsBridge$nativeMove$1$density$1":I
    :goto_0
    if-eqz v5, :cond_3

    goto :goto_1

    :cond_3
    const/4 v2, 0x0

    :goto_1
    if-eqz v2, :cond_4

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    goto :goto_2

    :cond_4
    const/high16 v2, 0x3f800000    # 1.0f

    .line 2539
    .local v2, "density":F
    :goto_2
    const/4 v3, 0x2

    const/16 v4, 0xc

    move/from16 v5, p1

    invoke-static {v5, v3, v4}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result v3

    .line 2540
    .local v3, "n":I
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v6

    .line 2542
    .local v6, "now":J
    nop

    .line 2543
    const/4 v12, 0x0

    float-to-double v8, v2

    mul-double v8, v8, p2

    double-to-float v13, v8

    float-to-double v8, v2

    mul-double v8, v8, p4

    double-to-float v14, v8

    const/4 v15, 0x0

    .line 2541
    move-wide v8, v6

    move-wide v10, v6

    invoke-static/range {v8 .. v15}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v4

    .line 2545
    .local v4, "last":Landroid/view/MotionEvent;
    invoke-virtual {v0, v4}, Landroid/webkit/WebView;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 2546
    const/4 v8, 0x1

    .local v8, "i":I
    const-wide/16 v16, 0x8

    if-gt v8, v3, :cond_5

    move v15, v8

    .line 2547
    .end local v8    # "i":I
    .local v15, "i":I
    :goto_3
    sub-double v8, p6, p2

    int-to-double v10, v15

    mul-double/2addr v8, v10

    int-to-double v10, v3

    div-double/2addr v8, v10

    add-double v18, p2, v8

    .line 2548
    .local v18, "fx":D
    sub-double v8, p8, p4

    int-to-double v10, v15

    mul-double/2addr v8, v10

    int-to-double v10, v3

    div-double/2addr v8, v10

    add-double v20, p4, v8

    .line 2550
    .local v20, "fy":D
    int-to-long v8, v15

    mul-long v8, v8, v16

    add-long v10, v6, v8

    .line 2551
    const/4 v12, 0x2

    float-to-double v8, v2

    mul-double v8, v8, v18

    double-to-float v13, v8

    float-to-double v8, v2

    mul-double v8, v8, v20

    double-to-float v14, v8

    const/16 v22, 0x0

    .line 2549
    move-wide v8, v6

    move v5, v15

    .end local v15    # "i":I
    .local v5, "i":I
    move/from16 v15, v22

    invoke-static/range {v8 .. v15}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v8

    .line 2553
    .local v8, "e":Landroid/view/MotionEvent;
    invoke-virtual {v0, v8}, Landroid/webkit/WebView;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 2554
    invoke-virtual {v8}, Landroid/view/MotionEvent;->recycle()V

    .line 2546
    .end local v8    # "e":Landroid/view/MotionEvent;
    .end local v18    # "fx":D
    .end local v20    # "fy":D
    if-eq v5, v3, :cond_5

    add-int/lit8 v15, v5, 0x1

    move/from16 v5, p1

    .end local v5    # "i":I
    .restart local v15    # "i":I
    goto :goto_3

    .line 2557
    .end local v15    # "i":I
    :cond_5
    add-int/lit8 v5, v3, 0x1

    int-to-long v8, v5

    mul-long v8, v8, v16

    add-long v10, v6, v8

    .line 2558
    const/4 v12, 0x1

    float-to-double v8, v2

    mul-double v8, v8, p6

    double-to-float v13, v8

    float-to-double v8, v2

    mul-double v8, v8, p8

    double-to-float v14, v8

    const/4 v15, 0x0

    .line 2556
    move-wide v8, v6

    invoke-static/range {v8 .. v15}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v5

    .line 2560
    .local v5, "up":Landroid/view/MotionEvent;
    invoke-virtual {v0, v5}, Landroid/webkit/WebView;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 2561
    invoke-virtual {v5}, Landroid/view/MotionEvent;->recycle()V

    .line 2562
    invoke-virtual {v4}, Landroid/view/MotionEvent;->recycle()V

    .line 2563
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "nativeMove ("

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v8

    const-string v9, " steps) trusted"

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v1, v8}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .end local v0    # "wv":Landroid/webkit/WebView;
    .end local v2    # "density":F
    .end local v3    # "n":I
    .end local v4    # "last":Landroid/view/MotionEvent;
    .end local v5    # "up":Landroid/view/MotionEvent;
    .end local v6    # "now":J
    goto :goto_4

    .line 2564
    :catchall_0
    move-exception v0

    .line 2565
    .local v0, "t":Ljava/lang/Throwable;
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "nativeMove failed: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2567
    .end local v0    # "t":Ljava/lang/Throwable;
    :goto_4
    return-void

    :array_0
    .array-data 1
        0x5t
        -0x80t
        -0x5et
        0x2ct
        0x7ct
        0x52t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x71t
        -0x18t
        -0x35t
        0x5ft
        0x58t
        0x62t
        0x6bt
        -0x27t
    .end array-data
.end method

.method private static final nativeTap$lambda$14(Lcom/softworks/ytlite/VideoEngine;DDD)V
    .locals 22
    .param p0, "this$0"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "$x"    # D
    .param p3, "$y"    # D
    .param p5, "$durMs"    # D

    move-object/from16 v1, p0

    move-wide/from16 v2, p1

    move-wide/from16 v4, p3

    const-string v0, ","

    const/4 v6, 0x6

    new-array v6, v6, [B

    fill-array-data v6, :array_0

    const/16 v7, 0x8

    new-array v7, v7, [B

    fill-array-data v7, :array_1

    invoke-static {v6, v7}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    invoke-static {v1, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2495
    nop

    .line 2496
    :try_start_0
    invoke-static/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->access$getWebView$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/webkit/WebView;

    move-result-object v6

    if-nez v6, :cond_0

    return-void

    .line 2497
    .local v6, "wv":Landroid/webkit/WebView;
    :cond_0
    invoke-virtual {v6}, Landroid/webkit/WebView;->getParent()Landroid/view/ViewParent;

    move-result-object v7

    if-nez v7, :cond_1

    return-void

    .line 2507
    :cond_1
    invoke-static/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v7

    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    invoke-virtual {v7}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v7

    iget v7, v7, Landroid/util/DisplayMetrics;->density:F

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    move-object v8, v7

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    .line 3875
    .local v8, "it":F
    const/4 v9, 0x0

    .line 2507
    .local v9, "$i$a$-takeIf-VideoEngine$JsBridge$nativeTap$1$density$1":I
    const/4 v10, 0x0

    cmpl-float v10, v8, v10

    if-lez v10, :cond_2

    const/4 v10, 0x1

    goto :goto_0

    :cond_2
    const/4 v10, 0x0

    .end local v8    # "it":F
    .end local v9    # "$i$a$-takeIf-VideoEngine$JsBridge$nativeTap$1$density$1":I
    :goto_0
    if-eqz v10, :cond_3

    goto :goto_1

    :cond_3
    const/4 v7, 0x0

    :goto_1
    if-eqz v7, :cond_4

    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    move-result v7

    goto :goto_2

    :cond_4
    const/high16 v7, 0x3f800000    # 1.0f

    .line 2508
    .local v7, "density":F
    :goto_2
    float-to-double v8, v7

    mul-double/2addr v8, v2

    double-to-float v8, v8

    .line 2509
    .local v8, "px":F
    float-to-double v9, v7

    mul-double/2addr v9, v4

    double-to-float v9, v9

    .line 2510
    .local v9, "py":F
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v10

    move-wide/from16 v18, v10

    .line 2512
    .local v18, "now":J
    nop

    .line 2513
    const/4 v14, 0x0

    const/16 v17, 0x0

    .line 2511
    move-wide/from16 v12, v18

    move v15, v8

    move/from16 v16, v9

    invoke-static/range {v10 .. v17}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v10

    move-object v15, v10

    .line 2515
    .local v15, "down":Landroid/view/MotionEvent;
    invoke-virtual {v6, v15}, Landroid/webkit/WebView;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 2516
    invoke-virtual {v15}, Landroid/view/MotionEvent;->recycle()V

    .line 2518
    move-wide/from16 v12, p5

    double-to-long v10, v12

    add-long v16, v18, v10

    .line 2519
    const/4 v14, 0x1

    const/16 v20, 0x0

    .line 2517
    move-wide/from16 v10, v18

    move-wide/from16 v12, v16

    move-object/from16 v21, v15

    .end local v15    # "down":Landroid/view/MotionEvent;
    .local v21, "down":Landroid/view/MotionEvent;
    move v15, v8

    move/from16 v16, v9

    move/from16 v17, v20

    invoke-static/range {v10 .. v17}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v10

    .line 2521
    .local v10, "up":Landroid/view/MotionEvent;
    invoke-virtual {v6, v10}, Landroid/webkit/WebView;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 2522
    invoke-virtual {v10}, Landroid/view/MotionEvent;->recycle()V

    .line 2523
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    const-string v12, "nativeTap(css="

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v4, v5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-result-object v11

    const-string v12, " \u2192 px="

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v11, ") trusted"

    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .end local v6    # "wv":Landroid/webkit/WebView;
    .end local v7    # "density":F
    .end local v8    # "px":F
    .end local v9    # "py":F
    .end local v10    # "up":Landroid/view/MotionEvent;
    .end local v18    # "now":J
    .end local v21    # "down":Landroid/view/MotionEvent;
    goto :goto_3

    .line 2524
    :catchall_0
    move-exception v0

    .line 2525
    .local v0, "t":Ljava/lang/Throwable;
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v6

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "nativeTap failed: "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v1, v6}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2527
    .end local v0    # "t":Ljava/lang/Throwable;
    :goto_3
    return-void

    :array_0
    .array-data 1
        -0x6ft
        0x16t
        -0x66t
        -0x5dt
        0x6at
        0x1ct
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x1bt
        0x7et
        -0xdt
        -0x30t
        0x4et
        0x2ct
        0x4ft
        -0x6et
    .end array-data
.end method

.method private static final onBrowseVideoSeen$lambda$3(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;Lcom/softworks/ytlite/VideoEngine$JsBridge;)V
    .locals 4
    .param p0, "this$0"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "$vid"    # Ljava/lang/String;
    .param p2, "this$1"    # Lcom/softworks/ytlite/VideoEngine$JsBridge;

    const/4 v0, 0x6

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v1, 0x4

    new-array v1, v1, [B

    fill-array-data v1, :array_2

    new-array v3, v2, [B

    fill-array-data v3, :array_3

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v1, v2, [B

    fill-array-data v1, :array_5

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2215
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getBrowseMode$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 2216
    :cond_0
    move-object v0, p1

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v1, 0x14

    if-gt v0, v1, :cond_1

    .line 2217
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getBrowseSeenVideos$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/HashSet;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 2218
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getBrowseSeenVideos$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/HashSet;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/HashSet;->size()I

    move-result v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "browse seen video "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " ("

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " unique so far)"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->log(Ljava/lang/String;)V

    .line 2220
    :cond_1
    return-void

    nop

    :array_0
    .array-data 1
        -0x50t
        0x29t
        0x2dt
        0x35t
        0x2et
        -0x79t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x3ct
        0x41t
        0x44t
        0x46t
        0xat
        -0x49t
        -0x24t
        -0x4dt
    .end array-data

    :array_2
    .array-data 1
        -0x47t
        0x23t
        0x6bt
        0x73t
    .end array-data

    :array_3
    .array-data 1
        -0x63t
        0x55t
        0x2t
        0x17t
        -0x2ft
        0x17t
        -0x61t
        -0x46t
    .end array-data

    :array_4
    .array-data 1
        0x73t
        -0x7at
        -0x22t
        -0x4at
        0x6dt
        0x29t
    .end array-data

    nop

    :array_5
    .array-data 1
        0x7t
        -0x12t
        -0x49t
        -0x3bt
        0x49t
        0x18t
        -0x58t
        -0xbt
    .end array-data
.end method

.method private static final onDescription$lambda$0(Lcom/softworks/ytlite/VideoEngine;Lcom/softworks/ytlite/VideoEngine$JsBridge;Ljava/lang/String;)V
    .locals 19
    .param p0, "this$0"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "this$1"    # Lcom/softworks/ytlite/VideoEngine$JsBridge;
    .param p2, "$json"    # Ljava/lang/String;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    const/4 v0, 0x6

    new-array v4, v0, [B

    fill-array-data v4, :array_0

    const/16 v5, 0x8

    new-array v6, v5, [B

    fill-array-data v6, :array_1

    invoke-static {v4, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v4, v5, [B

    fill-array-data v4, :array_3

    invoke-static {v0, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x5

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v4, v5, [B

    fill-array-data v4, :array_5

    invoke-static {v0, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2108
    nop

    .line 2113
    const/4 v4, 0x0

    const/4 v6, 0x2

    const/4 v7, 0x0

    :try_start_0
    sget-object v8, Lcom/softworks/ytlite/SearchKeywords;->INSTANCE:Lcom/softworks/ytlite/SearchKeywords;

    invoke-static/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->access$currentTargetKeywords(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/List;

    move-result-object v9

    invoke-static/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->access$buildDeviceSeed(Lcom/softworks/ytlite/VideoEngine;)J

    move-result-wide v10

    sget-object v0, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    invoke-static/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v12

    invoke-virtual {v0, v12}, Lcom/softworks/ytlite/Heartbeat;->keywordIndex(Landroid/content/Context;)I

    move-result v12

    sget-object v0, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    invoke-static/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v13

    invoke-virtual {v0, v13}, Lcom/softworks/ytlite/Heartbeat;->usedKeywords(Landroid/content/Context;)Ljava/util/Set;

    move-result-object v13

    invoke-static/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v14

    invoke-virtual/range {v8 .. v14}, Lcom/softworks/ytlite/SearchKeywords;->nextTargetKeyword(Ljava/util/List;JILjava/util/Set;Landroid/content/Context;)Lkotlin/Pair;

    move-result-object v0

    .line 2114
    .local v0, "kw":Lkotlin/Pair;
    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/CharSequence;

    invoke-static {v8}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v9, 0x1

    xor-int/2addr v8, v9

    const-string v10, "\""

    const-string v11, ": \""

    if-eqz v8, :cond_0

    .line 2115
    :try_start_1
    sget-object v8, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    invoke-static/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v9

    invoke-virtual {v8, v9}, Lcom/softworks/ytlite/Heartbeat;->advanceKeywordIndex(Landroid/content/Context;)V

    .line 2117
    sget-object v8, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    invoke-static/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v9

    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/String;

    invoke-virtual {v8, v9, v12}, Lcom/softworks/ytlite/Heartbeat;->markKeywordUsed(Landroid/content/Context;Ljava/lang/String;)V

    .line 2118
    invoke-virtual {v0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v8

    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v9

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    const-string v13, "search line source=keyword_pool #"

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v12

    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v2, v8}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->log(Ljava/lang/String;)V

    .line 2119
    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-static {v1, v8, v7, v6, v4}, Lcom/softworks/ytlite/VideoEngine;->loadSearchFor$default(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 2120
    return-void

    .line 2130
    :cond_0
    sget-object v12, Lcom/softworks/ytlite/SearchKeywords;->INSTANCE:Lcom/softworks/ytlite/SearchKeywords;

    invoke-static/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->access$currentTargetKeywords(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/List;

    move-result-object v13

    invoke-static/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->access$buildDeviceSeed(Lcom/softworks/ytlite/VideoEngine;)J

    move-result-wide v14

    sget-object v8, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    invoke-static/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v5

    invoke-virtual {v8, v5}, Lcom/softworks/ytlite/Heartbeat;->keywordIndex(Landroid/content/Context;)I

    move-result v16

    invoke-static {}, Lkotlin/collections/SetsKt;->emptySet()Ljava/util/Set;

    move-result-object v17

    invoke-static/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v18

    invoke-virtual/range {v12 .. v18}, Lcom/softworks/ytlite/SearchKeywords;->nextTargetKeyword(Ljava/util/List;JILjava/util/Set;Landroid/content/Context;)Lkotlin/Pair;

    move-result-object v5

    .line 2131
    .local v5, "recycled":Lkotlin/Pair;
    invoke-virtual {v5}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/CharSequence;

    invoke-static {v8}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v8

    xor-int/2addr v8, v9

    if-eqz v8, :cond_1

    .line 2132
    sget-object v8, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    invoke-static/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v9

    invoke-virtual {v8, v9}, Lcom/softworks/ytlite/Heartbeat;->advanceKeywordIndex(Landroid/content/Context;)V

    .line 2133
    sget-object v8, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    invoke-static/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v9

    invoke-virtual {v5}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    invoke-virtual {v8, v9, v10}, Lcom/softworks/ytlite/Heartbeat;->markKeywordUsed(Landroid/content/Context;Ljava/lang/String;)V

    .line 2134
    invoke-virtual {v5}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v8

    invoke-virtual {v5}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v9

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v12, "search line source=keyword_recycle #"

    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v8

    const-string v9, "\" (pool refill)"

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v2, v8}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->log(Ljava/lang/String;)V

    .line 2135
    invoke-virtual {v5}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-static {v1, v8, v7, v6, v4}, Lcom/softworks/ytlite/VideoEngine;->loadSearchFor$default(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 2136
    return-void

    .line 2140
    :cond_1
    new-instance v8, Lorg/json/JSONObject;

    invoke-direct {v8, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 2141
    .local v8, "obj":Lorg/json/JSONObject;
    const/4 v11, 0x4

    new-array v11, v11, [B

    fill-array-data v11, :array_6

    const/16 v12, 0x8

    new-array v13, v12, [B

    fill-array-data v13, :array_7

    invoke-static {v11, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v11

    const-string v12, ""

    invoke-virtual {v8, v11, v12}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    const/16 v12, 0xe

    new-array v12, v12, [B

    fill-array-data v12, :array_8

    const/16 v13, 0x8

    new-array v14, v13, [B

    fill-array-data v14, :array_9

    invoke-static {v12, v14}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12

    invoke-static {v11, v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1, v11}, Lcom/softworks/ytlite/VideoEngine;->access$setDescriptionCache$p(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2142
    invoke-static/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->access$getDescriptionCache$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v11

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    const-string v13, "description length="

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v12

    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v2, v11}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->log(Ljava/lang/String;)V

    .line 2144
    invoke-static/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->access$getDescriptionCache$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v11

    check-cast v11, Ljava/lang/CharSequence;

    invoke-interface {v11}, Ljava/lang/CharSequence;->length()I

    move-result v11

    if-nez v11, :cond_2

    goto :goto_0

    :cond_2
    move v9, v7

    :goto_0
    if-eqz v9, :cond_3

    .line 2145
    const/16 v9, 0x30

    new-array v9, v9, [B

    fill-array-data v9, :array_a

    const/16 v11, 0x8

    new-array v12, v11, [B

    fill-array-data v12, :array_b

    invoke-static {v9, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v2, v9}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->log(Ljava/lang/String;)V

    .line 2146
    invoke-static/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->access$targetId(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v9

    goto :goto_1

    .line 2148
    :cond_3
    invoke-static/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->access$getDescriptionCache$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v9

    const/16 v11, 0x78

    invoke-static {v9, v11}, Lkotlin/text/StringsKt;->take(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v12

    const-string v13, "\n"

    const-string v14, " "

    const/4 v15, 0x0

    const/16 v16, 0x4

    const/16 v17, 0x0

    invoke-static/range {v12 .. v17}, Lkotlin/text/StringsKt;->replace$default(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    .line 2149
    .local v9, "preview":Ljava/lang/String;
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    const-string v12, "description preview: "

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v2, v11}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->log(Ljava/lang/String;)V

    .line 2150
    invoke-static/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->access$getDescriptionCache$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v11

    invoke-static {v1, v11}, Lcom/softworks/ytlite/VideoEngine;->access$pickSearchLine(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    move-object v9, v11

    .line 2144
    .end local v9    # "preview":Ljava/lang/String;
    :goto_1
    nop

    .line 2152
    .local v9, "searchLine":Ljava/lang/String;
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    const-string v12, "search line selected: \""

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v2, v10}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->log(Ljava/lang/String;)V

    .line 2153
    invoke-static {v1, v9, v7, v6, v4}, Lcom/softworks/ytlite/VideoEngine;->loadSearchFor$default(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;ZILjava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .end local v0    # "kw":Lkotlin/Pair;
    .end local v5    # "recycled":Lkotlin/Pair;
    .end local v8    # "obj":Lorg/json/JSONObject;
    .end local v9    # "searchLine":Ljava/lang/String;
    goto :goto_2

    .line 2154
    :catchall_0
    move-exception v0

    .line 2155
    .local v0, "t":Ljava/lang/Throwable;
    const/16 v5, 0x18

    new-array v5, v5, [B

    fill-array-data v5, :array_c

    const/16 v8, 0x8

    new-array v8, v8, [B

    fill-array-data v8, :array_d

    invoke-static {v5, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-static {v1, v5, v0}, Lcom/softworks/ytlite/VideoEngine;->access$logErr(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 2156
    invoke-static/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->access$targetId(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v1, v5, v7, v6, v4}, Lcom/softworks/ytlite/VideoEngine;->loadSearchFor$default(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 2158
    .end local v0    # "t":Ljava/lang/Throwable;
    :goto_2
    return-void

    nop

    :array_0
    .array-data 1
        -0x53t
        -0x16t
        -0x74t
        -0x22t
        0x52t
        -0x22t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x27t
        -0x7et
        -0x1bt
        -0x53t
        0x76t
        -0x12t
        0x1ft
        0x6bt
    .end array-data

    :array_2
    .array-data 1
        -0x40t
        -0x20t
        -0x4t
        0x48t
        0x64t
        -0x45t
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x4ct
        -0x78t
        -0x6bt
        0x3bt
        0x40t
        -0x76t
        -0x1ft
        0x6ct
    .end array-data

    :array_4
    .array-data 1
        -0x55t
        0x2at
        -0x24t
        0x1t
        0x28t
    .end array-data

    nop

    :array_5
    .array-data 1
        -0x71t
        0x40t
        -0x51t
        0x6et
        0x46t
        -0x3at
        -0x59t
        -0x9t
    .end array-data

    :array_6
    .array-data 1
        0x4t
        -0x53t
        0x5dt
        -0x1ct
    .end array-data

    :array_7
    .array-data 1
        0x60t
        -0x38t
        0x2et
        -0x79t
        -0x41t
        -0x3ct
        -0x63t
        -0x5bt
    .end array-data

    :array_8
    .array-data 1
        -0x76t
        -0x74t
        0x7et
        0x25t
        0x6bt
        0x6dt
        0x3ct
        -0x54t
        -0x7et
        -0x2ct
        0x24t
        0x58t
        0x31t
        0x36t
    .end array-data

    nop

    :array_9
    .array-data 1
        -0x1bt
        -0x4t
        0xat
        0x76t
        0x1ft
        0x1ft
        0x55t
        -0x3et
    .end array-data

    :array_a
    .array-data 1
        0x64t
        0x3at
        0x50t
        0x31t
        -0x3ct
        0x5ft
        -0x69t
        -0x55t
        0x69t
        0x30t
        0x4dt
        0x72t
        -0x2dt
        0x5bt
        -0x69t
        -0x55t
        0x79t
        0x7ft
        -0x3ft
        -0x2et
        0x25t
        0x16t
        -0x6et
        -0x54t
        0x69t
        0x31t
        0x44t
        0x72t
        -0x40t
        0x5ft
        -0x7dt
        -0x46t
        0x6ft
        0x7ft
        0x4at
        0x36t
        -0x6at
        0x57t
        -0x6ct
        -0x1t
        0x66t
        0x3et
        0x4ft
        0x3et
        -0x2ct
        0x57t
        -0x7ct
        -0x4ct
    .end array-data

    :array_b
    .array-data 1
        0x0t
        0x5ft
        0x23t
        0x52t
        -0x4at
        0x36t
        -0x19t
        -0x21t
    .end array-data

    :array_c
    .array-data 1
        0x62t
        0x5at
        -0xet
        0x10t
        -0x11t
        0x55t
        -0xdt
        -0x2dt
        0x7dt
        0x40t
        -0x21t
        0x1at
        -0xet
        0x16t
        -0xft
        -0x25t
        0x7ft
        0x47t
        -0x2dt
        0x55t
        -0x6t
        0x57t
        -0x18t
        -0x2at
    .end array-data

    :array_d
    .array-data 1
        0xdt
        0x34t
        -0x4at
        0x75t
        -0x64t
        0x36t
        -0x7ft
        -0x46t
    .end array-data
.end method

.method private static final onPlayFinished$lambda$9(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 10
    .param p0, "this$0"    # Lcom/softworks/ytlite/VideoEngine;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2340
    const/16 v0, 0xd

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v2, v1, [B

    fill-array-data v2, :array_3

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2341
    const/16 v0, 0xc

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v2, v1, [B

    fill-array-data v2, :array_5

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->access$dumpState(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2342
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getPlaying$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v0

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 2349
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getPostTargetMode$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v0

    const/16 v2, 0x3e

    if-eqz v0, :cond_0

    .line 2350
    new-array v0, v2, [B

    fill-array-data v0, :array_6

    new-array v1, v1, [B

    fill-array-data v1, :array_7

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2351
    return-void

    .line 2356
    :cond_0
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getPlayedOnce$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    .line 2357
    .local v0, "hadPlay":Z
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getPlayedOnce$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v3

    const/4 v4, 0x1

    invoke-virtual {v3, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 2363
    if-eqz v0, :cond_2

    .line 2364
    const/16 v3, 0x36

    new-array v3, v3, [B

    fill-array-data v3, :array_8

    new-array v5, v1, [B

    fill-array-data v5, :array_9

    invoke-static {v3, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-static {p0, v3}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2365
    invoke-virtual {p0, v4}, Lcom/softworks/ytlite/VideoEngine;->setTargetPlayedFull(Z)V

    .line 2369
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getProfile$p(Lcom/softworks/ytlite/VideoEngine;)Lcom/softworks/ytlite/WatchProfile;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Lcom/softworks/ytlite/WatchProfile;->getWatchMs()J

    move-result-wide v5

    .line 3875
    .local v5, "it":J
    const/4 v3, 0x0

    .line 2369
    .local v3, "$i$a$-let-VideoEngine$JsBridge$onPlayFinished$1$ws$1":I
    const-wide/16 v7, 0x3e8

    div-long/2addr v5, v7

    .end local v3    # "$i$a$-let-VideoEngine$JsBridge$onPlayFinished$1$ws$1":I
    .end local v5    # "it":J
    goto :goto_0

    :cond_1
    const-wide/16 v5, 0x0

    .line 2370
    .local v5, "ws":J
    :goto_0
    nop

    .line 2371
    :try_start_0
    sget-object v3, Lcom/softworks/ytlite/UsageSync;->INSTANCE:Lcom/softworks/ytlite/UsageSync;

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v7

    invoke-virtual {v3, v7, v5, v6}, Lcom/softworks/ytlite/UsageSync;->reportPlay(Landroid/content/Context;J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    .line 2372
    :catchall_0
    move-exception v3

    .line 2373
    .local v3, "t":Ljava/lang/Throwable;
    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v7

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "firebase reportPlay failed: "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {p0, v7}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2380
    .end local v3    # "t":Ljava/lang/Throwable;
    .end local v5    # "ws":J
    :cond_2
    :goto_1
    if-eqz v0, :cond_4

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getCurrentFresh$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v3

    if-eqz v3, :cond_4

    .line 2381
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$targetId(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v3

    .line 2382
    .local v3, "vid":Ljava/lang/String;
    move-object v5, v3

    check-cast v5, Ljava/lang/CharSequence;

    invoke-static {v5}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v5

    xor-int/2addr v5, v4

    if-eqz v5, :cond_3

    sget-object v5, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v6

    invoke-virtual {v5, v6, v3}, Lcom/softworks/ytlite/Heartbeat;->markVidPlayed(Landroid/content/Context;Ljava/lang/String;)V

    .line 2383
    :cond_3
    sget-object v5, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v6

    invoke-virtual {v5, v6}, Lcom/softworks/ytlite/Heartbeat;->markFullWatchFinished(Landroid/content/Context;)V

    .line 2390
    .end local v3    # "vid":Ljava/lang/String;
    :cond_4
    if-eqz v0, :cond_5

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getPostTargetMode$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v3

    if-nez v3, :cond_5

    .line 2391
    const/16 v2, 0x4a

    new-array v2, v2, [B

    fill-array-data v2, :array_a

    new-array v1, v1, [B

    fill-array-data v1, :array_b

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p0, v1}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2392
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$startPostTargetBrowse(Lcom/softworks/ytlite/VideoEngine;)V

    goto :goto_2

    .line 2393
    :cond_5
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getPostTargetMode$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v3

    if-eqz v3, :cond_6

    .line 2398
    new-array v2, v2, [B

    fill-array-data v2, :array_c

    new-array v1, v1, [B

    fill-array-data v1, :array_d

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p0, v1}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    goto :goto_2

    .line 2400
    :cond_6
    invoke-static {p0, v4}, Lcom/softworks/ytlite/VideoEngine;->access$finishCycle(Lcom/softworks/ytlite/VideoEngine;Z)V

    .line 2402
    :goto_2
    return-void

    :array_0
    .array-data 1
        -0x76t
        0x5et
        -0x58t
        0x6bt
        0x24t
        -0x7dt
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x2t
        0x36t
        -0x3ft
        0x18t
        0x0t
        -0x4dt
        0x50t
        0x79t
    .end array-data

    :array_2
    .array-data 1
        -0x50t
        -0x2dt
        -0x18t
        -0x39t
        -0x57t
        -0x1et
        -0x46t
        0x28t
        -0x57t
        -0x34t
        -0x1ft
        -0x25t
        -0x33t
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x20t
        -0x61t
        -0x57t
        -0x62t
        -0x77t
        -0x5ct
        -0xdt
        0x66t
    .end array-data

    :array_4
    .array-data 1
        -0x36t
        0x5at
        -0x34t
        0x0t
        -0x58t
        0x2bt
        -0x77t
        0x50t
        -0x37t
        0x5et
        -0x38t
        0x1dt
    .end array-data

    :array_5
    .array-data 1
        -0x46t
        0x36t
        -0x53t
        0x79t
        -0x12t
        0x42t
        -0x19t
        0x39t
    .end array-data

    :array_6
    .array-data 1
        -0x2ct
        0xct
        0x59t
        0x5ft
        -0x39t
        -0x79t
        0x42t
        0x42t
        -0x3dt
        0x6t
        0x5et
        0xbt
        -0x62t
        -0x6et
        0x4at
        0x5ct
        -0x62t
        0x43t
        0x59t
        0x5ft
        -0x68t
        -0x6et
        0x5at
        0x10t
        -0x35t
        0xdt
        0x7at
        0x47t
        -0x75t
        -0x76t
        0x65t
        0x59t
        -0x36t
        0xat
        0x59t
        0x43t
        -0x71t
        -0x69t
        0x3t
        0x54t
        -0x2ft
        0x11t
        0x43t
        0x45t
        -0x73t
        -0x2dt
        0x57t
        0x51t
        -0x33t
        0xft
        0xat
        -0x37t
        0x6at
        0x60t
        0x3t
        0x59t
        -0x3dt
        0xdt
        0x45t
        0x59t
        -0x71t
        -0x69t
    .end array-data

    nop

    :array_7
    .array-data 1
        -0x5ct
        0x63t
        0x2at
        0x2bt
        -0x16t
        -0xdt
        0x23t
        0x30t
    .end array-data

    :array_8
    .array-data 1
        0x6t
        0x48t
        0x55t
        -0x69t
        0x29t
        -0x6et
        0x41t
        -0x4ct
        0x1et
        0x48t
        0x5et
        -0x6bt
        0x28t
        -0x3at
        0x15t
        -0x55t
        0x52t
        0x4ft
        0x52t
        -0x64t
        0x20t
        -0x3at
        0x16t
        -0x5bt
        0x6t
        0x4at
        0x4ft
        -0x30t
        0x38t
        -0x79t
        0x13t
        -0x5dt
        0x17t
        0x5dt
        0x7t
        0x12t
        -0x34t
        0x75t
        0x41t
        -0x5ft
        0x1ct
        0x4et
        0x4et
        -0x62t
        0x29t
        -0x3at
        0xct
        -0x5bt
        0xbt
        0x9t
        0x54t
        -0x7ct
        0x23t
        -0x6at
    .end array-data

    nop

    :array_9
    .array-data 1
        0x72t
        0x29t
        0x27t
        -0x10t
        0x4ct
        -0x1at
        0x61t
        -0x3ct
    .end array-data

    :array_a
    .array-data 1
        0x1ft
        0x46t
        -0x3dt
        0x72t
        -0x34t
        -0x80t
        0x62t
        0xdt
        0x8t
        0x4ct
        -0x3ct
        0x26t
        -0x6bt
        -0x6bt
        0x6at
        0x13t
        0x55t
        0x9t
        -0x40t
        0x6at
        -0x80t
        -0x73t
        0x6at
        0x11t
        0x8t
        0x9t
        -0x7ct
        -0x1ct
        0x61t
        0x67t
        0x36t
        0x5ft
        0x1dt
        0x48t
        -0x22t
        0x62t
        -0x72t
        -0x67t
        0x23t
        0x9t
        0x6t
        0x4dt
        -0x2bt
        0x69t
        -0x6et
        -0x2ct
        0x2bt
        0x14t
        0xat
        0x50t
        -0x39t
        0x69t
        -0x6dt
        -0x70t
        0x23t
        0xct
        0xat
        0x48t
        -0x3et
        0x65t
        -0x77t
        -0x23t
        0x23t
        0x1dt
        0xat
        0x4ft
        -0x21t
        0x74t
        -0x7ct
        -0x2ct
        0x70t
        0xbt
        0x0t
        0x59t
    .end array-data

    nop

    :array_b
    .array-data 1
        0x6ft
        0x29t
        -0x50t
        0x6t
        -0x1ft
        -0xct
        0x3t
        0x7ft
    .end array-data

    :array_c
    .array-data 1
        0x67t
        -0x26t
        -0x14t
        -0x39t
        -0x6ct
        0xft
        0x3at
        0x46t
        0x70t
        -0x30t
        -0x15t
        -0x6dt
        -0x33t
        0x1at
        0x32t
        0x58t
        0x2dt
        -0x6bt
        -0x14t
        -0x39t
        -0x35t
        0x1at
        0x22t
        0x14t
        0x78t
        -0x25t
        -0x31t
        -0x21t
        -0x28t
        0x2t
        0x1dt
        0x5dt
        0x79t
        -0x24t
        -0x14t
        -0x25t
        -0x24t
        0x1ft
        0x7bt
        0x50t
        0x62t
        -0x39t
        -0xat
        -0x23t
        -0x22t
        0x5bt
        0x2ft
        0x55t
        0x7et
        -0x27t
        -0x41t
        0x51t
        0x39t
        -0x18t
        0x7bt
        0x5dt
        0x70t
        -0x25t
        -0x10t
        -0x3ft
        -0x24t
        0x1ft
    .end array-data

    nop

    :array_d
    .array-data 1
        0x17t
        -0x4bt
        -0x61t
        -0x4dt
        -0x47t
        0x7bt
        0x5bt
        0x34t
    .end array-data
.end method

.method private static final onRelatedTargetFound$lambda$12(Lcom/softworks/ytlite/VideoEngine;Lcom/softworks/ytlite/VideoEngine$JsBridge;)V
    .locals 4
    .param p0, "this$0"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "this$1"    # Lcom/softworks/ytlite/VideoEngine$JsBridge;

    const/4 v0, 0x6

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v1, v2, [B

    fill-array-data v1, :array_3

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2455
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getBrowseMode$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 2456
    const/16 v0, 0x39

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v1, v2, [B

    fill-array-data v1, :array_5

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->log(Ljava/lang/String;)V

    .line 2457
    return-void

    .line 2459
    :cond_0
    const/16 v0, 0x3f

    new-array v0, v0, [B

    fill-array-data v0, :array_6

    new-array v1, v2, [B

    fill-array-data v1, :array_7

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->log(Ljava/lang/String;)V

    .line 2460
    const/16 v0, 0x12

    new-array v0, v0, [B

    fill-array-data v0, :array_8

    new-array v1, v2, [B

    fill-array-data v1, :array_9

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->access$dumpState(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2464
    const-string v0, ""

    invoke-static {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->access$setCurrentKeyword$p(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2465
    const/4 v0, 0x1

    invoke-static {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->access$setBrowseWatchCancelled$p(Lcom/softworks/ytlite/VideoEngine;Z)V

    .line 2466
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getBrowseWatchTask$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/Runnable;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 3875
    .local v0, "it":Ljava/lang/Runnable;
    const/4 v1, 0x0

    .line 2466
    .local v1, "$i$a$-let-VideoEngine$JsBridge$onRelatedTargetFound$1$1":I
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getMainHandler$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/os/Handler;

    move-result-object v2

    invoke-virtual {v2, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 2467
    .end local v0    # "it":Ljava/lang/Runnable;
    .end local v1    # "$i$a$-let-VideoEngine$JsBridge$onRelatedTargetFound$1$1":I
    :cond_1
    const/4 v0, 0x0

    invoke-static {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->access$setBrowseWatchTask$p(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/Runnable;)V

    .line 2468
    const/4 v0, 0x0

    invoke-static {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->access$setExpectBrowseWatch$p(Lcom/softworks/ytlite/VideoEngine;Z)V

    .line 2472
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getMainHandler$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/os/Handler;

    move-result-object v0

    new-instance v1, Lcom/softworks/ytlite/VideoEngine$JsBridge$$ExternalSyntheticLambda8;

    invoke-direct {v1, p0, p1}, Lcom/softworks/ytlite/VideoEngine$JsBridge$$ExternalSyntheticLambda8;-><init>(Lcom/softworks/ytlite/VideoEngine;Lcom/softworks/ytlite/VideoEngine$JsBridge;)V

    .line 2480
    nop

    .line 2472
    const-wide/16 v2, 0x2710

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 2481
    return-void

    :array_0
    .array-data 1
        -0x78t
        0x67t
        0x4at
        0x3bt
        0x7t
        0xct
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x4t
        0xft
        0x23t
        0x48t
        0x23t
        0x3ct
        0x5et
        -0x77t
    .end array-data

    :array_2
    .array-data 1
        0x4dt
        -0x48t
        0x50t
        -0x4et
        -0x6ct
        0x70t
    .end array-data

    nop

    :array_3
    .array-data 1
        0x39t
        -0x30t
        0x39t
        -0x3ft
        -0x50t
        0x41t
        0x26t
        -0x63t
    .end array-data

    :array_4
    .array-data 1
        0xet
        0x3et
        0x7ft
        -0xbt
        0x5at
        -0x2t
        -0x5et
        -0x65t
        0x5t
        0x4t
        0x4ct
        -0x1et
        0x51t
        -0x6t
        -0x5et
        -0x48t
        0xet
        0x25t
        0x43t
        -0xct
        0x16t
        -0xat
        -0x4ft
        -0x70t
        0xet
        0x22t
        0x48t
        -0xct
        0x16t
        0x7dt
        0x56t
        0x6dt
        0x41t
        0x32t
        0x5ft
        -0x1t
        0x41t
        -0x14t
        -0x4dt
        -0x4dt
        0xet
        0x34t
        0x48t
        -0x50t
        0x57t
        -0xdt
        -0x5ct
        -0x65t
        0x0t
        0x34t
        0x54t
        -0x50t
        0x50t
        -0x2t
        -0x46t
        -0x73t
        0x4t
    .end array-data

    nop

    :array_5
    .array-data 1
        0x61t
        0x50t
        0x2dt
        -0x70t
        0x36t
        -0x61t
        -0x2at
        -0x2t
    .end array-data

    :array_6
    .array-data 1
        -0x79t
        0x22t
        0x35t
        0x29t
        0x47t
        -0x73t
        -0x36t
        -0x1ct
        -0x76t
        0x3ft
        0x2at
        0x64t
        0x14t
        -0x44t
        -0x55t
        -0x26t
        -0x5et
        0x15t
        0xet
        0x7et
        0x72t
        -0x59t
        -0x41t
        -0x3at
        -0x5ft
        0x70t
        0x33t
        0x30t
        0x14t
        -0x66t
        -0x71t
        -0x1ct
        -0x7ct
        0x24t
        0x3ft
        0x3at
        0x14t
        -0x65t
        -0x7dt
        -0x14t
        -0x80t
        0x32t
        0x3bt
        0x2ct
        0x14t
        0xat
        0x6at
        0x1bt
        -0x3bt
        0x24t
        0x3bt
        0x2et
        0x14t
        -0x74t
        -0x7dt
        -0x5t
        -0x6bt
        0x31t
        0x2et
        0x3dt
        0x5ct
        -0x73t
        -0x72t
    .end array-data

    :array_7
    .array-data 1
        -0x1bt
        0x50t
        0x5at
        0x5et
        0x34t
        -0x18t
        -0x16t
        -0x78t
    .end array-data

    :array_8
    .array-data 1
        0x50t
        -0x26t
        -0x1ft
        -0xet
        0x57t
        -0x5t
        0x31t
        -0x64t
        0x43t
        -0x33t
        -0x16t
        -0xat
        0x57t
        -0x28t
        0x3at
        -0x43t
        0x4ct
        -0x25t
    .end array-data

    nop

    :array_9
    .array-data 1
        0x22t
        -0x41t
        -0x73t
        -0x6dt
        0x23t
        -0x62t
        0x55t
        -0x38t
    .end array-data
.end method

.method private static final onRelatedTargetFound$lambda$12$lambda$11(Lcom/softworks/ytlite/VideoEngine;Lcom/softworks/ytlite/VideoEngine$JsBridge;)V
    .locals 4
    .param p0, "this$0"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "this$1"    # Lcom/softworks/ytlite/VideoEngine$JsBridge;

    const/4 v0, 0x6

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v1, v2, [B

    fill-array-data v1, :array_3

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2473
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getRunning$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 2474
    :cond_0
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getBrowseMode$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getPlayerInjected$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_1

    .line 2475
    const/16 v0, 0x47

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v1, v2, [B

    fill-array-data v1, :array_5

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->log(Ljava/lang/String;)V

    .line 2476
    const/16 v0, 0x11

    new-array v0, v0, [B

    fill-array-data v0, :array_6

    new-array v1, v2, [B

    fill-array-data v1, :array_7

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->access$dumpState(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2477
    const/4 v0, 0x0

    invoke-static {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->access$setBrowseWatchCancelled$p(Lcom/softworks/ytlite/VideoEngine;Z)V

    .line 2478
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$browseNextRound(Lcom/softworks/ytlite/VideoEngine;)V

    .line 2480
    :cond_1
    return-void

    :array_0
    .array-data 1
        -0x80t
        0x31t
        -0x1bt
        -0x14t
        -0x37t
        -0x7at
    .end array-data

    nop

    :array_1
    .array-data 1
        -0xct
        0x59t
        -0x74t
        -0x61t
        -0x13t
        -0x4at
        0x31t
        -0x1et
    .end array-data

    :array_2
    .array-data 1
        -0x49t
        0x47t
        0x1dt
        -0x2t
        -0x16t
        0x5bt
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x3dt
        0x2ft
        0x74t
        -0x73t
        -0x32t
        0x6at
        -0x7dt
        0x18t
    .end array-data

    :array_4
    .array-data 1
        -0x3dt
        -0x1ft
        -0x5at
        0x3dt
        0x27t
        0x7ft
        -0x4dt
        0x2et
        -0x32t
        -0x4t
        -0x47t
        0x70t
        0x74t
        0x6et
        -0xet
        0x30t
        -0x3at
        -0xat
        -0x43t
        0x6at
        0x3at
        0x7ft
        -0x1bt
        0x27t
        -0x2dt
        -0x4dt
        -0x56t
        0x25t
        0x3at
        0x7ct
        -0x6t
        0x30t
        -0x34t
        -0xat
        -0x53t
        0x6at
        0x35t
        0x7ct
        -0x19t
        0x27t
        -0x2dt
        -0x4dt
        -0x45t
        0x2ft
        0x38t
        0x7bt
        -0x19t
        0x27t
        -0x3bt
        -0x4dt
        -0x43t
        0x2bt
        0x24t
        0x3at
        0x71t
        -0x3et
        0x32t
        -0x4dt
        -0x45t
        0x2ft
        0x27t
        0x6ft
        -0x2t
        0x2bt
        -0x31t
        -0xct
        -0x17t
        0x26t
        0x3bt
        0x75t
        -0x1dt
    .end array-data

    :array_5
    .array-data 1
        -0x5ft
        -0x6dt
        -0x37t
        0x4at
        0x54t
        0x1at
        -0x6dt
        0x42t
    .end array-data

    :array_6
    .array-data 1
        -0x6ct
        0x4dt
        -0x3ct
        -0x37t
        0x35t
        -0x1ct
        0xct
        0x2at
        -0x79t
        0x58t
        -0x4t
        -0x3ft
        0x2ct
        -0x1ct
        0x7t
        0xbt
        -0x6et
    .end array-data

    nop

    :array_7
    .array-data 1
        -0x1at
        0x28t
        -0x58t
        -0x58t
        0x41t
        -0x7ft
        0x68t
        0x7et
    .end array-data
.end method

.method private static final onSearchMissed$lambda$7(Lcom/softworks/ytlite/VideoEngine;Lcom/softworks/ytlite/VideoEngine$JsBridge;)V
    .locals 9
    .param p0, "this$0"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "this$1"    # Lcom/softworks/ytlite/VideoEngine$JsBridge;

    const/4 v0, 0x6

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v1, v2, [B

    fill-array-data v1, :array_3

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2231
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getRunning$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 2235
    :cond_0
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getBrowseMode$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    .line 2239
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getPostTargetMode$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 2240
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getPostTargetRound$p(Lcom/softworks/ytlite/VideoEngine;)I

    move-result v0

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getPostTargetTotal$p(Lcom/softworks/ytlite/VideoEngine;)I

    move-result v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "post-target tail round "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v3, "/"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, ": no clickable results \u2013 next tail round"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->log(Ljava/lang/String;)V

    .line 2241
    invoke-static {p0, v1}, Lcom/softworks/ytlite/VideoEngine;->access$setTypedSearchPending$p(Lcom/softworks/ytlite/VideoEngine;Z)V

    .line 2242
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$postTargetNextRound(Lcom/softworks/ytlite/VideoEngine;)V

    .line 2243
    return-void

    .line 2245
    :cond_1
    const/16 v0, 0x31

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v2, v2, [B

    fill-array-data v2, :array_5

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->log(Ljava/lang/String;)V

    .line 2246
    invoke-static {p0, v1}, Lcom/softworks/ytlite/VideoEngine;->access$setTypedSearchPending$p(Lcom/softworks/ytlite/VideoEngine;Z)V

    .line 2247
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$browseNextRound(Lcom/softworks/ytlite/VideoEngine;)V

    .line 2248
    return-void

    .line 2255
    :cond_2
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getSearchAttempts$p(Lcom/softworks/ytlite/VideoEngine;)I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    invoke-static {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->access$setSearchAttempts$p(Lcom/softworks/ytlite/VideoEngine;I)V

    .line 2256
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getSearchAttempts$p(Lcom/softworks/ytlite/VideoEngine;)I

    move-result v0

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "search miss #"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v3, " \u2013 picking next keyword"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->log(Ljava/lang/String;)V

    .line 2257
    const/16 v0, 0xa

    new-array v0, v0, [B

    fill-array-data v0, :array_6

    new-array v2, v2, [B

    fill-array-data v2, :array_7

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->access$dumpState(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2260
    sget-object v2, Lcom/softworks/ytlite/SearchKeywords;->INSTANCE:Lcom/softworks/ytlite/SearchKeywords;

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$currentTargetKeywords(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/List;

    move-result-object v3

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$buildDeviceSeed(Lcom/softworks/ytlite/VideoEngine;)J

    move-result-wide v4

    sget-object v0, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v6

    invoke-virtual {v0, v6}, Lcom/softworks/ytlite/Heartbeat;->keywordIndex(Landroid/content/Context;)I

    move-result v6

    sget-object v0, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v7

    invoke-virtual {v0, v7}, Lcom/softworks/ytlite/Heartbeat;->usedKeywords(Landroid/content/Context;)Ljava/util/Set;

    move-result-object v7

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v8

    invoke-virtual/range {v2 .. v8}, Lcom/softworks/ytlite/SearchKeywords;->nextTargetKeyword(Ljava/util/List;JILjava/util/Set;Landroid/content/Context;)Lkotlin/Pair;

    move-result-object v0

    .line 2261
    .local v0, "kw":Lkotlin/Pair;
    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/CharSequence;

    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v2

    xor-int/lit8 v2, v2, 0x1

    if-eqz v2, :cond_5

    .line 2262
    sget-object v2, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/softworks/ytlite/Heartbeat;->advanceKeywordIndex(Landroid/content/Context;)V

    .line 2264
    sget-object v2, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v2, v3, v4}, Lcom/softworks/ytlite/Heartbeat;->markKeywordUsed(Landroid/content/Context;Ljava/lang/String;)V

    .line 2265
    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {p0, v2}, Lcom/softworks/ytlite/VideoEngine;->access$setCurrentKeyword$p(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2266
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getSearchAttempts$p(Lcom/softworks/ytlite/VideoEngine;)I

    move-result v2

    invoke-virtual {v0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "search retry #"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v5, " keyword #"

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ": \""

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "\""

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->log(Ljava/lang/String;)V

    .line 2272
    const/4 v2, 0x0

    invoke-static {p0, v2}, Lcom/softworks/ytlite/VideoEngine;->access$setClickerInjectedUrl$p(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2279
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getClickWatchdogTask$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/Runnable;

    move-result-object v3

    if-eqz v3, :cond_3

    .line 3875
    .local v3, "it":Ljava/lang/Runnable;
    const/4 v4, 0x0

    .line 2279
    .local v4, "$i$a$-let-VideoEngine$JsBridge$onSearchMissed$1$1":I
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getMainHandler$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/os/Handler;

    move-result-object v5

    invoke-virtual {v5, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    invoke-static {p0, v2}, Lcom/softworks/ytlite/VideoEngine;->access$setClickWatchdogTask$p(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/Runnable;)V

    .line 2280
    .end local v3    # "it":Ljava/lang/Runnable;
    .end local v4    # "$i$a$-let-VideoEngine$JsBridge$onSearchMissed$1$1":I
    :cond_3
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getSearchTypeTask$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/Runnable;

    move-result-object v3

    if-eqz v3, :cond_4

    .line 3875
    .restart local v3    # "it":Ljava/lang/Runnable;
    const/4 v4, 0x0

    .line 2280
    .local v4, "$i$a$-let-VideoEngine$JsBridge$onSearchMissed$1$2":I
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getMainHandler$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/os/Handler;

    move-result-object v5

    invoke-virtual {v5, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    invoke-static {p0, v2}, Lcom/softworks/ytlite/VideoEngine;->access$setSearchTypeTask$p(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/Runnable;)V

    .line 2281
    .end local v3    # "it":Ljava/lang/Runnable;
    .end local v4    # "$i$a$-let-VideoEngine$JsBridge$onSearchMissed$1$2":I
    :cond_4
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getTypedSearchActive$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 2282
    invoke-static {p0, v1}, Lcom/softworks/ytlite/VideoEngine;->access$setTypedSearchPending$p(Lcom/softworks/ytlite/VideoEngine;Z)V

    .line 2283
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getSearchGen$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicInteger;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 2284
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getMainHandler$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/os/Handler;

    move-result-object v1

    new-instance v2, Lcom/softworks/ytlite/VideoEngine$JsBridge$$ExternalSyntheticLambda5;

    invoke-direct {v2, p0, v0}, Lcom/softworks/ytlite/VideoEngine$JsBridge$$ExternalSyntheticLambda5;-><init>(Lcom/softworks/ytlite/VideoEngine;Lkotlin/Pair;)V

    .line 2286
    const/16 v3, 0xfa0

    int-to-long v3, v3

    new-instance v5, Ljava/util/Random;

    invoke-direct {v5}, Ljava/util/Random;-><init>()V

    invoke-virtual {v5}, Ljava/util/Random;->nextLong()J

    move-result-wide v5

    const/16 v7, 0x1388

    int-to-long v7, v7

    rem-long/2addr v5, v7

    invoke-static {v5, v6}, Ljava/lang/Math;->abs(J)J

    move-result-wide v5

    add-long/2addr v3, v5

    .line 2284
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_0

    .line 2293
    :cond_5
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getSearchStage$p(Lcom/softworks/ytlite/VideoEngine;)I

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "stage "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " pool exhausted \u2013 advancing search-fallback ladder"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->log(Ljava/lang/String;)V

    .line 2294
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$ladderRetrySearch(Lcom/softworks/ytlite/VideoEngine;)V

    .line 2296
    :goto_0
    return-void

    :array_0
    .array-data 1
        -0x49t
        0x1ct
        -0x7ft
        0x52t
        -0x3dt
        0x20t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x3dt
        0x74t
        -0x18t
        0x21t
        -0x19t
        0x10t
        -0x1et
        0x2dt
    .end array-data

    :array_2
    .array-data 1
        -0x24t
        -0x5at
        0x4at
        -0x10t
        0x54t
        -0x33t
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x58t
        -0x32t
        0x23t
        -0x7dt
        0x70t
        -0x4t
        0x7at
        0x1ct
    .end array-data

    :array_4
    .array-data 1
        -0x36t
        0x2et
        -0x30t
        0x5dt
        -0x34t
        0x11t
        0x43t
        -0x38t
        -0x39t
        0x29t
        -0x2ft
        0x4et
        -0x7bt
        0x54t
        0xdt
        -0x2bt
        -0x78t
        0x3ft
        -0x2dt
        0x43t
        -0x24t
        0x1ft
        0x2t
        -0x28t
        -0x3ct
        0x39t
        -0x61t
        0x58t
        -0x26t
        0x7t
        0x16t
        -0x2at
        -0x24t
        0x2ft
        -0x61t
        -0x38t
        0x3ft
        -0x19t
        0x43t
        -0x2ct
        -0x33t
        0x24t
        -0x35t
        0xat
        -0x33t
        0x1bt
        0x16t
        -0x2ct
        -0x34t
    .end array-data

    nop

    :array_5
    .array-data 1
        -0x58t
        0x5ct
        -0x41t
        0x2at
        -0x41t
        0x74t
        0x63t
        -0x46t
    .end array-data

    :array_6
    .array-data 1
        0x55t
        0x7bt
        0x0t
        0x37t
        0x1t
        0x27t
        0x67t
        -0x6dt
        0x55t
        0x6dt
    .end array-data

    nop

    :array_7
    .array-data 1
        0x26t
        0x1et
        0x61t
        0x45t
        0x62t
        0x4ft
        0x2at
        -0x6t
    .end array-data
.end method

.method private static final onSearchMissed$lambda$7$lambda$6(Lcom/softworks/ytlite/VideoEngine;Lkotlin/Pair;)V
    .locals 3
    .param p0, "this$0"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "$kw"    # Lkotlin/Pair;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x3

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2285
    invoke-virtual {p1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getOrganicMiss$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v1

    invoke-static {p0, v0, v1}, Lcom/softworks/ytlite/VideoEngine;->access$loadSearchFor(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;Z)V

    .line 2286
    return-void

    :array_0
    .array-data 1
        -0x2et
        -0x6ft
        -0xdt
        0x61t
        0x6dt
        -0x44t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x5at
        -0x7t
        -0x66t
        0x12t
        0x49t
        -0x74t
        -0x6dt
        0x4dt
    .end array-data

    :array_2
    .array-data 1
        -0x48t
        -0x41t
        0x54t
    .end array-data

    :array_3
    .array-data 1
        -0x64t
        -0x2ct
        0x23t
        -0x27t
        0x53t
        -0x3ct
        -0x70t
        0x3at
    .end array-data
.end method

.method private static final onVideoClicked$lambda$2(Lcom/softworks/ytlite/VideoEngine;Lcom/softworks/ytlite/VideoEngine$JsBridge;)V
    .locals 5
    .param p0, "this$0"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "this$1"    # Lcom/softworks/ytlite/VideoEngine$JsBridge;

    const/4 v0, 0x6

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v1, v2, [B

    fill-array-data v1, :array_3

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2173
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getRunning$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 2186
    :cond_0
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getPostTargetMode$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 2187
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getExpectBrowseWatch$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v0

    const-string v1, "/"

    const-string v2, "post-target tail round "

    if-eqz v0, :cond_1

    .line 2188
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getPostTargetRound$p(Lcom/softworks/ytlite/VideoEngine;)I

    move-result v0

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getPostTargetTotal$p(Lcom/softworks/ytlite/VideoEngine;)I

    move-result v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ": stale watchdog after watch arrived \u2013 ignored"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->log(Ljava/lang/String;)V

    .line 2189
    return-void

    .line 2191
    :cond_1
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getPostTargetRound$p(Lcom/softworks/ytlite/VideoEngine;)I

    move-result v0

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getPostTargetTotal$p(Lcom/softworks/ytlite/VideoEngine;)I

    move-result v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ": watch URL never arrived after tap \u2013 recovering (next tail round)"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->log(Ljava/lang/String;)V

    .line 2192
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$postTargetNextRound(Lcom/softworks/ytlite/VideoEngine;)V

    .line 2193
    return-void

    .line 2195
    :cond_2
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getExpectBrowseWatch$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v0

    if-nez v0, :cond_5

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getPlayerInjected$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_1

    .line 2196
    :cond_3
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getBrowseMode$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v0

    const/16 v1, 0x13

    if-eqz v0, :cond_4

    .line 2197
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$getBrowseRound$p(Lcom/softworks/ytlite/VideoEngine;)I

    move-result v0

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "browse round "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v3, ": watch URL never arrived after tap \u2013 recovering (next round)"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->log(Ljava/lang/String;)V

    .line 2198
    new-array v0, v1, [B

    fill-array-data v0, :array_4

    new-array v1, v2, [B

    fill-array-data v1, :array_5

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->access$dumpState(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2199
    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->access$browseNextRound(Lcom/softworks/ytlite/VideoEngine;)V

    goto :goto_0

    .line 2201
    :cond_4
    const/16 v0, 0x3b

    new-array v0, v0, [B

    fill-array-data v0, :array_6

    new-array v3, v2, [B

    fill-array-data v3, :array_7

    invoke-static {v0, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->log(Ljava/lang/String;)V

    .line 2202
    new-array v0, v1, [B

    fill-array-data v0, :array_8

    new-array v1, v2, [B

    fill-array-data v1, :array_9

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->access$dumpState(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2203
    const/4 v0, 0x0

    invoke-static {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->access$setClickerInjectedUrl$p(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2204
    invoke-virtual {p1}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->onSearchMissed()V

    .line 2206
    :goto_0
    return-void

    .line 2195
    :cond_5
    :goto_1
    return-void

    :array_0
    .array-data 1
        0x10t
        0x11t
        -0xet
        -0x7t
        -0x7at
        -0x18t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x64t
        0x79t
        -0x65t
        -0x76t
        -0x5et
        -0x28t
        -0x56t
        0x79t
    .end array-data

    :array_2
    .array-data 1
        -0x6et
        0x76t
        0x16t
        0x1et
        0x5ct
        0x18t
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x1at
        0x1et
        0x7ft
        0x6dt
        0x78t
        0x29t
        0xbt
        0x3dt
    .end array-data

    :array_4
    .array-data 1
        0x4ft
        -0x38t
        -0x13t
        0x6bt
        0x7t
        -0x6dt
        0x25t
        0x14t
        0x4ft
        -0x34t
        -0x20t
        0x67t
        0xbt
        -0x7at
        0x36t
        0xft
        0x5bt
        -0x29t
        -0x1ft
    .end array-data

    :array_5
    .array-data 1
        0x2ct
        -0x5ct
        -0x7ct
        0x8t
        0x6ct
        -0x3ct
        0x44t
        0x60t
    .end array-data

    :array_6
    .array-data 1
        -0x7dt
        -0x72t
        0x4ft
        -0xct
        -0x55t
        -0x3bt
        0x77t
        -0x7at
        -0x6at
        -0x65t
        0x5et
        -0x5t
        -0x12t
        -0x1ct
        0x5t
        -0x43t
        -0x29t
        -0x7ft
        0x58t
        -0x1bt
        -0x55t
        -0x3dt
        0x77t
        -0x70t
        -0x7bt
        -0x63t
        0x54t
        -0x1bt
        -0x55t
        -0x2bt
        0x77t
        -0x70t
        -0x6ft
        -0x65t
        0x58t
        -0x1ft
        -0x12t
        -0x2et
        0x3bt
        -0x68t
        -0x6ct
        -0x7ct
        0x1dt
        0x71t
        0x4et
        0x22t
        0x77t
        -0x7et
        -0x6et
        -0x72t
        0x4ft
        -0x10t
        -0x5at
        -0x6ft
        0x25t
        -0x6ct
        -0x7dt
        -0x63t
        0x44t
    .end array-data

    :array_7
    .array-data 1
        -0x9t
        -0x11t
        0x3dt
        -0x6dt
        -0x32t
        -0x4ft
        0x57t
        -0xft
    .end array-data

    :array_8
    .array-data 1
        -0x4ct
        -0x52t
        -0x24t
        0x3ft
        -0x33t
        0x1t
        -0x3dt
        -0x4dt
        -0x4ct
        -0x56t
        -0x2ft
        0x33t
        -0x3ft
        0x5t
        -0x39t
        -0x5at
        -0x5bt
        -0x5ft
        -0x23t
    .end array-data

    :array_9
    .array-data 1
        -0x29t
        -0x3et
        -0x4bt
        0x5ct
        -0x5at
        0x56t
        -0x5et
        -0x39t
    .end array-data
.end method


# virtual methods
.method public final heartbeat(ZD)V
    .locals 4
    .param p1, "paused"    # Z
    .param p2, "currentSec"    # D
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 2413
    double-to-long v0, p2

    .line 2414
    .local v0, "sec":J
    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v2}, Lcom/softworks/ytlite/VideoEngine;->access$getLastHeartbeatSec$p(Lcom/softworks/ytlite/VideoEngine;)J

    move-result-wide v2

    cmp-long v2, v0, v2

    if-nez v2, :cond_0

    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v2}, Lcom/softworks/ytlite/VideoEngine;->access$getLastHeartbeatPaused$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v2

    if-eq p1, v2, :cond_1

    .line 2415
    :cond_0
    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v2, v0, v1}, Lcom/softworks/ytlite/VideoEngine;->access$setLastHeartbeatSec$p(Lcom/softworks/ytlite/VideoEngine;J)V

    .line 2416
    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v2, p1}, Lcom/softworks/ytlite/VideoEngine;->access$setLastHeartbeatPaused$p(Lcom/softworks/ytlite/VideoEngine;Z)V

    .line 2417
    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v2}, Lcom/softworks/ytlite/VideoEngine;->access$getRunning$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v2

    if-eqz v2, :cond_1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "hb: paused="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, " t="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "s"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lcom/softworks/ytlite/VideoEngine$JsBridge;->log(Ljava/lang/String;)V

    .line 2419
    :cond_1
    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v2}, Lcom/softworks/ytlite/VideoEngine;->access$getRunning$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v2

    if-eqz v2, :cond_2

    sget-object v2, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v3, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v3}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v2, v3, p1, p2, p3}, Lcom/softworks/ytlite/Heartbeat;->mark(Landroid/content/Context;ZD)V

    .line 2420
    :cond_2
    return-void
.end method

.method public final log(Ljava/lang/String;)V
    .locals 3
    .param p1, "msg"    # Ljava/lang/String;
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    const/4 v0, 0x3

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2422
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "js: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    return-void

    nop

    :array_0
    .array-data 1
        -0x10t
        -0x7et
        0x33t
    .end array-data

    :array_1
    .array-data 1
        -0x63t
        -0xft
        0x54t
        0x17t
        -0x40t
        0x2ft
        -0x3ft
        -0x9t
    .end array-data
.end method

.method public final nativeMove(DDDDI)V
    .locals 14
    .param p1, "x"    # D
    .param p3, "y"    # D
    .param p5, "x2"    # D
    .param p7, "y2"    # D
    .param p9, "steps"    # I
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 2534
    move-object v0, p0

    iget-object v1, v0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getMainHandler$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/os/Handler;

    move-result-object v1

    iget-object v3, v0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    new-instance v13, Lcom/softworks/ytlite/VideoEngine$JsBridge$$ExternalSyntheticLambda4;

    move-object v2, v13

    move/from16 v4, p9

    move-wide v5, p1

    move-wide/from16 v7, p3

    move-wide/from16 v9, p5

    move-wide/from16 v11, p7

    invoke-direct/range {v2 .. v12}, Lcom/softworks/ytlite/VideoEngine$JsBridge$$ExternalSyntheticLambda4;-><init>(Lcom/softworks/ytlite/VideoEngine;IDDDD)V

    invoke-virtual {v1, v13}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 2568
    return-void
.end method

.method public final nativeTap(DDD)V
    .locals 11
    .param p1, "x"    # D
    .param p3, "y"    # D
    .param p5, "durMs"    # D
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 2494
    move-object v0, p0

    iget-object v1, v0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getMainHandler$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/os/Handler;

    move-result-object v1

    iget-object v3, v0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    new-instance v10, Lcom/softworks/ytlite/VideoEngine$JsBridge$$ExternalSyntheticLambda3;

    move-object v2, v10

    move-wide v4, p1

    move-wide v6, p3

    move-wide/from16 v8, p5

    invoke-direct/range {v2 .. v9}, Lcom/softworks/ytlite/VideoEngine$JsBridge$$ExternalSyntheticLambda3;-><init>(Lcom/softworks/ytlite/VideoEngine;DDD)V

    invoke-virtual {v1, v10}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 2528
    return-void
.end method

.method public final onBrowseVideoSeen(Ljava/lang/String;)V
    .locals 3
    .param p1, "vid"    # Ljava/lang/String;
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    const/4 v0, 0x3

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2214
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v0}, Lcom/softworks/ytlite/VideoEngine;->access$getMainHandler$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/os/Handler;

    move-result-object v0

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    new-instance v2, Lcom/softworks/ytlite/VideoEngine$JsBridge$$ExternalSyntheticLambda7;

    invoke-direct {v2, v1, p1, p0}, Lcom/softworks/ytlite/VideoEngine$JsBridge$$ExternalSyntheticLambda7;-><init>(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;Lcom/softworks/ytlite/VideoEngine$JsBridge;)V

    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 2221
    return-void

    nop

    :array_0
    .array-data 1
        0x1t
        -0x5ct
        0x5at
    .end array-data

    :array_1
    .array-data 1
        0x77t
        -0x33t
        0x3et
        -0x7ct
        -0x69t
        -0x3ft
        -0x61t
        -0x28t
    .end array-data
.end method

.method public final onDescription(Ljava/lang/String;)V
    .locals 3
    .param p1, "json"    # Ljava/lang/String;
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    const/4 v0, 0x4

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2107
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v0}, Lcom/softworks/ytlite/VideoEngine;->access$getMainHandler$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/os/Handler;

    move-result-object v0

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    new-instance v2, Lcom/softworks/ytlite/VideoEngine$JsBridge$$ExternalSyntheticLambda0;

    invoke-direct {v2, v1, p0, p1}, Lcom/softworks/ytlite/VideoEngine$JsBridge$$ExternalSyntheticLambda0;-><init>(Lcom/softworks/ytlite/VideoEngine;Lcom/softworks/ytlite/VideoEngine$JsBridge;Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 2159
    return-void

    nop

    :array_0
    .array-data 1
        -0x33t
        0x50t
        0xft
        0x0t
    .end array-data

    :array_1
    .array-data 1
        -0x59t
        0x23t
        0x60t
        0x6et
        0x51t
        -0x52t
        -0x52t
        -0x30t
    .end array-data
.end method

.method public final onPlayFinished()V
    .locals 3
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 2339
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v0}, Lcom/softworks/ytlite/VideoEngine;->access$getMainHandler$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/os/Handler;

    move-result-object v0

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    new-instance v2, Lcom/softworks/ytlite/VideoEngine$JsBridge$$ExternalSyntheticLambda2;

    invoke-direct {v2, v1}, Lcom/softworks/ytlite/VideoEngine$JsBridge$$ExternalSyntheticLambda2;-><init>(Lcom/softworks/ytlite/VideoEngine;)V

    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 2403
    return-void
.end method

.method public final onPlayStarted()V
    .locals 7
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 2314
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v0}, Lcom/softworks/ytlite/VideoEngine;->access$getPostTargetMode$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v0

    const/16 v1, 0x8

    if-eqz v0, :cond_0

    .line 2315
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    const/16 v2, 0x30

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2316
    return-void

    .line 2318
    :cond_0
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v0}, Lcom/softworks/ytlite/VideoEngine;->access$getPlayedOnce$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v0

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-virtual {v0, v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-nez v0, :cond_1

    .line 2319
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    const/16 v2, 0x34

    new-array v2, v2, [B

    fill-array-data v2, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2320
    return-void

    .line 2322
    :cond_1
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v0}, Lcom/softworks/ytlite/VideoEngine;->access$getPlaying$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 2323
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v0}, Lcom/softworks/ytlite/VideoEngine;->access$getHadRealPlay$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 2324
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    iget-object v4, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v4}, Lcom/softworks/ytlite/VideoEngine;->access$currentSoundOn(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v4, 0x10

    new-array v4, v4, [B

    fill-array-data v4, :array_4

    new-array v5, v1, [B

    fill-array-data v5, :array_5

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    goto :goto_0

    :cond_2
    const/16 v4, 0x14

    new-array v4, v4, [B

    fill-array-data v4, :array_6

    new-array v5, v1, [B

    fill-array-data v5, :array_7

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    :goto_0
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "PLAY STARTED (volume="

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, ", muted=false)"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v0, v4}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2325
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    const/16 v4, 0xb

    new-array v4, v4, [B

    fill-array-data v4, :array_8

    new-array v1, v1, [B

    fill-array-data v1, :array_9

    invoke-static {v4, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/VideoEngine;->access$dumpState(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2327
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v0, v3}, Lcom/softworks/ytlite/VideoEngine;->access$showResultToast(Lcom/softworks/ytlite/VideoEngine;Z)V

    .line 2328
    sget-object v0, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v1

    const-wide/16 v4, 0x0

    invoke-virtual {v0, v1, v2, v4, v5}, Lcom/softworks/ytlite/Heartbeat;->mark(Landroid/content/Context;ZD)V

    .line 2331
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v0}, Lcom/softworks/ytlite/VideoEngine;->access$getCurrentKeyword$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v0

    xor-int/2addr v0, v3

    if-eqz v0, :cond_3

    .line 2332
    sget-object v0, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v1

    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v2}, Lcom/softworks/ytlite/VideoEngine;->access$getCurrentKeyword$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/softworks/ytlite/Heartbeat;->markKeywordUsed(Landroid/content/Context;Ljava/lang/String;)V

    .line 2333
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getCurrentKeyword$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v2}, Lcom/softworks/ytlite/VideoEngine;->access$ts(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "PLAY | keyword: \""

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v3, "\" | "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/VideoEngine;->access$appendPlayLog(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2335
    :cond_3
    return-void

    nop

    :array_0
    .array-data 1
        0x71t
        0x7ft
        -0x4dt
        0x76t
        0x34t
        -0x52t
        -0x63t
        0x1et
        0x66t
        0x75t
        -0x4ct
        0x22t
        0x6dt
        -0x45t
        -0x6bt
        0x0t
        0x3bt
        0x30t
        -0x4et
        0x63t
        0x77t
        -0x42t
        -0x6dt
        0x1t
        0x21t
        0x66t
        -0x57t
        0x66t
        0x7ct
        -0x4bt
        -0x24t
        0x1ct
        0x6dt
        0x71t
        -0x47t
        0x6bt
        0x77t
        -0x43t
        -0x24t
        0x44t
        0x68t
        0x77t
        -0x52t
        0x6dt
        0x6bt
        -0x41t
        -0x68t
        0x45t
    .end array-data

    :array_1
    .array-data 1
        0x1t
        0x10t
        -0x40t
        0x2t
        0x19t
        -0x26t
        -0x4t
        0x6ct
    .end array-data

    :array_2
    .array-data 1
        0x2bt
        0x64t
        0x60t
        -0x10t
        -0x39t
        -0x77t
        0x48t
        -0x29t
        0x25t
        0x78t
        0x44t
        -0x7t
        -0x3et
        -0x30t
        0x7ft
        -0x2at
        0x34t
        0x66t
        0x59t
        -0x1t
        -0x39t
        -0x7ct
        0x7et
        -0x7dt
        0x2dt
        0x6dt
        0x5et
        -0xdt
        -0x2ct
        -0x6bt
        0x7ft
        -0x7dt
        0x6ct
        0x79t
        0x51t
        -0xft
        -0x3dt
        -0x30t
        0x6dt
        -0x36t
        0x20t
        0x6ft
        0x5ft
        -0x44t
        -0x2ct
        -0x6bt
        0x36t
        -0x2dt
        0x28t
        0x6bt
        0x49t
        -0x4bt
    .end array-data

    :array_3
    .array-data 1
        0x44t
        0xat
        0x30t
        -0x64t
        -0x5at
        -0x10t
        0x1bt
        -0x5dt
    .end array-data

    :array_4
    .array-data 1
        -0x73t
        0x6bt
        -0x11t
        0x53t
        -0x5ft
        -0x5ft
        -0xbt
        0x64t
        -0x24t
        0x30t
        -0x41t
        0x17t
        -0xdt
        -0x1dt
        -0x57t
        0x65t
    .end array-data

    :array_5
    .array-data 1
        -0x14t
        0x1et
        -0x75t
        0x3at
        -0x3dt
        -0x33t
        -0x70t
        0x4ct
    .end array-data

    :array_6
    .array-data 1
        -0x6ft
        0x2ct
        0x11t
        0x1ct
        -0x45t
        -0x6t
        -0x6et
        -0x7at
        -0x2at
        0x6at
        0x48t
        0x5ft
        -0x6t
        -0x4et
        -0x30t
        -0x80t
        -0x2at
        0x74t
        0x4ct
        0x46t
    .end array-data

    :array_7
    .array-data 1
        -0x1at
        0x44t
        0x78t
        0x6ft
        -0x35t
        -0x61t
        -0x20t
        -0x52t
    .end array-data

    :array_8
    .array-data 1
        0x4et
        -0x2dt
        -0x36t
        0x71t
        0x16t
        -0x5at
        0x1at
        0x71t
        0x4at
        -0x26t
        -0x31t
    .end array-data

    :array_9
    .array-data 1
        0x3et
        -0x41t
        -0x55t
        0x8t
        0x45t
        -0x2et
        0x7bt
        0x3t
    .end array-data
.end method

.method public final onRelatedTargetFound()V
    .locals 3
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 2454
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v0}, Lcom/softworks/ytlite/VideoEngine;->access$getMainHandler$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/os/Handler;

    move-result-object v0

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    new-instance v2, Lcom/softworks/ytlite/VideoEngine$JsBridge$$ExternalSyntheticLambda9;

    invoke-direct {v2, v1, p0}, Lcom/softworks/ytlite/VideoEngine$JsBridge$$ExternalSyntheticLambda9;-><init>(Lcom/softworks/ytlite/VideoEngine;Lcom/softworks/ytlite/VideoEngine$JsBridge;)V

    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 2482
    return-void
.end method

.method public final onSearchMissed()V
    .locals 3
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 2230
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v0}, Lcom/softworks/ytlite/VideoEngine;->access$getMainHandler$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/os/Handler;

    move-result-object v0

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    new-instance v2, Lcom/softworks/ytlite/VideoEngine$JsBridge$$ExternalSyntheticLambda1;

    invoke-direct {v2, v1, p0}, Lcom/softworks/ytlite/VideoEngine$JsBridge$$ExternalSyntheticLambda1;-><init>(Lcom/softworks/ytlite/VideoEngine;Lcom/softworks/ytlite/VideoEngine$JsBridge;)V

    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 2297
    return-void
.end method

.method public final onTypedSearchDone(I)V
    .locals 3
    .param p1, "gen"    # I
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 2431
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v0}, Lcom/softworks/ytlite/VideoEngine;->access$getSearchGen$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicInteger;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    if-eq v0, p1, :cond_0

    .line 2432
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "stale typed-search submit (gen "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, ") ignored \u2013 Bug 1 fix"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2433
    return-void

    .line 2435
    :cond_0
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/softworks/ytlite/VideoEngine;->access$setTypedSearchPending$p(Lcom/softworks/ytlite/VideoEngine;Z)V

    .line 2436
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v0}, Lcom/softworks/ytlite/VideoEngine;->access$getTypedSearchActive$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 2437
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/softworks/ytlite/VideoEngine;->access$setSearchTypeTask$p(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/Runnable;)V

    .line 2438
    return-void
.end method

.method public final onVideoClicked()V
    .locals 4
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 2170
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    const/16 v1, 0x37

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v2, v2, [B

    fill-array-data v2, :array_1

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 2171
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v0}, Lcom/softworks/ytlite/VideoEngine;->access$getClickWatchdogTask$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/Runnable;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    .line 3875
    .local v0, "it":Ljava/lang/Runnable;
    const/4 v2, 0x0

    .line 2171
    .local v2, "$i$a$-let-VideoEngine$JsBridge$onVideoClicked$1":I
    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getMainHandler$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/os/Handler;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 2172
    .end local v0    # "it":Ljava/lang/Runnable;
    .end local v2    # "$i$a$-let-VideoEngine$JsBridge$onVideoClicked$1":I
    :cond_0
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    new-instance v2, Lcom/softworks/ytlite/VideoEngine$JsBridge$$ExternalSyntheticLambda6;

    invoke-direct {v2, v1, p0}, Lcom/softworks/ytlite/VideoEngine$JsBridge$$ExternalSyntheticLambda6;-><init>(Lcom/softworks/ytlite/VideoEngine;Lcom/softworks/ytlite/VideoEngine$JsBridge;)V

    invoke-static {v0, v2}, Lcom/softworks/ytlite/VideoEngine;->access$setClickWatchdogTask$p(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/Runnable;)V

    .line 2207
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v0}, Lcom/softworks/ytlite/VideoEngine;->access$getMainHandler$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/os/Handler;

    move-result-object v0

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$JsBridge;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getClickWatchdogTask$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/Runnable;

    move-result-object v1

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    const-wide/16 v2, 0x1770

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 2208
    return-void

    :array_0
    .array-data 1
        -0x6t
        -0x77t
        -0x13t
        -0x2bt
        0x38t
        -0xdt
        -0x23t
        -0x6ct
        -0x1ct
        -0x7bt
        -0x3t
        -0x35t
        0x31t
        -0x1dt
        -0x23t
        0x15t
        0x8t
        0x7ft
        -0x42t
        -0x32t
        0x35t
        -0xft
        -0x6ct
        -0x70t
        -0x17t
        -0x68t
        -0x9t
        -0x32t
        0x33t
        -0x59t
        -0x77t
        -0x68t
        -0x58t
        -0x65t
        -0x1t
        -0x2ct
        0x37t
        -0x11t
        -0x23t
        -0x21t
        -0x1t
        -0x73t
        -0x16t
        -0x3dt
        0x3ct
        -0x1dt
        -0x6et
        -0x70t
        -0x58t
        -0x73t
        -0x14t
        -0x33t
        0x31t
        -0x1dt
        -0x2ct
    .end array-data

    :array_1
    .array-data 1
        -0x78t
        -0x14t
        -0x62t
        -0x60t
        0x54t
        -0x79t
        -0x3t
        -0x9t
    .end array-data
.end method

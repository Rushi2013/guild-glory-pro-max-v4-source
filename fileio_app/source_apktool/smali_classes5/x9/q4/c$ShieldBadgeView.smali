.class final Lx9/q4/c$ShieldBadgeView;
.super Landroid/view/View;
.source "c.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx9/q4/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "ShieldBadgeView"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\nH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"
    }
    d2 = {
        "Lx9/q4/c$ShieldBadgeView;",
        "Landroid/view/View;",
        "context",
        "Landroid/content/Context;",
        "(Lx9/q4/c;Landroid/content/Context;)V",
        "p",
        "Landroid/graphics/Paint;",
        "onDraw",
        "",
        "canvas",
        "Landroid/graphics/Canvas;",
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
.field private final p:Landroid/graphics/Paint;

.field final synthetic this$0:Lx9/q4/c;


# direct methods
.method public constructor <init>(Lx9/q4/c;Landroid/content/Context;)V
    .locals 2
    .param p1, "this$0"    # Lx9/q4/c;
    .param p2, "context"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 339
    iput-object p1, p0, Lx9/q4/c$ShieldBadgeView;->this$0:Lx9/q4/c;

    invoke-direct {p0, p2}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 340
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lx9/q4/c$ShieldBadgeView;->p:Landroid/graphics/Paint;

    .line 339
    return-void

    :array_0
    .array-data 1
        -0x71t
        -0x76t
        0x6ft
        0x69t
        -0x42t
        0x43t
        -0x1at
    .end array-data

    :array_1
    .array-data 1
        -0x14t
        -0x1bt
        0x1t
        0x1dt
        -0x25t
        0x3bt
        -0x6et
        0x49t
    .end array-data
.end method


# virtual methods
.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 17
    .param p1, "canvas"    # Landroid/graphics/Canvas;

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const/4 v2, 0x6

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    const/16 v3, 0x8

    new-array v3, v3, [B

    fill-array-data v3, :array_1

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 343
    invoke-virtual/range {p0 .. p0}, Lx9/q4/c$ShieldBadgeView;->getWidth()I

    move-result v2

    invoke-virtual/range {p0 .. p0}, Lx9/q4/c$ShieldBadgeView;->getHeight()I

    move-result v3

    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    move-result v2

    int-to-float v2, v2

    .line 344
    .local v2, "s":F
    const/4 v3, 0x0

    cmpg-float v3, v2, v3

    if-gtz v3, :cond_0

    return-void

    .line 345
    :cond_0
    invoke-virtual/range {p0 .. p0}, Lx9/q4/c$ShieldBadgeView;->getWidth()I

    move-result v3

    int-to-float v3, v3

    const/high16 v4, 0x40000000    # 2.0f

    div-float/2addr v3, v4

    .line 346
    .local v3, "cx":F
    invoke-virtual/range {p0 .. p0}, Lx9/q4/c$ShieldBadgeView;->getHeight()I

    move-result v5

    int-to-float v5, v5

    div-float/2addr v5, v4

    .line 348
    .local v5, "cy":F
    iget-object v6, v0, Lx9/q4/c$ShieldBadgeView;->p:Landroid/graphics/Paint;

    sget-object v7, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 349
    iget-object v6, v0, Lx9/q4/c$ShieldBadgeView;->p:Landroid/graphics/Paint;

    invoke-static {}, Lx9/q4/c;->access$getCARD$cp()I

    move-result v7

    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setColor(I)V

    .line 350
    const v6, 0x3ef5c28f    # 0.48f

    mul-float v7, v2, v6

    iget-object v8, v0, Lx9/q4/c$ShieldBadgeView;->p:Landroid/graphics/Paint;

    invoke-virtual {v1, v3, v5, v7, v8}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 351
    iget-object v7, v0, Lx9/q4/c$ShieldBadgeView;->p:Landroid/graphics/Paint;

    sget-object v8, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v7, v8}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 352
    iget-object v7, v0, Lx9/q4/c$ShieldBadgeView;->p:Landroid/graphics/Paint;

    const/high16 v8, 0x3f800000    # 1.0f

    const v9, 0x3ca3d70a    # 0.02f

    mul-float v10, v2, v9

    invoke-static {v8, v10}, Ljava/lang/Math;->max(FF)F

    move-result v8

    invoke-virtual {v7, v8}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 353
    iget-object v7, v0, Lx9/q4/c$ShieldBadgeView;->p:Landroid/graphics/Paint;

    invoke-static {}, Lx9/q4/c;->access$getHAIR$cp()I

    move-result v8

    invoke-virtual {v7, v8}, Landroid/graphics/Paint;->setColor(I)V

    .line 354
    mul-float/2addr v6, v2

    iget-object v7, v0, Lx9/q4/c$ShieldBadgeView;->p:Landroid/graphics/Paint;

    invoke-virtual {v7}, Landroid/graphics/Paint;->getStrokeWidth()F

    move-result v7

    div-float/2addr v7, v4

    sub-float/2addr v6, v7

    iget-object v4, v0, Lx9/q4/c$ShieldBadgeView;->p:Landroid/graphics/Paint;

    invoke-virtual {v1, v3, v5, v6, v4}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 356
    new-instance v4, Landroid/graphics/Path;

    invoke-direct {v4}, Landroid/graphics/Path;-><init>()V

    move-object v6, v4

    .local v6, "$this$onDraw_u24lambda_u240":Landroid/graphics/Path;
    const/4 v7, 0x0

    .line 357
    .local v7, "$i$a$-apply-c$ShieldBadgeView$onDraw$shield$1":I
    const v8, 0x3e6147ae    # 0.22f

    mul-float/2addr v8, v2

    sub-float v8, v5, v8

    invoke-virtual {v6, v3, v8}, Landroid/graphics/Path;->moveTo(FF)V

    .line 358
    const v8, 0x3e428f5c    # 0.19f

    mul-float v10, v2, v8

    add-float/2addr v10, v3

    const v11, 0x3e051eb8    # 0.13f

    mul-float v12, v2, v11

    sub-float v12, v5, v12

    invoke-virtual {v6, v10, v12}, Landroid/graphics/Path;->lineTo(FF)V

    .line 359
    const v10, 0x3e3851ec    # 0.18f

    mul-float v12, v2, v10

    add-float/2addr v12, v3

    const v13, 0x3cf5c28f    # 0.03f

    mul-float v14, v2, v13

    add-float/2addr v14, v5

    invoke-virtual {v6, v12, v14}, Landroid/graphics/Path;->lineTo(FF)V

    .line 360
    const v12, 0x3e2e147b    # 0.17f

    mul-float v14, v2, v12

    add-float/2addr v14, v3

    const v15, 0x3e19999a    # 0.15f

    mul-float v16, v2, v15

    add-float v9, v5, v16

    const v16, 0x3e6b851f    # 0.23f

    mul-float v16, v16, v2

    add-float v11, v5, v16

    invoke-virtual {v6, v14, v9, v3, v11}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 361
    mul-float/2addr v12, v2

    sub-float v9, v3, v12

    mul-float/2addr v15, v2

    add-float/2addr v15, v5

    mul-float/2addr v10, v2

    sub-float v10, v3, v10

    mul-float/2addr v13, v2

    add-float/2addr v13, v5

    invoke-virtual {v6, v9, v15, v10, v13}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 362
    mul-float/2addr v8, v2

    sub-float v8, v3, v8

    const v9, 0x3e051eb8    # 0.13f

    mul-float v11, v2, v9

    sub-float v9, v5, v11

    invoke-virtual {v6, v8, v9}, Landroid/graphics/Path;->lineTo(FF)V

    .line 363
    invoke-virtual {v6}, Landroid/graphics/Path;->close()V

    .line 364
    nop

    .line 356
    .end local v6    # "$this$onDraw_u24lambda_u240":Landroid/graphics/Path;
    .end local v7    # "$i$a$-apply-c$ShieldBadgeView$onDraw$shield$1":I
    nop

    .line 365
    .local v4, "shield":Landroid/graphics/Path;
    iget-object v6, v0, Lx9/q4/c$ShieldBadgeView;->p:Landroid/graphics/Paint;

    const v7, 0x3d3851ec    # 0.045f

    mul-float/2addr v7, v2

    const/high16 v8, 0x3fc00000    # 1.5f

    invoke-static {v8, v7}, Ljava/lang/Math;->max(FF)F

    move-result v7

    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 366
    iget-object v6, v0, Lx9/q4/c$ShieldBadgeView;->p:Landroid/graphics/Paint;

    sget-object v7, Landroid/graphics/Paint$Join;->ROUND:Landroid/graphics/Paint$Join;

    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 367
    iget-object v6, v0, Lx9/q4/c$ShieldBadgeView;->p:Landroid/graphics/Paint;

    sget-object v7, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 368
    iget-object v6, v0, Lx9/q4/c$ShieldBadgeView;->p:Landroid/graphics/Paint;

    invoke-static {}, Lx9/q4/c;->access$getINK$cp()I

    move-result v7

    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setColor(I)V

    .line 369
    iget-object v6, v0, Lx9/q4/c$ShieldBadgeView;->p:Landroid/graphics/Paint;

    invoke-virtual {v1, v4, v6}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 371
    new-instance v6, Landroid/graphics/Path;

    invoke-direct {v6}, Landroid/graphics/Path;-><init>()V

    move-object v7, v6

    .local v7, "$this$onDraw_u24lambda_u241":Landroid/graphics/Path;
    const/4 v8, 0x0

    .line 372
    .local v8, "$i$a$-apply-c$ShieldBadgeView$onDraw$check$1":I
    const v9, 0x3dae147b    # 0.085f

    mul-float/2addr v9, v2

    sub-float v9, v3, v9

    const v10, 0x3ba3d70a    # 0.005f

    mul-float/2addr v10, v2

    add-float/2addr v10, v5

    invoke-virtual {v7, v9, v10}, Landroid/graphics/Path;->moveTo(FF)V

    .line 373
    const v9, 0x3ca3d70a    # 0.02f

    mul-float/2addr v9, v2

    sub-float v9, v3, v9

    const v10, 0x3d851eb8    # 0.065f

    mul-float/2addr v10, v2

    add-float/2addr v10, v5

    invoke-virtual {v7, v9, v10}, Landroid/graphics/Path;->lineTo(FF)V

    .line 374
    const v9, 0x3dc28f5c    # 0.095f

    mul-float/2addr v9, v2

    add-float/2addr v9, v3

    const v10, 0x3d75c28f    # 0.06f

    mul-float/2addr v10, v2

    sub-float v10, v5, v10

    invoke-virtual {v7, v9, v10}, Landroid/graphics/Path;->lineTo(FF)V

    .line 375
    nop

    .line 371
    .end local v7    # "$this$onDraw_u24lambda_u241":Landroid/graphics/Path;
    .end local v8    # "$i$a$-apply-c$ShieldBadgeView$onDraw$check$1":I
    nop

    .line 376
    .local v6, "check":Landroid/graphics/Path;
    iget-object v7, v0, Lx9/q4/c$ShieldBadgeView;->p:Landroid/graphics/Paint;

    invoke-virtual {v1, v6, v7}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 377
    return-void

    :array_0
    .array-data 1
        -0x68t
        0x60t
        -0x6bt
        0x6ct
        0x34t
        0x79t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x5t
        0x1t
        -0x5t
        0x1at
        0x55t
        0xat
        -0x36t
        -0x50t
    .end array-data
.end method

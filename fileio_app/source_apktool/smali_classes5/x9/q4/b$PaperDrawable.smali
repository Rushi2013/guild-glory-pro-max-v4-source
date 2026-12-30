.class final Lx9/q4/b$PaperDrawable;
.super Landroid/graphics/drawable/Drawable;
.source "b.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx9/q4/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "PaperDrawable"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\nH\u0016J\u0008\u0010\u000b\u001a\u00020\u000cH\u0016J\u0010\u0010\r\u001a\u00020\u00082\u0006\u0010\u000e\u001a\u00020\u000cH\u0016J\u0012\u0010\u000f\u001a\u00020\u00082\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"
    }
    d2 = {
        "Lx9/q4/b$PaperDrawable;",
        "Landroid/graphics/drawable/Drawable;",
        "(Lx9/q4/b;)V",
        "fill",
        "Landroid/graphics/Paint;",
        "glow",
        "line",
        "draw",
        "",
        "canvas",
        "Landroid/graphics/Canvas;",
        "getOpacity",
        "",
        "setAlpha",
        "alpha",
        "setColorFilter",
        "colorFilter",
        "Landroid/graphics/ColorFilter;",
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
.field private final fill:Landroid/graphics/Paint;

.field private final glow:Landroid/graphics/Paint;

.field private final line:Landroid/graphics/Paint;

.field final synthetic this$0:Lx9/q4/b;


# direct methods
.method public constructor <init>(Lx9/q4/b;)V
    .locals 2
    .param p1, "this$0"    # Lx9/q4/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 319
    iput-object p1, p0, Lx9/q4/b$PaperDrawable;->this$0:Lx9/q4/b;

    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 320
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lx9/q4/b$PaperDrawable;->fill:Landroid/graphics/Paint;

    .line 321
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lx9/q4/b$PaperDrawable;->line:Landroid/graphics/Paint;

    .line 322
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lx9/q4/b$PaperDrawable;->glow:Landroid/graphics/Paint;

    .line 319
    return-void
.end method


# virtual methods
.method public draw(Landroid/graphics/Canvas;)V
    .locals 21
    .param p1, "canvas"    # Landroid/graphics/Canvas;

    move-object/from16 v0, p0

    move-object/from16 v7, p1

    const/4 v1, 0x6

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v7, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 325
    invoke-virtual/range {p0 .. p0}, Lx9/q4/b$PaperDrawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v1

    const/16 v3, 0xe

    new-array v3, v3, [B

    fill-array-data v3, :array_2

    new-array v2, v2, [B

    fill-array-data v2, :array_3

    invoke-static {v3, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v8, v1

    .line 326
    .local v8, "b":Landroid/graphics/Rect;
    invoke-virtual {v8}, Landroid/graphics/Rect;->width()I

    move-result v1

    int-to-float v9, v1

    .line 327
    .local v9, "w":F
    invoke-virtual {v8}, Landroid/graphics/Rect;->height()I

    move-result v1

    int-to-float v10, v1

    .line 329
    .local v10, "h":F
    iget-object v1, v0, Lx9/q4/b$PaperDrawable;->fill:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 330
    iget-object v1, v0, Lx9/q4/b$PaperDrawable;->fill:Landroid/graphics/Paint;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 331
    iget-object v1, v0, Lx9/q4/b$PaperDrawable;->fill:Landroid/graphics/Paint;

    invoke-static {}, Lx9/q4/b;->access$getPAPER$cp()I

    move-result v3

    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 332
    iget-object v1, v0, Lx9/q4/b$PaperDrawable;->fill:Landroid/graphics/Paint;

    invoke-virtual {v7, v8, v1}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 334
    iget v1, v8, Landroid/graphics/Rect;->left:I

    int-to-float v1, v1

    const v3, 0x3f6147ae    # 0.88f

    mul-float/2addr v3, v9

    add-float v6, v1, v3

    .line 335
    .local v6, "gx1":F
    iget v1, v8, Landroid/graphics/Rect;->top:I

    int-to-float v1, v1

    const v3, 0x3d23d70a    # 0.04f

    mul-float/2addr v3, v10

    add-float v5, v1, v3

    .line 336
    .local v5, "gy1":F
    iget-object v1, v0, Lx9/q4/b$PaperDrawable;->glow:Landroid/graphics/Paint;

    new-instance v3, Landroid/graphics/RadialGradient;

    .line 337
    const v4, 0x3f3851ec    # 0.72f

    mul-float v14, v9, v4

    .line 338
    const/16 v11, 0xbe

    const/16 v12, 0xff

    invoke-static {v11, v12, v12, v12}, Landroid/graphics/Color;->argb(IIII)I

    move-result v15

    const/4 v13, 0x0

    invoke-static {v13, v12, v12, v12}, Landroid/graphics/Color;->argb(IIII)I

    move-result v16

    .line 339
    sget-object v17, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 336
    move-object v11, v3

    move v12, v6

    move v2, v13

    move v13, v5

    invoke-direct/range {v11 .. v17}, Landroid/graphics/RadialGradient;-><init>(FFFIILandroid/graphics/Shader$TileMode;)V

    check-cast v3, Landroid/graphics/Shader;

    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 341
    mul-float/2addr v4, v9

    iget-object v1, v0, Lx9/q4/b$PaperDrawable;->glow:Landroid/graphics/Paint;

    invoke-virtual {v7, v6, v5, v4, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 343
    iget v1, v8, Landroid/graphics/Rect;->left:I

    int-to-float v4, v1

    .line 344
    .local v4, "gx2":F
    iget v1, v8, Landroid/graphics/Rect;->top:I

    int-to-float v1, v1

    const v3, 0x3f75c28f    # 0.96f

    mul-float/2addr v3, v10

    add-float/2addr v3, v1

    .line 345
    .local v3, "gy2":F
    iget-object v1, v0, Lx9/q4/b$PaperDrawable;->glow:Landroid/graphics/Paint;

    new-instance v19, Landroid/graphics/RadialGradient;

    .line 346
    const v20, 0x3f47ae14    # 0.78f

    mul-float v14, v9, v20

    .line 347
    const/16 v11, 0xaa

    const/16 v12, 0xe5

    const/16 v13, 0xdd

    const/16 v15, 0xcb

    invoke-static {v11, v12, v13, v15}, Landroid/graphics/Color;->argb(IIII)I

    move-result v16

    invoke-static {v2, v12, v13, v15}, Landroid/graphics/Color;->argb(IIII)I

    move-result v2

    .line 348
    sget-object v17, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 345
    move-object/from16 v11, v19

    move v12, v4

    move v13, v3

    move/from16 v15, v16

    move/from16 v16, v2

    invoke-direct/range {v11 .. v17}, Landroid/graphics/RadialGradient;-><init>(FFFIILandroid/graphics/Shader$TileMode;)V

    move-object/from16 v2, v19

    check-cast v2, Landroid/graphics/Shader;

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 350
    mul-float v1, v9, v20

    iget-object v2, v0, Lx9/q4/b$PaperDrawable;->glow:Landroid/graphics/Paint;

    invoke-virtual {v7, v4, v3, v1, v2}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 351
    iget-object v1, v0, Lx9/q4/b$PaperDrawable;->glow:Landroid/graphics/Paint;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 353
    iget-object v1, v0, Lx9/q4/b$PaperDrawable;->line:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 354
    iget-object v1, v0, Lx9/q4/b$PaperDrawable;->line:Landroid/graphics/Paint;

    const/high16 v11, 0x44870000    # 1080.0f

    div-float v2, v9, v11

    const/high16 v12, 0x3fc00000    # 1.5f

    mul-float/2addr v2, v12

    const/high16 v12, 0x3f800000    # 1.0f

    invoke-static {v12, v2}, Ljava/lang/Math;->max(FF)F

    move-result v2

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 355
    iget-object v1, v0, Lx9/q4/b$PaperDrawable;->line:Landroid/graphics/Paint;

    const/16 v2, 0xd8

    const/16 v12, 0xc9

    const/16 v13, 0x69

    const/16 v14, 0xde

    invoke-static {v13, v14, v2, v12}, Landroid/graphics/Color;->argb(IIII)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 356
    iget v1, v8, Landroid/graphics/Rect;->top:I

    int-to-float v1, v1

    const v2, 0x3e851eb8    # 0.26f

    mul-float/2addr v2, v10

    add-float v12, v1, v2

    .line 357
    .local v12, "top":F
    iget v1, v8, Landroid/graphics/Rect;->top:I

    int-to-float v1, v1

    const v2, 0x3f23d70a    # 0.64f

    mul-float/2addr v2, v10

    add-float v13, v1, v2

    .line 358
    .local v13, "bottom":F
    const/4 v1, 0x0

    move v14, v1

    .local v14, "i":I
    :goto_0
    const/4 v1, 0x5

    if-ge v14, v1, :cond_0

    .line 359
    iget v1, v8, Landroid/graphics/Rect;->left:I

    int-to-float v1, v1

    mul-int/lit8 v2, v14, 0x24

    add-int/lit16 v2, v2, 0x32c

    int-to-float v2, v2

    mul-float/2addr v2, v9

    div-float/2addr v2, v11

    add-float v15, v1, v2

    .line 360
    .local v15, "x":F
    iget-object v2, v0, Lx9/q4/b$PaperDrawable;->line:Landroid/graphics/Paint;

    move-object/from16 v1, p1

    move-object/from16 v16, v2

    move v2, v15

    move/from16 v17, v3

    .end local v3    # "gy2":F
    .local v17, "gy2":F
    move v3, v12

    move/from16 v18, v4

    .end local v4    # "gx2":F
    .local v18, "gx2":F
    move v4, v15

    move/from16 v19, v5

    .end local v5    # "gy1":F
    .local v19, "gy1":F
    move v5, v13

    move/from16 v20, v6

    .end local v6    # "gx1":F
    .local v20, "gx1":F
    move-object/from16 v6, v16

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 358
    .end local v15    # "x":F
    add-int/lit8 v14, v14, 0x1

    move/from16 v3, v17

    move/from16 v4, v18

    move/from16 v5, v19

    move/from16 v6, v20

    goto :goto_0

    .line 362
    .end local v14    # "i":I
    .end local v17    # "gy2":F
    .end local v18    # "gx2":F
    .end local v19    # "gy1":F
    .end local v20    # "gx1":F
    .restart local v3    # "gy2":F
    .restart local v4    # "gx2":F
    .restart local v5    # "gy1":F
    .restart local v6    # "gx1":F
    :cond_0
    return-void

    :array_0
    .array-data 1
        -0x13t
        0x55t
        0xbt
        0x4ct
        0x6et
        0x1ft
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x72t
        0x34t
        0x65t
        0x3at
        0xft
        0x6ct
        -0x47t
        -0x5ct
    .end array-data

    :array_2
    .array-data 1
        -0x1et
        -0x26t
        0x34t
        -0x21t
        -0x1ct
        -0x2t
        -0x74t
        -0x78t
        -0xat
        -0x69t
        0x6et
        -0x4dt
        -0x5bt
        -0x5et
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x7bt
        -0x41t
        0x40t
        -0x63t
        -0x75t
        -0x75t
        -0x1et
        -0x14t
    .end array-data
.end method

.method public getOpacity()I
    .locals 1

    .line 376
    const/4 v0, -0x3

    return v0
.end method

.method public setAlpha(I)V
    .locals 1
    .param p1, "alpha"    # I

    .line 365
    iget-object v0, p0, Lx9/q4/b$PaperDrawable;->fill:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 366
    iget-object v0, p0, Lx9/q4/b$PaperDrawable;->line:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 367
    iget-object v0, p0, Lx9/q4/b$PaperDrawable;->glow:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 368
    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 1
    .param p1, "colorFilter"    # Landroid/graphics/ColorFilter;

    .line 371
    iget-object v0, p0, Lx9/q4/b$PaperDrawable;->fill:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 372
    iget-object v0, p0, Lx9/q4/b$PaperDrawable;->line:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 373
    iget-object v0, p0, Lx9/q4/b$PaperDrawable;->glow:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 374
    return-void
.end method

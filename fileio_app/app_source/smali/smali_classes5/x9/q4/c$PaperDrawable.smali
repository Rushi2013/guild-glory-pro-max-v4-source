.class final Lx9/q4/c$PaperDrawable;
.super Landroid/graphics/drawable/Drawable;
.source "c.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx9/q4/c;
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
        "Lx9/q4/c$PaperDrawable;",
        "Landroid/graphics/drawable/Drawable;",
        "(Lx9/q4/c;)V",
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

.field final synthetic this$0:Lx9/q4/c;


# direct methods
.method public constructor <init>(Lx9/q4/c;)V
    .locals 2
    .param p1, "this$0"    # Lx9/q4/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 254
    iput-object p1, p0, Lx9/q4/c$PaperDrawable;->this$0:Lx9/q4/c;

    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 255
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lx9/q4/c$PaperDrawable;->fill:Landroid/graphics/Paint;

    .line 256
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lx9/q4/c$PaperDrawable;->line:Landroid/graphics/Paint;

    .line 257
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lx9/q4/c$PaperDrawable;->glow:Landroid/graphics/Paint;

    .line 254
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

    .line 260
    invoke-virtual/range {p0 .. p0}, Lx9/q4/c$PaperDrawable;->getBounds()Landroid/graphics/Rect;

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

    .line 261
    .local v8, "b":Landroid/graphics/Rect;
    invoke-virtual {v8}, Landroid/graphics/Rect;->width()I

    move-result v1

    int-to-float v9, v1

    .line 262
    .local v9, "w":F
    invoke-virtual {v8}, Landroid/graphics/Rect;->height()I

    move-result v1

    int-to-float v10, v1

    .line 264
    .local v10, "h":F
    iget-object v1, v0, Lx9/q4/c$PaperDrawable;->fill:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 265
    iget-object v1, v0, Lx9/q4/c$PaperDrawable;->fill:Landroid/graphics/Paint;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 266
    iget-object v1, v0, Lx9/q4/c$PaperDrawable;->fill:Landroid/graphics/Paint;

    invoke-static {}, Lx9/q4/c;->access$getPAPER$cp()I

    move-result v3

    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 267
    iget-object v1, v0, Lx9/q4/c$PaperDrawable;->fill:Landroid/graphics/Paint;

    invoke-virtual {v7, v8, v1}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 269
    iget v1, v8, Landroid/graphics/Rect;->left:I

    int-to-float v1, v1

    const v3, 0x3f6147ae    # 0.88f

    mul-float/2addr v3, v9

    add-float v6, v1, v3

    .line 270
    .local v6, "gx1":F
    iget v1, v8, Landroid/graphics/Rect;->top:I

    int-to-float v1, v1

    const v3, 0x3d23d70a    # 0.04f

    mul-float/2addr v3, v10

    add-float v5, v1, v3

    .line 271
    .local v5, "gy1":F
    iget-object v1, v0, Lx9/q4/c$PaperDrawable;->glow:Landroid/graphics/Paint;

    new-instance v3, Landroid/graphics/RadialGradient;

    .line 272
    const v4, 0x3f3851ec    # 0.72f

    mul-float v14, v9, v4

    .line 273
    const/16 v11, 0xbe

    const/16 v12, 0xff

    invoke-static {v11, v12, v12, v12}, Landroid/graphics/Color;->argb(IIII)I

    move-result v15

    const/4 v13, 0x0

    invoke-static {v13, v12, v12, v12}, Landroid/graphics/Color;->argb(IIII)I

    move-result v16

    .line 274
    sget-object v17, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 271
    move-object v11, v3

    move v12, v6

    move v2, v13

    move v13, v5

    invoke-direct/range {v11 .. v17}, Landroid/graphics/RadialGradient;-><init>(FFFIILandroid/graphics/Shader$TileMode;)V

    check-cast v3, Landroid/graphics/Shader;

    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 276
    mul-float/2addr v4, v9

    iget-object v1, v0, Lx9/q4/c$PaperDrawable;->glow:Landroid/graphics/Paint;

    invoke-virtual {v7, v6, v5, v4, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 278
    iget v1, v8, Landroid/graphics/Rect;->left:I

    int-to-float v4, v1

    .line 279
    .local v4, "gx2":F
    iget v1, v8, Landroid/graphics/Rect;->top:I

    int-to-float v1, v1

    const v3, 0x3f75c28f    # 0.96f

    mul-float/2addr v3, v10

    add-float/2addr v3, v1

    .line 280
    .local v3, "gy2":F
    iget-object v1, v0, Lx9/q4/c$PaperDrawable;->glow:Landroid/graphics/Paint;

    new-instance v19, Landroid/graphics/RadialGradient;

    .line 281
    const v20, 0x3f47ae14    # 0.78f

    mul-float v14, v9, v20

    .line 282
    const/16 v11, 0xaa

    const/16 v12, 0xe5

    const/16 v13, 0xdd

    const/16 v15, 0xcb

    invoke-static {v11, v12, v13, v15}, Landroid/graphics/Color;->argb(IIII)I

    move-result v16

    invoke-static {v2, v12, v13, v15}, Landroid/graphics/Color;->argb(IIII)I

    move-result v2

    .line 283
    sget-object v17, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 280
    move-object/from16 v11, v19

    move v12, v4

    move v13, v3

    move/from16 v15, v16

    move/from16 v16, v2

    invoke-direct/range {v11 .. v17}, Landroid/graphics/RadialGradient;-><init>(FFFIILandroid/graphics/Shader$TileMode;)V

    move-object/from16 v2, v19

    check-cast v2, Landroid/graphics/Shader;

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 285
    mul-float v1, v9, v20

    iget-object v2, v0, Lx9/q4/c$PaperDrawable;->glow:Landroid/graphics/Paint;

    invoke-virtual {v7, v4, v3, v1, v2}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 286
    iget-object v1, v0, Lx9/q4/c$PaperDrawable;->glow:Landroid/graphics/Paint;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 288
    iget-object v1, v0, Lx9/q4/c$PaperDrawable;->line:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 289
    iget-object v1, v0, Lx9/q4/c$PaperDrawable;->line:Landroid/graphics/Paint;

    const/high16 v11, 0x44870000    # 1080.0f

    div-float v2, v9, v11

    const/high16 v12, 0x3fc00000    # 1.5f

    mul-float/2addr v2, v12

    const/high16 v12, 0x3f800000    # 1.0f

    invoke-static {v12, v2}, Ljava/lang/Math;->max(FF)F

    move-result v2

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 290
    iget-object v1, v0, Lx9/q4/c$PaperDrawable;->line:Landroid/graphics/Paint;

    const/16 v2, 0xd8

    const/16 v12, 0xc9

    const/16 v13, 0x69

    const/16 v14, 0xde

    invoke-static {v13, v14, v2, v12}, Landroid/graphics/Color;->argb(IIII)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 291
    iget v1, v8, Landroid/graphics/Rect;->top:I

    int-to-float v1, v1

    const v2, 0x3e851eb8    # 0.26f

    mul-float/2addr v2, v10

    add-float v12, v1, v2

    .line 292
    .local v12, "top":F
    iget v1, v8, Landroid/graphics/Rect;->top:I

    int-to-float v1, v1

    const v2, 0x3f23d70a    # 0.64f

    mul-float/2addr v2, v10

    add-float v13, v1, v2

    .line 293
    .local v13, "bottom":F
    const/4 v1, 0x0

    move v14, v1

    .local v14, "i":I
    :goto_0
    const/4 v1, 0x5

    if-ge v14, v1, :cond_0

    .line 294
    iget v1, v8, Landroid/graphics/Rect;->left:I

    int-to-float v1, v1

    mul-int/lit8 v2, v14, 0x24

    add-int/lit16 v2, v2, 0x32c

    int-to-float v2, v2

    mul-float/2addr v2, v9

    div-float/2addr v2, v11

    add-float v15, v1, v2

    .line 295
    .local v15, "x":F
    iget-object v2, v0, Lx9/q4/c$PaperDrawable;->line:Landroid/graphics/Paint;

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

    .line 293
    .end local v15    # "x":F
    add-int/lit8 v14, v14, 0x1

    move/from16 v3, v17

    move/from16 v4, v18

    move/from16 v5, v19

    move/from16 v6, v20

    goto :goto_0

    .line 297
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
        -0x59t
        0x31t
        0x51t
        0x46t
        0x50t
        0x2dt
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x3ct
        0x50t
        0x3ft
        0x30t
        0x31t
        0x5et
        0x11t
        -0xat
    .end array-data

    :array_2
    .array-data 1
        0x6dt
        0x37t
        -0x30t
        0x44t
        -0x4at
        -0x13t
        -0x1t
        0x2dt
        0x79t
        0x7at
        -0x76t
        0x28t
        -0x9t
        -0x4ft
    .end array-data

    nop

    :array_3
    .array-data 1
        0xat
        0x52t
        -0x5ct
        0x6t
        -0x27t
        -0x68t
        -0x6ft
        0x49t
    .end array-data
.end method

.method public getOpacity()I
    .locals 1

    .line 311
    const/4 v0, -0x3

    return v0
.end method

.method public setAlpha(I)V
    .locals 1
    .param p1, "alpha"    # I

    .line 300
    iget-object v0, p0, Lx9/q4/c$PaperDrawable;->fill:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 301
    iget-object v0, p0, Lx9/q4/c$PaperDrawable;->line:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 302
    iget-object v0, p0, Lx9/q4/c$PaperDrawable;->glow:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 303
    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 1
    .param p1, "colorFilter"    # Landroid/graphics/ColorFilter;

    .line 306
    iget-object v0, p0, Lx9/q4/c$PaperDrawable;->fill:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 307
    iget-object v0, p0, Lx9/q4/c$PaperDrawable;->line:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 308
    iget-object v0, p0, Lx9/q4/c$PaperDrawable;->glow:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 309
    return-void
.end method

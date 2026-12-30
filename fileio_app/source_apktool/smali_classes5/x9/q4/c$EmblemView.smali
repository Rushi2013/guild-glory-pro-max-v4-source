.class final Lx9/q4/c$EmblemView;
.super Landroid/view/View;
.source "c.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx9/q4/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "EmblemView"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\nH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"
    }
    d2 = {
        "Lx9/q4/c$EmblemView;",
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

    .line 388
    iput-object p1, p0, Lx9/q4/c$EmblemView;->this$0:Lx9/q4/c;

    invoke-direct {p0, p2}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 389
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lx9/q4/c$EmblemView;->p:Landroid/graphics/Paint;

    .line 388
    return-void

    :array_0
    .array-data 1
        -0x7et
        0x3bt
        -0x6bt
        -0x1dt
        0x1ct
        0x2et
        -0x53t
    .end array-data

    :array_1
    .array-data 1
        -0x1ft
        0x54t
        -0x5t
        -0x69t
        0x79t
        0x56t
        -0x27t
        -0x38t
    .end array-data
.end method


# virtual methods
.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 8
    .param p1, "canvas"    # Landroid/graphics/Canvas;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 392
    invoke-virtual {p0}, Lx9/q4/c$EmblemView;->getWidth()I

    move-result v0

    int-to-float v0, v0

    const/high16 v2, 0x40000000    # 2.0f

    div-float/2addr v0, v2

    .line 393
    .local v0, "cx":F
    invoke-virtual {p0}, Lx9/q4/c$EmblemView;->getHeight()I

    move-result v3

    int-to-float v3, v3

    div-float/2addr v3, v2

    .line 394
    .local v3, "cy":F
    iget-object v2, p0, Lx9/q4/c$EmblemView;->this$0:Lx9/q4/c;

    const/4 v4, 0x2

    invoke-static {v2, v4}, Lx9/q4/c;->access$px(Lx9/q4/c;I)I

    move-result v2

    int-to-float v2, v2

    const/high16 v4, 0x3f400000    # 0.75f

    mul-float/2addr v2, v4

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-static {v4, v2}, Ljava/lang/Math;->max(FF)F

    move-result v2

    .line 396
    .local v2, "thin":F
    iget-object v4, p0, Lx9/q4/c$EmblemView;->p:Landroid/graphics/Paint;

    sget-object v5, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 397
    iget-object v4, p0, Lx9/q4/c$EmblemView;->p:Landroid/graphics/Paint;

    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 398
    iget-object v4, p0, Lx9/q4/c$EmblemView;->p:Landroid/graphics/Paint;

    const/4 v5, 0x7

    new-array v6, v5, [B

    fill-array-data v6, :array_2

    new-array v7, v1, [B

    fill-array-data v7, :array_3

    invoke-static {v6, v7}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v6

    invoke-virtual {v4, v6}, Landroid/graphics/Paint;->setColor(I)V

    .line 399
    iget-object v4, p0, Lx9/q4/c$EmblemView;->this$0:Lx9/q4/c;

    const/16 v6, 0xcc

    invoke-static {v4, v6}, Lx9/q4/c;->access$px(Lx9/q4/c;I)I

    move-result v4

    int-to-float v4, v4

    iget-object v6, p0, Lx9/q4/c$EmblemView;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v3, v4, v6}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 400
    iget-object v4, p0, Lx9/q4/c$EmblemView;->p:Landroid/graphics/Paint;

    new-array v5, v5, [B

    fill-array-data v5, :array_4

    new-array v1, v1, [B

    fill-array-data v1, :array_5

    invoke-static {v5, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v4, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 401
    iget-object v1, p0, Lx9/q4/c$EmblemView;->this$0:Lx9/q4/c;

    const/16 v4, 0xb0

    invoke-static {v1, v4}, Lx9/q4/c;->access$px(Lx9/q4/c;I)I

    move-result v1

    int-to-float v1, v1

    iget-object v5, p0, Lx9/q4/c$EmblemView;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v3, v1, v5}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 403
    iget-object v1, p0, Lx9/q4/c$EmblemView;->p:Landroid/graphics/Paint;

    sget-object v5, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v1, v5}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 404
    iget-object v1, p0, Lx9/q4/c$EmblemView;->p:Landroid/graphics/Paint;

    invoke-static {}, Lx9/q4/c;->access$getGREEN_B$cp()I

    move-result v5

    invoke-virtual {v1, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 405
    iget-object v1, p0, Lx9/q4/c$EmblemView;->this$0:Lx9/q4/c;

    invoke-static {v1, v4}, Lx9/q4/c;->access$px(Lx9/q4/c;I)I

    move-result v1

    int-to-float v1, v1

    sub-float v1, v3, v1

    iget-object v5, p0, Lx9/q4/c$EmblemView;->this$0:Lx9/q4/c;

    const/4 v6, 0x5

    invoke-static {v5, v6}, Lx9/q4/c;->access$px(Lx9/q4/c;I)I

    move-result v5

    int-to-float v5, v5

    iget-object v7, p0, Lx9/q4/c$EmblemView;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1, v5, v7}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 406
    iget-object v1, p0, Lx9/q4/c$EmblemView;->this$0:Lx9/q4/c;

    invoke-static {v1, v4}, Lx9/q4/c;->access$px(Lx9/q4/c;I)I

    move-result v1

    int-to-float v1, v1

    add-float/2addr v1, v3

    iget-object v4, p0, Lx9/q4/c$EmblemView;->this$0:Lx9/q4/c;

    invoke-static {v4, v6}, Lx9/q4/c;->access$px(Lx9/q4/c;I)I

    move-result v4

    int-to-float v4, v4

    iget-object v5, p0, Lx9/q4/c$EmblemView;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1, v4, v5}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 408
    iget-object v1, p0, Lx9/q4/c$EmblemView;->this$0:Lx9/q4/c;

    const/16 v4, 0x52

    invoke-static {v1, v4}, Lx9/q4/c;->access$px(Lx9/q4/c;I)I

    move-result v1

    int-to-float v1, v1

    .line 409
    .local v1, "cr":F
    iget-object v4, p0, Lx9/q4/c$EmblemView;->p:Landroid/graphics/Paint;

    const/4 v5, -0x1

    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 410
    iget-object v4, p0, Lx9/q4/c$EmblemView;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v3, v1, v4}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 411
    iget-object v4, p0, Lx9/q4/c$EmblemView;->p:Landroid/graphics/Paint;

    sget-object v5, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 412
    iget-object v4, p0, Lx9/q4/c$EmblemView;->p:Landroid/graphics/Paint;

    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 413
    iget-object v4, p0, Lx9/q4/c$EmblemView;->p:Landroid/graphics/Paint;

    invoke-static {}, Lx9/q4/c;->access$getHAIR$cp()I

    move-result v5

    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 414
    iget-object v4, p0, Lx9/q4/c$EmblemView;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v3, v1, v4}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 416
    iget-object v4, p0, Lx9/q4/c$EmblemView;->this$0:Lx9/q4/c;

    iget-object v5, p0, Lx9/q4/c$EmblemView;->this$0:Lx9/q4/c;

    const/16 v6, 0x32

    invoke-static {v5, v6}, Lx9/q4/c;->access$px(Lx9/q4/c;I)I

    move-result v5

    int-to-float v5, v5

    invoke-static {v4, p1, v0, v3, v5}, Lx9/q4/c;->access$drawG(Lx9/q4/c;Landroid/graphics/Canvas;FFF)V

    .line 417
    return-void

    nop

    :array_0
    .array-data 1
        -0x79t
        -0x38t
        -0x62t
        0x5at
        0x40t
        0x11t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x1ct
        -0x57t
        -0x10t
        0x2ct
        0x21t
        0x62t
        -0x23t
        0x5ft
    .end array-data

    :array_2
    .array-data 1
        -0x2et
        -0xct
        -0x4ct
        0x5bt
        0x45t
        -0x47t
        0x73t
    .end array-data

    :array_3
    .array-data 1
        -0xft
        -0x50t
        -0xft
        0x1ft
        0x7dt
        -0x6t
        0x4at
        -0xdt
    .end array-data

    :array_4
    .array-data 1
        0x1ct
        0x25t
        -0x4et
        0x41t
        -0x9t
        -0x49t
        0x44t
    .end array-data

    :array_5
    .array-data 1
        0x3ft
        0x66t
        -0xct
        0x2t
        -0x31t
        -0xbt
        0x7ct
        -0x5dt
    .end array-data
.end method

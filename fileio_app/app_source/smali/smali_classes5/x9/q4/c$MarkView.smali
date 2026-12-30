.class final Lx9/q4/c$MarkView;
.super Landroid/view/View;
.source "c.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx9/q4/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "MarkView"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\nH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"
    }
    d2 = {
        "Lx9/q4/c$MarkView;",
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

    .line 314
    iput-object p1, p0, Lx9/q4/c$MarkView;->this$0:Lx9/q4/c;

    invoke-direct {p0, p2}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 315
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lx9/q4/c$MarkView;->p:Landroid/graphics/Paint;

    .line 314
    return-void

    :array_0
    .array-data 1
        -0x47t
        -0x71t
        0x3t
        0x38t
        0x22t
        -0x12t
        -0x28t
    .end array-data

    :array_1
    .array-data 1
        -0x26t
        -0x20t
        0x6dt
        0x4ct
        0x47t
        -0x6at
        -0x54t
        -0x6dt
    .end array-data
.end method


# virtual methods
.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 9
    .param p1, "canvas"    # Landroid/graphics/Canvas;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 318
    invoke-virtual {p0}, Lx9/q4/c$MarkView;->getWidth()I

    move-result v0

    invoke-virtual {p0}, Lx9/q4/c$MarkView;->getHeight()I

    move-result v1

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    int-to-float v0, v0

    .line 319
    .local v0, "s":F
    const/4 v1, 0x0

    cmpg-float v2, v0, v1

    if-gtz v2, :cond_0

    return-void

    .line 320
    :cond_0
    iget-object v2, p0, Lx9/q4/c$MarkView;->p:Landroid/graphics/Paint;

    sget-object v3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 321
    iget-object v2, p0, Lx9/q4/c$MarkView;->p:Landroid/graphics/Paint;

    invoke-static {}, Lx9/q4/c;->access$getINK$cp()I

    move-result v3

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 322
    const v2, 0x3e8f5c29    # 0.28f

    mul-float v3, v0, v2

    .line 323
    .local v3, "r":F
    new-instance v4, Landroid/graphics/RectF;

    invoke-direct {v4, v1, v1, v0, v0}, Landroid/graphics/RectF;-><init>(FFFF)V

    iget-object v1, p0, Lx9/q4/c$MarkView;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v4, v3, v3, v1}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 325
    new-instance v1, Landroid/graphics/Path;

    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    move-object v4, v1

    .local v4, "$this$onDraw_u24lambda_u240":Landroid/graphics/Path;
    const/4 v5, 0x0

    .line 326
    .local v5, "$i$a$-apply-c$MarkView$onDraw$tri$1":I
    const v6, 0x3eb851ec    # 0.36f

    mul-float v7, v0, v6

    mul-float/2addr v2, v0

    invoke-virtual {v4, v7, v2}, Landroid/graphics/Path;->moveTo(FF)V

    .line 327
    const v2, 0x3f3851ec    # 0.72f

    mul-float v7, v0, v2

    const/high16 v8, 0x3f000000    # 0.5f

    mul-float/2addr v8, v0

    invoke-virtual {v4, v7, v8}, Landroid/graphics/Path;->lineTo(FF)V

    .line 328
    mul-float/2addr v6, v0

    mul-float/2addr v2, v0

    invoke-virtual {v4, v6, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 329
    invoke-virtual {v4}, Landroid/graphics/Path;->close()V

    .line 330
    nop

    .line 325
    .end local v4    # "$this$onDraw_u24lambda_u240":Landroid/graphics/Path;
    .end local v5    # "$i$a$-apply-c$MarkView$onDraw$tri$1":I
    nop

    .line 331
    .local v1, "tri":Landroid/graphics/Path;
    iget-object v2, p0, Lx9/q4/c$MarkView;->p:Landroid/graphics/Paint;

    invoke-static {}, Lx9/q4/c;->access$getCREAM$cp()I

    move-result v4

    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 332
    iget-object v2, p0, Lx9/q4/c$MarkView;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 334
    iget-object v2, p0, Lx9/q4/c$MarkView;->p:Landroid/graphics/Paint;

    invoke-static {}, Lx9/q4/c;->access$getGREEN_B$cp()I

    move-result v4

    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 335
    const v2, 0x3f4ccccd    # 0.8f

    mul-float/2addr v2, v0

    const v4, 0x3e6147ae    # 0.22f

    mul-float/2addr v4, v0

    const v5, 0x3d6147ae    # 0.055f

    mul-float/2addr v5, v0

    iget-object v6, p0, Lx9/q4/c$MarkView;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v2, v4, v5, v6}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 336
    return-void

    :array_0
    .array-data 1
        -0x3ft
        -0x17t
        -0x4bt
        0x71t
        -0x1at
        0x2at
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x5et
        -0x78t
        -0x25t
        0x7t
        -0x79t
        0x59t
        -0x7ft
        0x26t
    .end array-data
.end method

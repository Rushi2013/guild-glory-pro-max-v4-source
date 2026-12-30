.class public final LZ/E;
.super LZ/H;
.source "SourceFile"


# instance fields
.field public final a:LZ/i;


# direct methods
.method public constructor <init>(LZ/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ/E;->a:LZ/i;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()LY/e;
    .locals 5

    .line 1
    iget-object v0, p0, LZ/E;->a:LZ/i;

    .line 2
    .line 3
    iget-object v1, v0, LZ/i;->b:Landroid/graphics/RectF;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    new-instance v1, Landroid/graphics/RectF;

    .line 8
    .line 9
    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, v0, LZ/i;->b:Landroid/graphics/RectF;

    .line 13
    .line 14
    :cond_0
    iget-object v1, v0, LZ/i;->b:Landroid/graphics/RectF;

    .line 15
    .line 16
    invoke-static {v1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, v0, LZ/i;->a:Landroid/graphics/Path;

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    .line 23
    .line 24
    .line 25
    new-instance v0, LY/e;

    .line 26
    .line 27
    iget v2, v1, Landroid/graphics/RectF;->left:F

    .line 28
    .line 29
    iget v3, v1, Landroid/graphics/RectF;->top:F

    .line 30
    .line 31
    iget v4, v1, Landroid/graphics/RectF;->right:F

    .line 32
    .line 33
    iget v1, v1, Landroid/graphics/RectF;->bottom:F

    .line 34
    .line 35
    invoke-direct {v0, v2, v3, v4, v1}, LY/e;-><init>(FFFF)V

    .line 36
    .line 37
    .line 38
    return-object v0
.end method

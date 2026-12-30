.class public final LZ/G;
.super LZ/H;
.source "SourceFile"


# instance fields
.field public final a:LY/g;

.field public final b:LZ/i;


# direct methods
.method public constructor <init>(LY/g;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ/G;->a:LY/g;

    .line 5
    .line 6
    invoke-static {p1}, LY/h;->x(LY/g;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-static {}, LZ/J;->h()LZ/i;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0, p1}, LZ/I;->a(LZ/I;LY/g;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    iput-object v0, p0, LZ/G;->b:LZ/i;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final a()LY/e;
    .locals 5

    .line 1
    new-instance v0, LY/e;

    .line 2
    .line 3
    iget-object v1, p0, LZ/G;->a:LY/g;

    .line 4
    .line 5
    iget v2, v1, LY/g;->a:F

    .line 6
    .line 7
    iget v3, v1, LY/g;->c:F

    .line 8
    .line 9
    iget v4, v1, LY/g;->d:F

    .line 10
    .line 11
    iget v1, v1, LY/g;->b:F

    .line 12
    .line 13
    invoke-direct {v0, v2, v1, v3, v4}, LY/e;-><init>(FFFF)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, LZ/G;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, LZ/G;

    .line 12
    .line 13
    iget-object p1, p1, LZ/G;->a:LY/g;

    .line 14
    .line 15
    iget-object v1, p0, LZ/G;->a:LY/g;

    .line 16
    .line 17
    invoke-static {v1, p1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    return v0
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, LZ/G;->a:LY/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LY/g;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.class public final LW/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ/A;


# instance fields
.field public a:Lj/x;

.field public b:LZ/A;


# virtual methods
.method public final a(Lc0/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, LW/i;->b:LZ/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, LZ/A;->a(Lc0/b;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final b()Lc0/b;
    .locals 3

    .line 1
    iget-object v0, p0, LW/i;->b:LZ/A;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, LZ/A;->b()Lc0/b;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LW/i;->a:Lj/x;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    new-instance v1, Lj/x;

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v1, v2}, Lj/x;-><init>(I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v0}, Lj/x;->a(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, LW/i;->a:Lj/x;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {v1, v0}, Lj/x;->a(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-object v0

    .line 29
    :cond_1
    const-string v0, "GraphicsContext not provided"

    .line 30
    .line 31
    invoke-static {v0}, LY/h;->I(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    throw v0
.end method

.method public final c()V
    .locals 6

    .line 1
    iget-object v0, p0, LW/i;->a:Lj/x;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, v0, Lj/x;->a:[Ljava/lang/Object;

    .line 6
    .line 7
    iget v2, v0, Lj/x;->b:I

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    move v4, v3

    .line 11
    :goto_0
    if-ge v4, v2, :cond_0

    .line 12
    .line 13
    aget-object v5, v1, v4

    .line 14
    .line 15
    check-cast v5, Lc0/b;

    .line 16
    .line 17
    invoke-virtual {p0, v5}, LW/i;->a(Lc0/b;)V

    .line 18
    .line 19
    .line 20
    add-int/lit8 v4, v4, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v1, v0, Lj/x;->a:[Ljava/lang/Object;

    .line 24
    .line 25
    iget v2, v0, Lj/x;->b:I

    .line 26
    .line 27
    invoke-static {v1, v3, v2}, Ls1/k;->x0([Ljava/lang/Object;II)V

    .line 28
    .line 29
    .line 30
    iput v3, v0, Lj/x;->b:I

    .line 31
    .line 32
    :cond_1
    return-void
.end method

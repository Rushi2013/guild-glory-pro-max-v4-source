.class public final Lw/Y;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lz0/f;

.field public final b:Lz0/G;

.field public final c:I

.field public final d:I

.field public final e:Z

.field public final f:I

.field public final g:LL0/b;

.field public final h:LE0/e;

.field public final i:Ljava/util/List;

.field public j:LA0/t;

.field public k:LL0/k;


# direct methods
.method public constructor <init>(Lz0/f;Lz0/G;IIZILL0/b;LE0/e;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw/Y;->a:Lz0/f;

    .line 5
    .line 6
    iput-object p2, p0, Lw/Y;->b:Lz0/G;

    .line 7
    .line 8
    iput p3, p0, Lw/Y;->c:I

    .line 9
    .line 10
    iput p4, p0, Lw/Y;->d:I

    .line 11
    .line 12
    iput-boolean p5, p0, Lw/Y;->e:Z

    .line 13
    .line 14
    iput p6, p0, Lw/Y;->f:I

    .line 15
    .line 16
    iput-object p7, p0, Lw/Y;->g:LL0/b;

    .line 17
    .line 18
    iput-object p8, p0, Lw/Y;->h:LE0/e;

    .line 19
    .line 20
    iput-object p9, p0, Lw/Y;->i:Ljava/util/List;

    .line 21
    .line 22
    if-lez p3, :cond_2

    .line 23
    .line 24
    if-lez p4, :cond_1

    .line 25
    .line 26
    if-gt p4, p3, :cond_0

    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 30
    .line 31
    const-string p2, "minLines greater than maxLines"

    .line 32
    .line 33
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p1

    .line 37
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 38
    .line 39
    const-string p2, "no minLines"

    .line 40
    .line 41
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p1

    .line 45
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 46
    .line 47
    const-string p2, "no maxLines"

    .line 48
    .line 49
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p1
.end method


# virtual methods
.method public final a(LL0/k;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lw/Y;->j:LA0/t;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lw/Y;->k:LL0/k;

    .line 6
    .line 7
    if-ne p1, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, LA0/t;->b()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    :cond_0
    iput-object p1, p0, Lw/Y;->k:LL0/k;

    .line 16
    .line 17
    iget-object v0, p0, Lw/Y;->b:Lz0/G;

    .line 18
    .line 19
    invoke-static {v0, p1}, LY/h;->E(Lz0/G;LL0/k;)Lz0/G;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    new-instance v0, LA0/t;

    .line 24
    .line 25
    iget-object v2, p0, Lw/Y;->a:Lz0/f;

    .line 26
    .line 27
    iget-object v4, p0, Lw/Y;->i:Ljava/util/List;

    .line 28
    .line 29
    iget-object v5, p0, Lw/Y;->g:LL0/b;

    .line 30
    .line 31
    iget-object v6, p0, Lw/Y;->h:LE0/e;

    .line 32
    .line 33
    move-object v1, v0

    .line 34
    invoke-direct/range {v1 .. v6}, LA0/t;-><init>(Lz0/f;Lz0/G;Ljava/util/List;LL0/b;LE0/e;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    iput-object v0, p0, Lw/Y;->j:LA0/t;

    .line 38
    .line 39
    return-void
.end method

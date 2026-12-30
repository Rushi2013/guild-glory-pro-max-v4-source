.class public abstract Ls/x;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F

.field public static final b:Ls/l;


# direct methods
.method static constructor <clinit>()V
    .locals 20

    .line 1
    const/4 v0, 0x1

    .line 2
    int-to-float v0, v0

    .line 3
    sput v0, Ls/x;->a:F

    .line 4
    .line 5
    new-instance v6, Ls/v;

    .line 6
    .line 7
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    sget-object v13, Ls1/t;->d:Ls1/t;

    .line 11
    .line 12
    sget-object v17, Lp/N;->d:Lp/N;

    .line 13
    .line 14
    sget-object v0, Lv1/j;->d:Lv1/j;

    .line 15
    .line 16
    invoke-static {v0}, LM1/x;->a(Lv1/i;)LR1/d;

    .line 17
    .line 18
    .line 19
    move-result-object v9

    .line 20
    invoke-static {}, La/a;->b()LL0/c;

    .line 21
    .line 22
    .line 23
    move-result-object v10

    .line 24
    const/16 v0, 0xf

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-static {v1, v1, v0}, LF1/a;->b(III)J

    .line 28
    .line 29
    .line 30
    move-result-wide v11

    .line 31
    new-instance v0, Ls/l;

    .line 32
    .line 33
    move-object v1, v0

    .line 34
    const/16 v16, 0x0

    .line 35
    .line 36
    const/16 v18, 0x0

    .line 37
    .line 38
    const/4 v2, 0x0

    .line 39
    const/4 v3, 0x0

    .line 40
    const/4 v4, 0x0

    .line 41
    const/4 v5, 0x0

    .line 42
    const/4 v7, 0x0

    .line 43
    const/4 v8, 0x0

    .line 44
    const/4 v14, 0x0

    .line 45
    const/4 v15, 0x0

    .line 46
    const/16 v19, 0x0

    .line 47
    .line 48
    invoke-direct/range {v1 .. v19}, Ls/l;-><init>(Ls/m;IZFLo0/F;FZLR1/d;LL0/b;JLjava/util/List;IIILp/N;II)V

    .line 49
    .line 50
    .line 51
    sput-object v0, Ls/x;->b:Ls/l;

    .line 52
    .line 53
    return-void
.end method

.method public static final a(LG/p;)Ls/u;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    sget-object v2, Ls/u;->w:Ly/s;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LG/p;->d(I)Z

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    invoke-virtual {p0, v0}, LG/p;->d(I)Z

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    or-int/2addr v3, v4

    .line 15
    invoke-virtual {p0}, LG/p;->K()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    if-nez v3, :cond_0

    .line 20
    .line 21
    sget-object v3, LG/l;->a:LG/W;

    .line 22
    .line 23
    if-ne v4, v3, :cond_1

    .line 24
    .line 25
    :cond_0
    new-instance v4, Ls/w;

    .line 26
    .line 27
    invoke-direct {v4, v0, v0}, Ls/w;-><init>(II)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v4}, LG/p;->e0(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    move-object v3, v4

    .line 34
    check-cast v3, Lkotlin/jvm/functions/Function0;

    .line 35
    .line 36
    const/4 v5, 0x0

    .line 37
    const/4 v6, 0x4

    .line 38
    move-object v4, p0

    .line 39
    invoke-static/range {v1 .. v6}, Li0/c;->G([Ljava/lang/Object;Ly/s;Lkotlin/jvm/functions/Function0;LG/p;II)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    check-cast p0, Ls/u;

    .line 44
    .line 45
    return-object p0
.end method

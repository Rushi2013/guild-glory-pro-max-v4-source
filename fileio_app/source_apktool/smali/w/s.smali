.class public final Lw/s;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:I

.field public final synthetic i:Lu/c;

.field public final synthetic j:LF0/y;

.field public final synthetic k:Lw/Q;

.field public final synthetic l:Lw/p0;

.field public final synthetic m:LD/N;


# direct methods
.method public constructor <init>(Lu/c;LF0/y;Lw/Q;Lw/p0;LD/N;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw/s;->i:Lu/c;

    .line 2
    .line 3
    iput-object p2, p0, Lw/s;->j:LF0/y;

    .line 4
    .line 5
    iput-object p3, p0, Lw/s;->k:Lw/Q;

    .line 6
    .line 7
    iput-object p4, p0, Lw/s;->l:Lw/p0;

    .line 8
    .line 9
    iput-object p5, p0, Lw/s;->m:LD/N;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lx1/i;-><init>(ILv1/d;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 7

    .line 1
    new-instance p1, Lw/s;

    .line 2
    .line 3
    iget-object v4, p0, Lw/s;->l:Lw/p0;

    .line 4
    .line 5
    iget-object v5, p0, Lw/s;->m:LD/N;

    .line 6
    .line 7
    iget-object v1, p0, Lw/s;->i:Lu/c;

    .line 8
    .line 9
    iget-object v2, p0, Lw/s;->j:LF0/y;

    .line 10
    .line 11
    iget-object v3, p0, Lw/s;->k:Lw/Q;

    .line 12
    .line 13
    move-object v0, p1

    .line 14
    move-object v6, p2

    .line 15
    invoke-direct/range {v0 .. v6}, Lw/s;-><init>(Lu/c;LF0/y;Lw/Q;Lw/p0;LD/N;Lv1/d;)V

    .line 16
    .line 17
    .line 18
    return-object p1
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lw1/a;->d:Lw1/a;

    .line 2
    .line 3
    iget v1, p0, Lw/s;->h:I

    .line 4
    .line 5
    sget-object v2, Lr1/m;->a:Lr1/m;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v3, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_2

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lw/s;->k:Lw/Q;

    .line 28
    .line 29
    iget-object p1, p1, Lw/Q;->a:Lw/Y;

    .line 30
    .line 31
    iget-object v1, p0, Lw/s;->l:Lw/p0;

    .line 32
    .line 33
    iget-object v1, v1, Lw/p0;->a:Lz0/D;

    .line 34
    .line 35
    iput v3, p0, Lw/s;->h:I

    .line 36
    .line 37
    iget-object v4, p0, Lw/s;->j:LF0/y;

    .line 38
    .line 39
    iget-wide v4, v4, LF0/y;->b:J

    .line 40
    .line 41
    invoke-static {v4, v5}, Lz0/F;->d(J)I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    iget-object v5, p0, Lw/s;->m:LD/N;

    .line 46
    .line 47
    invoke-virtual {v5, v4}, LD/N;->a(I)I

    .line 48
    .line 49
    .line 50
    iget-object v5, v1, Lz0/D;->a:Lz0/C;

    .line 51
    .line 52
    iget-object v5, v5, Lz0/C;->a:Lz0/f;

    .line 53
    .line 54
    iget-object v5, v5, Lz0/f;->a:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    if-ge v4, v5, :cond_2

    .line 61
    .line 62
    invoke-virtual {v1, v4}, Lz0/D;->b(I)LY/e;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    goto :goto_0

    .line 67
    :cond_2
    if-eqz v4, :cond_3

    .line 68
    .line 69
    sub-int/2addr v4, v3

    .line 70
    invoke-virtual {v1, v4}, Lz0/D;->b(I)LY/e;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    goto :goto_0

    .line 75
    :cond_3
    iget-object v1, p1, Lw/Y;->g:LL0/b;

    .line 76
    .line 77
    iget-object v3, p1, Lw/Y;->h:LE0/e;

    .line 78
    .line 79
    iget-object p1, p1, Lw/Y;->b:Lz0/G;

    .line 80
    .line 81
    invoke-static {p1, v1, v3}, Lw/c0;->b(Lz0/G;LL0/b;LE0/e;)J

    .line 82
    .line 83
    .line 84
    move-result-wide v3

    .line 85
    new-instance p1, LY/e;

    .line 86
    .line 87
    const-wide v5, 0xffffffffL

    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    and-long/2addr v3, v5

    .line 93
    long-to-int v1, v3

    .line 94
    int-to-float v1, v1

    .line 95
    const/4 v3, 0x0

    .line 96
    const/high16 v4, 0x3f800000    # 1.0f

    .line 97
    .line 98
    invoke-direct {p1, v3, v3, v4, v1}, LY/e;-><init>(FFFF)V

    .line 99
    .line 100
    .line 101
    :goto_0
    iget-object v1, p0, Lw/s;->i:Lu/c;

    .line 102
    .line 103
    invoke-virtual {v1, p1, p0}, Lu/c;->a(LY/e;Lx1/c;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    if-ne p1, v0, :cond_4

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_4
    move-object p1, v2

    .line 111
    :goto_1
    if-ne p1, v0, :cond_5

    .line 112
    .line 113
    return-object v0

    .line 114
    :cond_5
    :goto_2
    return-object v2
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LM1/w;

    .line 2
    .line 3
    check-cast p2, Lv1/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lw/s;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lw/s;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lw/s;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

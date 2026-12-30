.class public final Ls/h;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ls/u;

.field public final b:Ls/f;

.field public final c:Ls/c;

.field public final d:LA/l;


# direct methods
.method public constructor <init>(Ls/u;Ls/f;Ls/c;LA/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls/h;->a:Ls/u;

    .line 5
    .line 6
    iput-object p2, p0, Ls/h;->b:Ls/f;

    .line 7
    .line 8
    iput-object p3, p0, Ls/h;->c:Ls/c;

    .line 9
    .line 10
    iput-object p4, p0, Ls/h;->d:LA/l;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(ILjava/lang/Object;LG/p;I)V
    .locals 8

    .line 1
    const v0, -0x1b900aca

    .line 2
    .line 3
    .line 4
    invoke-virtual {p3, v0}, LG/p;->W(I)LG/p;

    .line 5
    .line 6
    .line 7
    and-int/lit8 v0, p4, 0x6

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p3, p1}, LG/p;->d(I)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x4

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x2

    .line 20
    :goto_0
    or-int/2addr v0, p4

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    move v0, p4

    .line 23
    :goto_1
    and-int/lit8 v1, p4, 0x30

    .line 24
    .line 25
    if-nez v1, :cond_3

    .line 26
    .line 27
    invoke-virtual {p3, p2}, LG/p;->h(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    const/16 v1, 0x20

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    const/16 v1, 0x10

    .line 37
    .line 38
    :goto_2
    or-int/2addr v0, v1

    .line 39
    :cond_3
    and-int/lit16 v1, p4, 0x180

    .line 40
    .line 41
    if-nez v1, :cond_5

    .line 42
    .line 43
    invoke-virtual {p3, p0}, LG/p;->f(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_4

    .line 48
    .line 49
    const/16 v1, 0x100

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_4
    const/16 v1, 0x80

    .line 53
    .line 54
    :goto_3
    or-int/2addr v0, v1

    .line 55
    :cond_5
    and-int/lit16 v1, v0, 0x93

    .line 56
    .line 57
    const/16 v2, 0x92

    .line 58
    .line 59
    if-ne v1, v2, :cond_7

    .line 60
    .line 61
    invoke-virtual {p3}, LG/p;->B()Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_6

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_6
    invoke-virtual {p3}, LG/p;->P()V

    .line 69
    .line 70
    .line 71
    goto :goto_5

    .line 72
    :cond_7
    :goto_4
    iget-object v1, p0, Ls/h;->a:Ls/u;

    .line 73
    .line 74
    iget-object v4, v1, Ls/u;->q:Lt/x;

    .line 75
    .line 76
    new-instance v1, LO0/u;

    .line 77
    .line 78
    const/4 v2, 0x5

    .line 79
    invoke-direct {v1, p1, v2, p0}, LO0/u;-><init>(IILjava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    const v2, -0x3128503e

    .line 83
    .line 84
    .line 85
    invoke-static {v2, v1, p3}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    shr-int/lit8 v1, v0, 0x3

    .line 90
    .line 91
    and-int/lit8 v1, v1, 0xe

    .line 92
    .line 93
    or-int/lit16 v1, v1, 0xc00

    .line 94
    .line 95
    shl-int/lit8 v0, v0, 0x3

    .line 96
    .line 97
    and-int/lit8 v0, v0, 0x70

    .line 98
    .line 99
    or-int v7, v1, v0

    .line 100
    .line 101
    move-object v2, p2

    .line 102
    move v3, p1

    .line 103
    move-object v6, p3

    .line 104
    invoke-static/range {v2 .. v7}, LY/d;->v(Ljava/lang/Object;ILt/x;LO/o;LG/p;I)V

    .line 105
    .line 106
    .line 107
    :goto_5
    invoke-virtual {p3}, LG/p;->t()LG/s0;

    .line 108
    .line 109
    .line 110
    move-result-object p3

    .line 111
    if-eqz p3, :cond_8

    .line 112
    .line 113
    new-instance v0, Ls/g;

    .line 114
    .line 115
    invoke-direct {v0, p0, p1, p2, p4}, Ls/g;-><init>(Ls/h;ILjava/lang/Object;I)V

    .line 116
    .line 117
    .line 118
    iput-object v0, p3, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 119
    .line 120
    :cond_8
    return-void
.end method

.method public final b(I)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Ls/h;->b:Ls/f;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v0, v0, Ls/f;->a:LA/l;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LA/l;->c(I)Lt/h;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget v1, v0, Lt/h;->a:I

    .line 13
    .line 14
    sub-int/2addr p1, v1

    .line 15
    iget-object v0, v0, Lt/h;->c:LF0/n;

    .line 16
    .line 17
    iget-object v0, v0, LF0/n;->a:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, LA/h0;

    .line 20
    .line 21
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v0, p1}, LA/h0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    const/4 p1, 0x0

    .line 29
    return-object p1
.end method

.method public final c()I
    .locals 1

    .line 1
    iget-object v0, p0, Ls/h;->b:Ls/f;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v0, v0, Ls/f;->a:LA/l;

    .line 7
    .line 8
    iget v0, v0, LA/l;->d:I

    .line 9
    .line 10
    return v0
.end method

.method public final d(I)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Ls/h;->d:LA/l;

    .line 2
    .line 3
    iget v1, v0, LA/l;->d:I

    .line 4
    .line 5
    sub-int v1, p1, v1

    .line 6
    .line 7
    if-ltz v1, :cond_0

    .line 8
    .line 9
    iget-object v0, v0, LA/l;->f:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v0, [Ljava/lang/Object;

    .line 12
    .line 13
    const-string v2, "<this>"

    .line 14
    .line 15
    invoke-static {v0, v2}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    array-length v2, v0

    .line 19
    add-int/lit8 v2, v2, -0x1

    .line 20
    .line 21
    if-gt v1, v2, :cond_0

    .line 22
    .line 23
    aget-object v0, v0, v1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    :goto_0
    if-nez v0, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, Ls/h;->b:Ls/f;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    iget-object v0, v0, Ls/f;->a:LA/l;

    .line 35
    .line 36
    invoke-virtual {v0, p1}, LA/l;->c(I)Lt/h;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget v1, v0, Lt/h;->a:I

    .line 41
    .line 42
    sub-int v1, p1, v1

    .line 43
    .line 44
    iget-object v0, v0, Lt/h;->c:LF0/n;

    .line 45
    .line 46
    iget-object v0, v0, LF0/n;->b:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v0, LA/y;

    .line 49
    .line 50
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v0, v1}, LA/y;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    if-nez v0, :cond_1

    .line 59
    .line 60
    new-instance v0, Lt/f;

    .line 61
    .line 62
    invoke-direct {v0, p1}, Lt/f;-><init>(I)V

    .line 63
    .line 64
    .line 65
    :cond_1
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    instance-of v0, p1, Ls/h;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_1
    check-cast p1, Ls/h;

    .line 12
    .line 13
    iget-object p1, p1, Ls/h;->b:Ls/f;

    .line 14
    .line 15
    iget-object v0, p0, Ls/h;->b:Ls/f;

    .line 16
    .line 17
    invoke-static {v0, p1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Ls/h;->b:Ls/f;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

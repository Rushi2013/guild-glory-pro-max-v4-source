.class public abstract Lm/l0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final synthetic a:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lm/i0;->e:Lm/i0;

    .line 2
    .line 3
    invoke-static {v0}, LY/h;->y(Lkotlin/jvm/functions/Function0;)Lr1/d;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static final a(Lm/h0;Ly/s;Ljava/lang/String;LG/p;II)Lm/a0;
    .locals 6

    .line 1
    and-int/lit8 p5, p5, 0x2

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const-string p2, "DeferredAnimation"

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p5, p4, 0xe

    .line 8
    .line 9
    xor-int/lit8 p5, p5, 0x6

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x4

    .line 14
    if-le p5, v2, :cond_1

    .line 15
    .line 16
    invoke-virtual {p3, p0}, LG/p;->f(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-nez v3, :cond_2

    .line 21
    .line 22
    :cond_1
    and-int/lit8 v3, p4, 0x6

    .line 23
    .line 24
    if-ne v3, v2, :cond_3

    .line 25
    .line 26
    :cond_2
    move v3, v0

    .line 27
    goto :goto_0

    .line 28
    :cond_3
    move v3, v1

    .line 29
    :goto_0
    invoke-virtual {p3}, LG/p;->K()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    sget-object v5, LG/l;->a:LG/W;

    .line 34
    .line 35
    if-nez v3, :cond_4

    .line 36
    .line 37
    if-ne v4, v5, :cond_5

    .line 38
    .line 39
    :cond_4
    new-instance v4, Lm/a0;

    .line 40
    .line 41
    invoke-direct {v4, p0, p1, p2}, Lm/a0;-><init>(Lm/h0;Ly/s;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p3, v4}, LG/p;->e0(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_5
    check-cast v4, Lm/a0;

    .line 48
    .line 49
    if-le p5, v2, :cond_6

    .line 50
    .line 51
    invoke-virtual {p3, p0}, LG/p;->f(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-nez p1, :cond_8

    .line 56
    .line 57
    :cond_6
    and-int/lit8 p1, p4, 0x6

    .line 58
    .line 59
    if-ne p1, v2, :cond_7

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_7
    move v0, v1

    .line 63
    :cond_8
    :goto_1
    invoke-virtual {p3, v4}, LG/p;->h(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    or-int/2addr p1, v0

    .line 68
    invoke-virtual {p3}, LG/p;->K()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    if-nez p1, :cond_9

    .line 73
    .line 74
    if-ne p2, v5, :cond_a

    .line 75
    .line 76
    :cond_9
    new-instance p2, LA/y;

    .line 77
    .line 78
    const/16 p1, 0x11

    .line 79
    .line 80
    invoke-direct {p2, p0, p1, v4}, LA/y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p3, p2}, LG/p;->e0(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_a
    check-cast p2, Lkotlin/jvm/functions/Function1;

    .line 87
    .line 88
    invoke-static {v4, p2, p3}, LG/d;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LG/p;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, Lm/h0;->g()Z

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    if-eqz p0, :cond_b

    .line 96
    .line 97
    iget-object p0, v4, Lm/a0;->b:LG/j0;

    .line 98
    .line 99
    invoke-virtual {p0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    check-cast p0, Lm/Z;

    .line 104
    .line 105
    if-eqz p0, :cond_b

    .line 106
    .line 107
    iget-object p1, p0, Lm/Z;->f:LD1/j;

    .line 108
    .line 109
    iget-object p2, v4, Lm/a0;->c:Lm/h0;

    .line 110
    .line 111
    invoke-virtual {p2}, Lm/h0;->f()Lm/b0;

    .line 112
    .line 113
    .line 114
    move-result-object p3

    .line 115
    invoke-interface {p3}, Lm/b0;->b()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p3

    .line 119
    invoke-interface {p1, p3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    iget-object p3, p0, Lm/Z;->f:LD1/j;

    .line 124
    .line 125
    invoke-virtual {p2}, Lm/h0;->f()Lm/b0;

    .line 126
    .line 127
    .line 128
    move-result-object p4

    .line 129
    invoke-interface {p4}, Lm/b0;->c()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p4

    .line 133
    invoke-interface {p3, p4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object p3

    .line 137
    iget-object p4, p0, Lm/Z;->e:LD1/j;

    .line 138
    .line 139
    invoke-virtual {p2}, Lm/h0;->f()Lm/b0;

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    invoke-interface {p4, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    check-cast p2, Lm/y;

    .line 148
    .line 149
    iget-object p0, p0, Lm/Z;->d:Lm/d0;

    .line 150
    .line 151
    invoke-virtual {p0, p1, p3, p2}, Lm/d0;->f(Ljava/lang/Object;Ljava/lang/Object;Lm/y;)V

    .line 152
    .line 153
    .line 154
    :cond_b
    return-object v4
.end method

.method public static final b(Lm/h0;Ljava/lang/Float;Ljava/lang/Float;Lm/m0;LG/p;)Lm/d0;
    .locals 4

    .line 1
    sget-object v0, Lm/n0;->a:Ly/s;

    .line 2
    .line 3
    invoke-virtual {p4, p0}, LG/p;->f(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {p4}, LG/p;->K()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    sget-object v3, LG/l;->a:LG/W;

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    if-ne v2, v3, :cond_1

    .line 16
    .line 17
    :cond_0
    new-instance v2, Lm/d0;

    .line 18
    .line 19
    sget-object v1, Lm/X;->l:Lm/X;

    .line 20
    .line 21
    invoke-virtual {v1, p2}, Lm/X;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lm/o;

    .line 26
    .line 27
    invoke-virtual {v1}, Lm/o;->d()V

    .line 28
    .line 29
    .line 30
    invoke-direct {v2, p0, p1, v1, v0}, Lm/d0;-><init>(Lm/h0;Ljava/lang/Object;Lm/o;Ly/s;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p4, v2}, LG/p;->e0(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    check-cast v2, Lm/d0;

    .line 37
    .line 38
    invoke-virtual {p0}, Lm/h0;->g()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    invoke-virtual {v2, p1, p2, p3}, Lm/d0;->f(Ljava/lang/Object;Ljava/lang/Object;Lm/y;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    invoke-virtual {v2, p2, p3}, Lm/d0;->g(Ljava/lang/Object;Lm/y;)V

    .line 49
    .line 50
    .line 51
    :goto_0
    invoke-virtual {p4, p0}, LG/p;->f(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    invoke-virtual {p4, v2}, LG/p;->f(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    or-int/2addr p1, p2

    .line 60
    invoke-virtual {p4}, LG/p;->K()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    if-nez p1, :cond_3

    .line 65
    .line 66
    if-ne p2, v3, :cond_4

    .line 67
    .line 68
    :cond_3
    new-instance p2, LA/y;

    .line 69
    .line 70
    const/16 p1, 0x12

    .line 71
    .line 72
    invoke-direct {p2, p0, p1, v2}, LA/y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p4, p2}, LG/p;->e0(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    :cond_4
    check-cast p2, Lkotlin/jvm/functions/Function1;

    .line 79
    .line 80
    invoke-static {v2, p2, p4}, LG/d;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LG/p;)V

    .line 81
    .line 82
    .line 83
    return-object v2
.end method

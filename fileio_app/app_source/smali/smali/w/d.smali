.class public abstract Lw/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F

.field public static final b:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/16 v0, 0x19

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lw/d;->a:F

    .line 5
    .line 6
    const/high16 v1, 0x40000000    # 2.0f

    .line 7
    .line 8
    mul-float/2addr v0, v1

    .line 9
    const v1, 0x401a827a

    .line 10
    .line 11
    .line 12
    div-float/2addr v0, v1

    .line 13
    sput v0, Lw/d;->b:F

    .line 14
    .line 15
    return-void
.end method

.method public static final a(LA/o;LS/q;JLG/p;I)V
    .locals 9

    .line 1
    const v0, 0x69deb1cb

    .line 2
    .line 3
    .line 4
    invoke-virtual {p4, v0}, LG/p;->W(I)LG/p;

    .line 5
    .line 6
    .line 7
    and-int/lit8 v0, p5, 0x6

    .line 8
    .line 9
    const/4 v1, 0x4

    .line 10
    if-nez v0, :cond_2

    .line 11
    .line 12
    and-int/lit8 v0, p5, 0x8

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p4, p0}, LG/p;->f(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p4, p0}, LG/p;->h(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    :goto_0
    if-eqz v0, :cond_1

    .line 26
    .line 27
    move v0, v1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    const/4 v0, 0x2

    .line 30
    :goto_1
    or-int/2addr v0, p5

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    move v0, p5

    .line 33
    :goto_2
    and-int/lit8 v2, p5, 0x30

    .line 34
    .line 35
    if-nez v2, :cond_4

    .line 36
    .line 37
    invoke-virtual {p4, p1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_3

    .line 42
    .line 43
    const/16 v2, 0x20

    .line 44
    .line 45
    goto :goto_3

    .line 46
    :cond_3
    const/16 v2, 0x10

    .line 47
    .line 48
    :goto_3
    or-int/2addr v0, v2

    .line 49
    :cond_4
    and-int/lit16 v2, p5, 0x180

    .line 50
    .line 51
    if-nez v2, :cond_5

    .line 52
    .line 53
    or-int/lit16 v0, v0, 0x80

    .line 54
    .line 55
    :cond_5
    and-int/lit16 v2, v0, 0x93

    .line 56
    .line 57
    const/16 v3, 0x92

    .line 58
    .line 59
    if-ne v2, v3, :cond_7

    .line 60
    .line 61
    invoke-virtual {p4}, LG/p;->B()Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-nez v2, :cond_6

    .line 66
    .line 67
    goto :goto_5

    .line 68
    :cond_6
    invoke-virtual {p4}, LG/p;->P()V

    .line 69
    .line 70
    .line 71
    :goto_4
    move-wide v6, p2

    .line 72
    goto :goto_a

    .line 73
    :cond_7
    :goto_5
    invoke-virtual {p4}, LG/p;->R()V

    .line 74
    .line 75
    .line 76
    and-int/lit8 v2, p5, 0x1

    .line 77
    .line 78
    if-eqz v2, :cond_9

    .line 79
    .line 80
    invoke-virtual {p4}, LG/p;->z()Z

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    if-eqz v2, :cond_8

    .line 85
    .line 86
    goto :goto_6

    .line 87
    :cond_8
    invoke-virtual {p4}, LG/p;->P()V

    .line 88
    .line 89
    .line 90
    and-int/lit16 v0, v0, -0x381

    .line 91
    .line 92
    goto :goto_7

    .line 93
    :cond_9
    :goto_6
    and-int/lit16 v0, v0, -0x381

    .line 94
    .line 95
    const-wide p2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    :goto_7
    invoke-virtual {p4}, LG/p;->q()V

    .line 101
    .line 102
    .line 103
    and-int/lit8 v2, v0, 0xe

    .line 104
    .line 105
    if-eq v2, v1, :cond_b

    .line 106
    .line 107
    and-int/lit8 v0, v0, 0x8

    .line 108
    .line 109
    if-eqz v0, :cond_a

    .line 110
    .line 111
    invoke-virtual {p4, p0}, LG/p;->h(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-eqz v0, :cond_a

    .line 116
    .line 117
    goto :goto_8

    .line 118
    :cond_a
    const/4 v0, 0x0

    .line 119
    goto :goto_9

    .line 120
    :cond_b
    :goto_8
    const/4 v0, 0x1

    .line 121
    :goto_9
    invoke-virtual {p4}, LG/p;->K()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    if-nez v0, :cond_c

    .line 126
    .line 127
    sget-object v0, LG/l;->a:LG/W;

    .line 128
    .line 129
    if-ne v1, v0, :cond_d

    .line 130
    .line 131
    :cond_c
    new-instance v1, Lr0/x0;

    .line 132
    .line 133
    const/4 v0, 0x7

    .line 134
    invoke-direct {v1, v0, p0}, Lr0/x0;-><init>(ILjava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p4, v1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    :cond_d
    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 141
    .line 142
    invoke-static {p1, v1}, Lx0/j;->a(LS/q;Lkotlin/jvm/functions/Function1;)LS/q;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    sget-object v1, LS/b;->e:LS/i;

    .line 147
    .line 148
    new-instance v3, LD/A;

    .line 149
    .line 150
    invoke-direct {v3, p2, p3, v0}, LD/A;-><init>(JLS/q;)V

    .line 151
    .line 152
    .line 153
    const v0, -0x628ed1fe

    .line 154
    .line 155
    .line 156
    invoke-static {v0, v3, p4}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    or-int/lit16 v2, v2, 0x1b0

    .line 161
    .line 162
    invoke-static {p0, v1, v0, p4, v2}, LF1/a;->c(LA/o;LS/d;LO/o;LG/p;I)V

    .line 163
    .line 164
    .line 165
    goto :goto_4

    .line 166
    :goto_a
    invoke-virtual {p4}, LG/p;->t()LG/s0;

    .line 167
    .line 168
    .line 169
    move-result-object p2

    .line 170
    if-eqz p2, :cond_e

    .line 171
    .line 172
    new-instance p3, LE/i;

    .line 173
    .line 174
    move-object v3, p3

    .line 175
    move-object v4, p0

    .line 176
    move-object v5, p1

    .line 177
    move v8, p5

    .line 178
    invoke-direct/range {v3 .. v8}, LE/i;-><init>(LA/o;LS/q;JI)V

    .line 179
    .line 180
    .line 181
    iput-object p3, p2, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 182
    .line 183
    :cond_e
    return-void
.end method

.method public static final b(LS/q;LG/p;II)V
    .locals 3

    .line 1
    const v0, 0x29616e63

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, LG/p;->W(I)LG/p;

    .line 5
    .line 6
    .line 7
    and-int/lit8 v0, p3, 0x1

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    or-int/lit8 v2, p2, 0x6

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    and-int/lit8 v2, p2, 0x6

    .line 16
    .line 17
    if-nez v2, :cond_2

    .line 18
    .line 19
    invoke-virtual {p1, p0}, LG/p;->f(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    const/4 v2, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    move v2, v1

    .line 28
    :goto_0
    or-int/2addr v2, p2

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    move v2, p2

    .line 31
    :goto_1
    and-int/lit8 v2, v2, 0x3

    .line 32
    .line 33
    if-ne v2, v1, :cond_4

    .line 34
    .line 35
    invoke-virtual {p1}, LG/p;->B()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_3

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_3
    invoke-virtual {p1}, LG/p;->P()V

    .line 43
    .line 44
    .line 45
    goto :goto_3

    .line 46
    :cond_4
    :goto_2
    if-eqz v0, :cond_5

    .line 47
    .line 48
    sget-object p0, LS/n;->a:LS/n;

    .line 49
    .line 50
    :cond_5
    sget v0, Lw/d;->b:F

    .line 51
    .line 52
    sget v1, Lw/d;->a:F

    .line 53
    .line 54
    invoke-static {p0, v0, v1}, Landroidx/compose/foundation/layout/b;->p(LS/q;FF)LS/q;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    sget-object v1, Lw/c;->e:Lw/c;

    .line 59
    .line 60
    sget-object v2, Lr0/n;->k:Lr0/n;

    .line 61
    .line 62
    invoke-static {v0, v2, v1}, LS/a;->b(LS/q;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)LS/q;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-static {p1, v0}, Lr/c;->a(LG/p;LS/q;)V

    .line 67
    .line 68
    .line 69
    :goto_3
    invoke-virtual {p1}, LG/p;->t()LG/s0;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-eqz p1, :cond_6

    .line 74
    .line 75
    new-instance v0, Lw/a;

    .line 76
    .line 77
    invoke-direct {v0, p0, p2, p3}, Lw/a;-><init>(LS/q;II)V

    .line 78
    .line 79
    .line 80
    iput-object v0, p1, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 81
    .line 82
    :cond_6
    return-void
.end method

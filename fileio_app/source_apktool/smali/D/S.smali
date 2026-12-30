.class public abstract LD/S;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, LD/D;->k:LD/D;

    .line 2
    .line 3
    new-instance v1, LG/U;

    .line 4
    .line 5
    invoke-direct {v1, v0}, LG/U;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static final a(LD/C;LD/u0;LD/D0;LG/p;I)V
    .locals 11

    .line 1
    sget-object v0, Lo1/c;->a:LO/o;

    .line 2
    .line 3
    const v1, -0x7ec9fb7e

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3, v1}, LG/p;->W(I)LG/p;

    .line 7
    .line 8
    .line 9
    and-int/lit8 v1, p4, 0x6

    .line 10
    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p3, p0}, LG/p;->f(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    const/4 v1, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v1, 0x2

    .line 22
    :goto_0
    or-int/2addr v1, p4

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v1, p4

    .line 25
    :goto_1
    and-int/lit8 v2, p4, 0x30

    .line 26
    .line 27
    if-nez v2, :cond_3

    .line 28
    .line 29
    invoke-virtual {p3, p1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    const/16 v2, 0x20

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    const/16 v2, 0x10

    .line 39
    .line 40
    :goto_2
    or-int/2addr v1, v2

    .line 41
    :cond_3
    and-int/lit16 v2, p4, 0x180

    .line 42
    .line 43
    if-nez v2, :cond_5

    .line 44
    .line 45
    invoke-virtual {p3, p2}, LG/p;->f(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_4

    .line 50
    .line 51
    const/16 v2, 0x100

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_4
    const/16 v2, 0x80

    .line 55
    .line 56
    :goto_3
    or-int/2addr v1, v2

    .line 57
    :cond_5
    and-int/lit16 v2, p4, 0xc00

    .line 58
    .line 59
    if-nez v2, :cond_7

    .line 60
    .line 61
    invoke-virtual {p3, v0}, LG/p;->h(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_6

    .line 66
    .line 67
    const/16 v0, 0x800

    .line 68
    .line 69
    goto :goto_4

    .line 70
    :cond_6
    const/16 v0, 0x400

    .line 71
    .line 72
    :goto_4
    or-int/2addr v1, v0

    .line 73
    :cond_7
    and-int/lit16 v0, v1, 0x493

    .line 74
    .line 75
    const/16 v1, 0x492

    .line 76
    .line 77
    if-ne v0, v1, :cond_9

    .line 78
    .line 79
    invoke-virtual {p3}, LG/p;->B()Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-nez v0, :cond_8

    .line 84
    .line 85
    goto :goto_5

    .line 86
    :cond_8
    invoke-virtual {p3}, LG/p;->P()V

    .line 87
    .line 88
    .line 89
    goto :goto_7

    .line 90
    :cond_9
    :goto_5
    invoke-virtual {p3}, LG/p;->R()V

    .line 91
    .line 92
    .line 93
    and-int/lit8 v0, p4, 0x1

    .line 94
    .line 95
    if-eqz v0, :cond_b

    .line 96
    .line 97
    invoke-virtual {p3}, LG/p;->z()Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_a

    .line 102
    .line 103
    goto :goto_6

    .line 104
    :cond_a
    invoke-virtual {p3}, LG/p;->P()V

    .line 105
    .line 106
    .line 107
    :cond_b
    :goto_6
    invoke-virtual {p3}, LG/p;->q()V

    .line 108
    .line 109
    .line 110
    const/4 v0, 0x7

    .line 111
    const/4 v1, 0x0

    .line 112
    invoke-static {v1, v0, p3, v1}, LD/l0;->a(IILG/p;Z)Ln/J;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    iget-wide v1, p0, LD/C;->a:J

    .line 117
    .line 118
    invoke-virtual {p3, v1, v2}, LG/p;->e(J)Z

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    invoke-virtual {p3}, LG/p;->K()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    if-nez v3, :cond_c

    .line 127
    .line 128
    sget-object v3, LG/l;->a:LG/W;

    .line 129
    .line 130
    if-ne v4, v3, :cond_d

    .line 131
    .line 132
    :cond_c
    new-instance v4, LA/l0;

    .line 133
    .line 134
    const v3, 0x3ecccccd    # 0.4f

    .line 135
    .line 136
    .line 137
    invoke-static {v3, v1, v2}, LZ/t;->b(FJ)J

    .line 138
    .line 139
    .line 140
    move-result-wide v5

    .line 141
    invoke-direct {v4, v1, v2, v5, v6}, LA/l0;-><init>(JJ)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p3, v4}, LG/p;->e0(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    :cond_d
    check-cast v4, LA/l0;

    .line 148
    .line 149
    sget-object v1, LD/E;->a:LG/T0;

    .line 150
    .line 151
    invoke-virtual {v1, p0}, LG/T0;->a(Ljava/lang/Object;)LG/q0;

    .line 152
    .line 153
    .line 154
    move-result-object v5

    .line 155
    sget-object v1, Landroidx/compose/foundation/d;->a:LG/T0;

    .line 156
    .line 157
    invoke-virtual {v1, v0}, LG/T0;->a(Ljava/lang/Object;)LG/q0;

    .line 158
    .line 159
    .line 160
    move-result-object v6

    .line 161
    sget-object v0, LC/B;->a:LG/T0;

    .line 162
    .line 163
    sget-object v1, LD/F;->a:LD/F;

    .line 164
    .line 165
    invoke-virtual {v0, v1}, LG/T0;->a(Ljava/lang/Object;)LG/q0;

    .line 166
    .line 167
    .line 168
    move-result-object v7

    .line 169
    sget-object v0, LD/v0;->a:LG/T0;

    .line 170
    .line 171
    invoke-virtual {v0, p1}, LG/T0;->a(Ljava/lang/Object;)LG/q0;

    .line 172
    .line 173
    .line 174
    move-result-object v8

    .line 175
    sget-object v0, LA/m0;->a:LG/z;

    .line 176
    .line 177
    invoke-virtual {v0, v4}, LG/z;->a(Ljava/lang/Object;)LG/q0;

    .line 178
    .line 179
    .line 180
    move-result-object v9

    .line 181
    sget-object v0, LD/E0;->a:LG/T0;

    .line 182
    .line 183
    invoke-virtual {v0, p2}, LG/T0;->a(Ljava/lang/Object;)LG/q0;

    .line 184
    .line 185
    .line 186
    move-result-object v10

    .line 187
    filled-new-array/range {v5 .. v10}, [LG/q0;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    new-instance v1, LD/z;

    .line 192
    .line 193
    invoke-direct {v1, p2}, LD/z;-><init>(LD/D0;)V

    .line 194
    .line 195
    .line 196
    const v2, -0x3f9276be

    .line 197
    .line 198
    .line 199
    invoke-static {v2, v1, p3}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    const/16 v2, 0x38

    .line 204
    .line 205
    invoke-static {v0, v1, p3, v2}, LG/d;->b([LG/q0;LO/o;LG/p;I)V

    .line 206
    .line 207
    .line 208
    :goto_7
    invoke-virtual {p3}, LG/p;->t()LG/s0;

    .line 209
    .line 210
    .line 211
    move-result-object p3

    .line 212
    if-eqz p3, :cond_e

    .line 213
    .line 214
    new-instance v0, LA/a;

    .line 215
    .line 216
    invoke-direct {v0, p0, p1, p2, p4}, LA/a;-><init>(LD/C;LD/u0;LD/D0;I)V

    .line 217
    .line 218
    .line 219
    iput-object v0, p3, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 220
    .line 221
    :cond_e
    return-void
.end method

.class public final Lm/K;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm/v;


# instance fields
.field public final a:Lm/J;


# direct methods
.method public constructor <init>(Lm/J;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm/K;->a:Lm/J;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ly/s;)Lm/o0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lm/K;->f(Ly/s;)Lm/t0;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic a(Ly/s;)Lm/p0;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lm/K;->f(Ly/s;)Lm/t0;

    move-result-object p1

    return-object p1
.end method

.method public final f(Ly/s;)Lm/t0;
    .locals 20

    .line 1
    new-instance v0, Lj/q;

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    iget-object v2, v1, Lm/K;->a:Lm/J;

    .line 6
    .line 7
    iget-object v3, v2, Lm/J;->b:Lj/r;

    .line 8
    .line 9
    iget v4, v3, Lj/r;->e:I

    .line 10
    .line 11
    add-int/lit8 v4, v4, 0x2

    .line 12
    .line 13
    invoke-direct {v0, v4}, Lj/q;-><init>(I)V

    .line 14
    .line 15
    .line 16
    new-instance v4, Lj/r;

    .line 17
    .line 18
    iget v5, v3, Lj/r;->e:I

    .line 19
    .line 20
    invoke-direct {v4, v5}, Lj/r;-><init>(I)V

    .line 21
    .line 22
    .line 23
    iget-object v5, v3, Lj/r;->b:[I

    .line 24
    .line 25
    iget-object v6, v3, Lj/r;->c:[Ljava/lang/Object;

    .line 26
    .line 27
    iget-object v7, v3, Lj/r;->a:[J

    .line 28
    .line 29
    array-length v8, v7

    .line 30
    add-int/lit8 v8, v8, -0x2

    .line 31
    .line 32
    if-ltz v8, :cond_2

    .line 33
    .line 34
    const/4 v10, 0x0

    .line 35
    :goto_0
    aget-wide v11, v7, v10

    .line 36
    .line 37
    not-long v13, v11

    .line 38
    const/4 v15, 0x7

    .line 39
    shl-long/2addr v13, v15

    .line 40
    and-long/2addr v13, v11

    .line 41
    const-wide v15, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    and-long/2addr v13, v15

    .line 47
    cmp-long v13, v13, v15

    .line 48
    .line 49
    if-eqz v13, :cond_3

    .line 50
    .line 51
    sub-int v13, v10, v8

    .line 52
    .line 53
    not-int v13, v13

    .line 54
    ushr-int/lit8 v13, v13, 0x1f

    .line 55
    .line 56
    const/16 v14, 0x8

    .line 57
    .line 58
    rsub-int/lit8 v13, v13, 0x8

    .line 59
    .line 60
    const/4 v15, 0x0

    .line 61
    :goto_1
    if-ge v15, v13, :cond_1

    .line 62
    .line 63
    const-wide/16 v16, 0xff

    .line 64
    .line 65
    and-long v16, v11, v16

    .line 66
    .line 67
    const-wide/16 v18, 0x80

    .line 68
    .line 69
    cmp-long v16, v16, v18

    .line 70
    .line 71
    if-gez v16, :cond_0

    .line 72
    .line 73
    shl-int/lit8 v16, v10, 0x3

    .line 74
    .line 75
    add-int v16, v16, v15

    .line 76
    .line 77
    aget v9, v5, v16

    .line 78
    .line 79
    aget-object v16, v6, v16

    .line 80
    .line 81
    move-object/from16 v14, v16

    .line 82
    .line 83
    check-cast v14, Lm/I;

    .line 84
    .line 85
    invoke-virtual {v0, v9}, Lj/q;->a(I)V

    .line 86
    .line 87
    .line 88
    new-instance v1, Lm/s0;

    .line 89
    .line 90
    move-object/from16 v16, v5

    .line 91
    .line 92
    move-object/from16 v19, v6

    .line 93
    .line 94
    move-object/from16 v5, p1

    .line 95
    .line 96
    iget-object v6, v5, Ly/s;->e:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v6, Lkotlin/jvm/functions/Function1;

    .line 99
    .line 100
    iget-object v5, v14, Lm/I;->a:Ljava/lang/Float;

    .line 101
    .line 102
    invoke-interface {v6, v5}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    check-cast v5, Lm/o;

    .line 107
    .line 108
    iget-object v6, v14, Lm/I;->b:Lm/w;

    .line 109
    .line 110
    iget v14, v14, Lm/I;->c:I

    .line 111
    .line 112
    invoke-direct {v1, v5, v6, v14}, Lm/s0;-><init>(Lm/o;Lm/w;I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v4, v9, v1}, Lj/r;->h(ILjava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    const/16 v1, 0x8

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_0
    move-object/from16 v16, v5

    .line 122
    .line 123
    move-object/from16 v19, v6

    .line 124
    .line 125
    move v1, v14

    .line 126
    :goto_2
    shr-long/2addr v11, v1

    .line 127
    add-int/lit8 v15, v15, 0x1

    .line 128
    .line 129
    move v14, v1

    .line 130
    move-object/from16 v5, v16

    .line 131
    .line 132
    move-object/from16 v6, v19

    .line 133
    .line 134
    move-object/from16 v1, p0

    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_1
    move-object/from16 v16, v5

    .line 138
    .line 139
    move-object/from16 v19, v6

    .line 140
    .line 141
    move v1, v14

    .line 142
    if-ne v13, v1, :cond_2

    .line 143
    .line 144
    goto :goto_3

    .line 145
    :cond_2
    const/4 v1, 0x0

    .line 146
    goto :goto_4

    .line 147
    :cond_3
    move-object/from16 v16, v5

    .line 148
    .line 149
    move-object/from16 v19, v6

    .line 150
    .line 151
    :goto_3
    if-eq v10, v8, :cond_2

    .line 152
    .line 153
    add-int/lit8 v10, v10, 0x1

    .line 154
    .line 155
    move-object/from16 v1, p0

    .line 156
    .line 157
    move-object/from16 v5, v16

    .line 158
    .line 159
    move-object/from16 v6, v19

    .line 160
    .line 161
    goto :goto_0

    .line 162
    :goto_4
    invoke-virtual {v3, v1}, Lj/r;->b(I)Z

    .line 163
    .line 164
    .line 165
    move-result v5

    .line 166
    if-nez v5, :cond_6

    .line 167
    .line 168
    iget v5, v0, Lj/q;->b:I

    .line 169
    .line 170
    if-ltz v5, :cond_5

    .line 171
    .line 172
    const/4 v6, 0x1

    .line 173
    add-int/2addr v5, v6

    .line 174
    invoke-virtual {v0, v5}, Lj/q;->b(I)V

    .line 175
    .line 176
    .line 177
    iget-object v5, v0, Lj/q;->a:[I

    .line 178
    .line 179
    iget v7, v0, Lj/q;->b:I

    .line 180
    .line 181
    if-eqz v7, :cond_4

    .line 182
    .line 183
    invoke-static {v5, v5, v6, v1, v7}, Ls1/k;->s0([I[IIII)V

    .line 184
    .line 185
    .line 186
    :cond_4
    aput v1, v5, v1

    .line 187
    .line 188
    iget v1, v0, Lj/q;->b:I

    .line 189
    .line 190
    add-int/2addr v1, v6

    .line 191
    iput v1, v0, Lj/q;->b:I

    .line 192
    .line 193
    goto :goto_5

    .line 194
    :cond_5
    new-instance v1, Ljava/lang/IndexOutOfBoundsException;

    .line 195
    .line 196
    new-instance v2, Ljava/lang/StringBuilder;

    .line 197
    .line 198
    const-string v3, "Index 0 must be in 0.."

    .line 199
    .line 200
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    iget v0, v0, Lj/q;->b:I

    .line 204
    .line 205
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    invoke-direct {v1, v0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    throw v1

    .line 216
    :cond_6
    :goto_5
    iget v1, v2, Lm/J;->a:I

    .line 217
    .line 218
    invoke-virtual {v3, v1}, Lj/r;->b(I)Z

    .line 219
    .line 220
    .line 221
    move-result v1

    .line 222
    if-nez v1, :cond_7

    .line 223
    .line 224
    iget v1, v2, Lm/J;->a:I

    .line 225
    .line 226
    invoke-virtual {v0, v1}, Lj/q;->a(I)V

    .line 227
    .line 228
    .line 229
    :cond_7
    iget v1, v0, Lj/q;->b:I

    .line 230
    .line 231
    if-nez v1, :cond_8

    .line 232
    .line 233
    goto :goto_6

    .line 234
    :cond_8
    iget-object v3, v0, Lj/q;->a:[I

    .line 235
    .line 236
    const-string v5, "<this>"

    .line 237
    .line 238
    invoke-static {v3, v5}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    const/4 v5, 0x0

    .line 242
    invoke-static {v3, v5, v1}, Ljava/util/Arrays;->sort([III)V

    .line 243
    .line 244
    .line 245
    :goto_6
    new-instance v1, Lm/t0;

    .line 246
    .line 247
    iget v2, v2, Lm/J;->a:I

    .line 248
    .line 249
    sget-object v3, Lm/x;->c:LA/s;

    .line 250
    .line 251
    invoke-direct {v1, v0, v4, v2, v3}, Lm/t0;-><init>(Lj/q;Lj/r;ILA/s;)V

    .line 252
    .line 253
    .line 254
    return-object v1
.end method

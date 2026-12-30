.class public final LE/i;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:J

.field public final synthetic g:I

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public constructor <init>(JLz0/G;LO/o;I)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LE/i;->e:I

    .line 1
    iput-wide p1, p0, LE/i;->f:J

    iput-object p3, p0, LE/i;->h:Ljava/lang/Object;

    iput-object p4, p0, LE/i;->i:Ljava/lang/Object;

    iput p5, p0, LE/i;->g:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(LA/o;LS/q;JI)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LE/i;->e:I

    .line 2
    iput-object p1, p0, LE/i;->h:Ljava/lang/Object;

    iput-object p2, p0, LE/i;->i:Ljava/lang/Object;

    iput-wide p3, p0, LE/i;->f:J

    iput p5, p0, LE/i;->g:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, LE/i;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v5, p1

    .line 7
    check-cast v5, LG/p;

    .line 8
    .line 9
    check-cast p2, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    iget p1, p0, LE/i;->g:I

    .line 15
    .line 16
    or-int/lit8 p1, p1, 0x1

    .line 17
    .line 18
    invoke-static {p1}, LG/d;->T(I)I

    .line 19
    .line 20
    .line 21
    move-result v6

    .line 22
    iget-wide v3, p0, LE/i;->f:J

    .line 23
    .line 24
    iget-object p1, p0, LE/i;->h:Ljava/lang/Object;

    .line 25
    .line 26
    move-object v1, p1

    .line 27
    check-cast v1, LA/o;

    .line 28
    .line 29
    iget-object p1, p0, LE/i;->i:Ljava/lang/Object;

    .line 30
    .line 31
    move-object v2, p1

    .line 32
    check-cast v2, LS/q;

    .line 33
    .line 34
    invoke-static/range {v1 .. v6}, Lw/d;->a(LA/o;LS/q;JLG/p;I)V

    .line 35
    .line 36
    .line 37
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 38
    .line 39
    return-object p1

    .line 40
    :pswitch_0
    move-object v4, p1

    .line 41
    check-cast v4, LG/p;

    .line 42
    .line 43
    check-cast p2, Ljava/lang/Number;

    .line 44
    .line 45
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 46
    .line 47
    .line 48
    iget p1, p0, LE/i;->g:I

    .line 49
    .line 50
    or-int/lit8 p1, p1, 0x1

    .line 51
    .line 52
    invoke-static {p1}, LG/d;->T(I)I

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    iget-object p1, p0, LE/i;->i:Ljava/lang/Object;

    .line 57
    .line 58
    move-object v3, p1

    .line 59
    check-cast v3, LO/o;

    .line 60
    .line 61
    iget-wide v0, p0, LE/i;->f:J

    .line 62
    .line 63
    iget-object p1, p0, LE/i;->h:Ljava/lang/Object;

    .line 64
    .line 65
    move-object v2, p1

    .line 66
    check-cast v2, Lz0/G;

    .line 67
    .line 68
    invoke-static/range {v0 .. v5}, LE/c;->a(JLz0/G;LO/o;LG/p;I)V

    .line 69
    .line 70
    .line 71
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 72
    .line 73
    return-object p1

    .line 74
    nop

    .line 75
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

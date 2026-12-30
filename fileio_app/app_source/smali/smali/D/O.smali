.class public final LD/O;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:LS/q;

.field public final synthetic h:J

.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/String;LS/q;JII)V
    .locals 0

    .line 1
    iput p7, p0, LD/O;->e:I

    iput-object p1, p0, LD/O;->j:Ljava/lang/Object;

    iput-object p2, p0, LD/O;->f:Ljava/lang/String;

    iput-object p3, p0, LD/O;->g:LS/q;

    iput-wide p4, p0, LD/O;->h:J

    iput p6, p0, LD/O;->i:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget v0, p0, LD/O;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v6, p1

    .line 7
    check-cast v6, LG/p;

    .line 8
    .line 9
    check-cast p2, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    iget p1, p0, LD/O;->i:I

    .line 15
    .line 16
    or-int/lit8 p1, p1, 0x1

    .line 17
    .line 18
    invoke-static {p1}, LG/d;->T(I)I

    .line 19
    .line 20
    .line 21
    move-result v7

    .line 22
    iget-object p1, p0, LD/O;->j:Ljava/lang/Object;

    .line 23
    .line 24
    move-object v1, p1

    .line 25
    check-cast v1, Lf0/A;

    .line 26
    .line 27
    iget-object v2, p0, LD/O;->f:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v3, p0, LD/O;->g:LS/q;

    .line 30
    .line 31
    iget-wide v4, p0, LD/O;->h:J

    .line 32
    .line 33
    invoke-static/range {v1 .. v7}, LD/P;->b(Lf0/A;Ljava/lang/String;LS/q;JLG/p;I)V

    .line 34
    .line 35
    .line 36
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 37
    .line 38
    return-object p1

    .line 39
    :pswitch_0
    move-object v5, p1

    .line 40
    check-cast v5, LG/p;

    .line 41
    .line 42
    check-cast p2, Ljava/lang/Number;

    .line 43
    .line 44
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 45
    .line 46
    .line 47
    iget p1, p0, LD/O;->i:I

    .line 48
    .line 49
    or-int/lit8 p1, p1, 0x1

    .line 50
    .line 51
    invoke-static {p1}, LG/d;->T(I)I

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    iget-object p1, p0, LD/O;->j:Ljava/lang/Object;

    .line 56
    .line 57
    move-object v0, p1

    .line 58
    check-cast v0, Lf0/e;

    .line 59
    .line 60
    iget-object v1, p0, LD/O;->f:Ljava/lang/String;

    .line 61
    .line 62
    iget-object v2, p0, LD/O;->g:LS/q;

    .line 63
    .line 64
    iget-wide v3, p0, LD/O;->h:J

    .line 65
    .line 66
    invoke-static/range {v0 .. v6}, LD/P;->a(Lf0/e;Ljava/lang/String;LS/q;JLG/p;I)V

    .line 67
    .line 68
    .line 69
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 70
    .line 71
    return-object p1

    .line 72
    nop

    .line 73
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

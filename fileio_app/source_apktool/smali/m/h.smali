.class public final Lm/h;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ly/s;

.field public final b:Ljava/lang/Object;

.field public final c:J

.field public final d:LD1/j;

.field public final e:LG/j0;

.field public f:Lm/o;

.field public g:J

.field public h:J

.field public final i:LG/j0;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Ly/s;Lm/o;JLjava/lang/Object;JLkotlin/jvm/functions/Function0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lm/h;->a:Ly/s;

    .line 5
    .line 6
    iput-object p6, p0, Lm/h;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iput-wide p7, p0, Lm/h;->c:J

    .line 9
    .line 10
    check-cast p9, LD1/j;

    .line 11
    .line 12
    iput-object p9, p0, Lm/h;->d:LD1/j;

    .line 13
    .line 14
    sget-object p2, LG/W;->i:LG/W;

    .line 15
    .line 16
    invoke-static {p1, p2}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lm/h;->e:LG/j0;

    .line 21
    .line 22
    invoke-static {p3}, Lm/e;->f(Lm/o;)Lm/o;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Lm/h;->f:Lm/o;

    .line 27
    .line 28
    iput-wide p4, p0, Lm/h;->g:J

    .line 29
    .line 30
    const-wide/high16 p3, -0x8000000000000000L

    .line 31
    .line 32
    iput-wide p3, p0, Lm/h;->h:J

    .line 33
    .line 34
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 35
    .line 36
    invoke-static {p1, p2}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, Lm/h;->i:LG/j0;

    .line 41
    .line 42
    return-void
.end method

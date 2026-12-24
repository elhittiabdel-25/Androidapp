package app.usulcards.ui

// Written by tools/map/gen.py (coastline: Natural Earth, public domain): do not edit by hand.

internal const val MAP_W = 1063f
internal const val MAP_H = 491f

/** Where each section's city stands: "id x y". */
internal const val SPOTS =
    "jinayat 74 96;muamalat 80 165;usra 187 142;quran 380 220;tahara 467 200;adhkar 523 151;manhaj 682 165;sira 5" +
    "72 289;hajj 575 372;tawhid 680 437;shirk 758 317;siyam 676 265;tajwid 811 226;iman 876 126;atima 927 217;had" +
    "ith 946 85;akhlaq 1006 134"

/** Land and inland seas: each outline its first point, then two characters a step, in half units. */
internal const val COAST =
    "378,108 O>NOOWHRLVQZTUORVU~382,147 MCJKEYJNPVTXOYSQM`TVUORJXRR7~278,164 KNPKCYRSTNVU~617,187 CGHTWRVXWQSVUSQ" +
    "MKN~469,216 X;3WHLISMMKXTUi]WWYRSI~618,260 KRNMMSPX`SUViMRHGVOI?NIRML~887,278 JIQNmF#X2ONV7SVZiUSM`N^I~1569," +
    "1049 h&R<XOMLMRT1GMCZ7VAO3TDO.Y/N(Y6Q8H=CCK3QxCQNNLCFCOCHKPHH5G:B!GOPHIHMLWIIJNGGI>E@@A?LCI;IF<M@RCLCPLURPNA" +
    "AMB3<ALFIH@OERK[P5>3'41K>CCOFAF88NCEFUFTOW`ccU^hbfYXHREXCV?ZGHsH_UNfS}{VV]aWRTYXTZ[V[LUabcTj`mvQVKbX]MVY[fca" +
    "Tq`acU[jdjZTW`YVaJYTXLONRYRTUWeXWNZ]^iRmKdPmD}NoKgHgOdC}BRO[HPEVIjDbOW>cLY>jIM>T@XERPOUXQ]:_C]9QGEK<4KKIQ2FI" +
    "IE3N<R9KTL_;qJcLSJS<NGVLNKFKPRIMNSNSCO4KHLVKbQg@#SPQILDSP>?KHQNDIPJ:!NLDOYIVQKBaR[MSMOGVLSSKS^Z]JRZZaPYTSXoU" +
    "YXQWWTZbdYQYW]GTI^IZSTWXu]UmSWT]NmVTLTUhVSM[RYMTSZKjRRK`OcWTL}LVOFOSMVPX]P]_STdXZRNQTUMXUQLRYaHFY[bgY]JTPSLI" +
    "b:YJKNUt}RR[ScCTDLGTGNJ[RLROVSPNYYNHZRONSTgMkR^SRMOPVPSSKN^W}QWUbSQR_W^Y|YcP!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P" +
    "!P!P!P!P!P!P!PE!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P!P%P>VOUV" +
    "QFT@NLHHQT[QYSSGOOSHNLSGI8WPSXRJPTSKSVUjTPSVPNTYPTRJOPYUX[TQ^NQVUT[HDMdQNRRMSLgHUAMMRGMAR:K=REKGUPSAVOTUTNUT" +
    "OPXRPMTPWRRQfM_HcN]VQSJROLWMRPUWNRRMPQhMYVN^SaIX[QNQPNWU[WTXFXNUKkPUMURYAULZNNMUD]FJKMFTF[?TNNMUKcKdANISPKCT" +
    "H^G[UUOVT]TWM]E]L]DhZVg[ZOSXShg]QUZWQNSWOSY]VXiPTKSL^WRXFQGYKOHFGWATOUTVQTWTSRGHF.=UG?OFJGFI<=AMEUKKIQL`IWPR" +
    "SLSV_WETQUUR[XWJPQR_``S^]HLMPk^Y[VTMjRVMPYXWaXWVPPSJPV[SPPNST`M^WJT?GNTKOLWY]NWSURSTIV_THWXI6WUVMKMMIXMXXQNO" +
    "E9BXLMJTQPTSND=QFTNPTWTQUUQLIXWMGZUNKJNNIUQWKURUM^STU]PFWPUYGYKTJ]NaQRK?ILEGGWIQFSLWPRMR?UIPITNOU]NTENHaL^GU" +
    "JgNVMOS^PRJIIXUPUTShQFS0NcSFRRQlUqMbRTT!ZHR}WSPRTIXfTjHnNcJ{PYI!QDP@HHHPMbKSSCTwD}NQPsH}NrNTT(VST.PWUlWAPKTM" +
    "MLQBZRROR<S@LIQ[RASlT^WbP`VjS}`YS}ZmVacPS@Y!XGR(M!TKP!L?NCL?REMJJ-OHLRMIPDR!O>P!VMP.YHU!N>OPWbT7UUS;QOLMTHNG" +
    "QFYO[^OMVRWSRLTSUTQHRLIMYaVPVMRX[LQPTcNKUFS]ONSVK^SVY[U`LWQVAjRkV`YcTyL}AROqVoHVSQS>YWXKTLWVTRVNXT]AYNW9o<xG" +
    "ZBY9V;QMN9SAIQSHSMLFNUIZUFIAS@KMUAR]K?SKWHQ;^!;AKESKACOKKGNMMPFAGIO>]G[M^SmJaFWIKB@?FEOIJG1ELKIAJHSHN>DLDLSP" +
    "KINLA[BW?NEIJNH[?OKEXMEJOPSPLMOBXASHLMOPSKQIL<ZGJ@PCSJU:RAXJYIOHU>bCNNIIUKNETLNEEPHESC}MZ6hDgNaIfNhTYP[Bt?i9" +
    "^FxBaI}OV@nNVSLE}PRP}PZU_LgROMUUXSmHsP}PhRQTN[P?TPhTPOTVSPS_LITRTSNRRJSQVSTSNPWRMTVQNS]VRTVROPYTRSZSRNQPVUOM" +
    "TMPYaTPPS~1573,9 kEbVVLWQTVP[J_WU1PIZYX;NMU[UYaPWVPUW]RMeW`ODSK^LV_ZZPTIQQSHQLLHPLLM_QXTVOKXRRXJOOWSOVSSUR}P" +
    "UKOTOMP.WAK@B7JKFO@TITSUHOKVBYNYQOM?I=;!2NOQEVHIWID8G]HTQZGWINMVRoHWQOK[NWKPN~1656,938 ?LMTVU"

/** Rivers: the width in tenths, then the course written like the coast. */
internal const val STREAMS =
    "F818,1018 G&M?O@R/W2TEVIWN`NWNdBXGQLFDPEOLMNIN4QFOHM6DINKQKQB^G]NQONQ=I@PLSKa;U9WA[>^>XIm>VJQJNKIENKS8NKKL:E" +
    "JL@>HDNKM;D=OLQLZ>S8~<766,438 ?6F9~<766,438 [2]:~:818,870 aW]Vfhl_WUUVX_UVWTYPtF[OjRpW~>1144,164 ?SCT?YGXK]L" +
    "cK_OTQSSSYUZSdPVRogXTYSuXo`XSXRkPWRVSbcm[dZXVY^UTWRiRXRWTe^VSVQdL[QZSXU^bg^~>1172,200 aY_VWQfQWQqcXRhRVRTSWb" +
    "b``igaRUT_STYVaWnS`TYTXU[ZX`][~B2152,216 9N?GLOLQDZGT+X>Q8K5D2N?K@G>@3BGG1-8C@<:D~<2152,134 9W9N:Z@SGNMMKCKH" +
    "AD>=FH7E4>7LIN/;GL;K5L~@2152,271 C]HZ;}K[L_N}P[NaJa:}ORHZ?^MUOVUiMcIaCdL^Ma~8174,202 7W=WITIZ~7162,90 fZjkVV" +
    "fY~<467,-22 nX_XupTWU[Y[XVXUdWhT]O]N[LSNYAWK[IVNZObS~:1070,-36 xNbP`QrXm[WUOSJS3V?P;O~>1394,-36 mUhWd[of^[hX" +
    "~841,897 IAIECCGJEN@Q6Z~<107,995 Z%TEUF^=_@k8TJY;SMSO_^`STSYYX[V]T]S_TrRWXb]d"

/** The caravan roads, written like the coast. */
internal const val ROADS =
    "147,192 EsMbPYQZWgb}QS~159,331 V?VFUKVLdJkK}JaN|K^P[SdZ~373,284 t}TUm{_axwc]YUZRYPZMy;]L_NaQyU}X}YQP~760,441" +
    " }CuF}G}HUO~933,400 }:m=WJ]?g-~1046,301 }KeN}IfMtNbQcSx]}cu_~933,400 sX_VUTSVQVQpQXSXZb^c`bYWYWh]lY|^~1144,5" +
    "77 ?}LZJjO]RZXhj}~1151,745 }bq]}eZTxeYV__X`Yg~1151,745 }9q@|>gIkI}FcL}H}H}HTO~1516,635 !4!4!4/;~1351,530 !Z!" +
    "Z!Z!Z1W~1364,330 NtKlGc9uMYNYQYWdhw~1364,330 }d}e}dYT}a]T_Vg_jd~1364,330 }=oCwEfL}MTP}JeLqDaMvN}O^P~1622,451" +
    " l>`IWO`Rr_fT}N}KkM~1751,252 pl`cW[d}RTa}^t~1751,252 }AVNrAk=p1~1891,170 }SRPfVXUXW_he}TZ"

/** Names of seas, deserts and rivers: the text, x, y, its turn, its kind. */
internal const val PLACES =
    "البحر المتوسط,263,145,0,s;البحر الأسود,449,41,0,s;بحر الخزر,798,65,72,s;البحر الأحمر,497,324,57,s;بحر العرب,901,417,0,s;الصحراء الكبرى,176,352,0,d;الربع الخالد,800,361,0,d;النيل,364,291,78,r;الفرات,581,149,24,r;دجلة,648,108,48,r;جيحون,919,57,44,r"

/** Soft patches of colour: x, y, radius (two characters each), the colour, its strength. */
internal const val GROUNDS =
    "&i%E!s!y'H%:!k#p(1%E!u!y)*%4!u!t+:%.#&)y/+%.#))y0[%:#9)y21%P!u)t&.&!!c%y%p%j!L!t&G&:!F%p%|&K!B!t'Y%a!P!y'v&!" +
    "!F%y'r&E!<%t'@&!!<%t'@&5!8%t(A%c!X#t(c%s!T!y(R&<!L%y(k&i!6%t)z&l!2%t)5&/!N!v*+&%!P#c*7&>!V)p+R&'!T!p)Q&O!B%t" +
    "*f&L!H%k-&&?!L)g-&%c!T#p.)%n!X!t.c&-!L!k%u&r!F!y%c'>!<%t&7&r!>%t&O&d!>%t&q&X!B!v'=&V!@!t'K&i!6%k(P';!5%p'g'8" +
    "!0%Y*a&}!@!r*R'B!8%t*x&a!B%p-U&S!F%p.1&d!@%c-r'.!8.T.8'@!8.c.Z'R!8.k/#&O!8#y/D&U!6#y/U&R!2#p._&r!L)g/2'H!F+Y" +
    "/D'j!8%c/U&u!J-p0#'U!H(Y0U'O!4.T0z'`!F'Y/t&L!H)t0U&a!J)p0=&3!N'T1(&0!>.^1R&A!L)k1r&)!J!r2-&C!P+Y0t%l!L(L1U&r" +
    "!T+c24'1!L!t2/(.!J'Y29(s!L!p1h(1!:.c1>(E!F+G-d(f!g'L/2)M!s(k.N):!L(G-&'z!H(^.R(A!8(L/((U!4.Y-p*=!>!k-X)w!6%g" +
    "-5)Y!1%T/#**!8%L/R)w!1.k/r(z!8+T/i(f!-.Y&.(;!s'Y'8(4!w&k&W)4!u(L'b))!u'P(R(A!o&k(A)S!k(L)/(s!T'L%Y(}!Z&c%N*H" +
    "!_*y&7*L!c*y'&*L!e*y'r*O!e*y(c*Q!e*y)z*L!X*t%x*k!a!k'8*k!a!k(R*k!a!g+D*X!N!y*f*4!>*g->*h!>*k.V*k!>*Y*0)k!-.p" +
    "*))f!-.p){)f!-.p)r)f!-.p)i)c!-.p)a)_!-.p)X)_!-.p)Q)d!-.p)K)k!-.p)J)c!-.p)H)Z!-.p)I)R!-.p)O)K!-.p)R)B!-.p)U):" +
    "!-.p)Y)2!-.p)_))!-.p)d(}!-.p)l(x!-.p)s(s!-.p)y(l!-.p)u(d!-.p)t([!-.p)t(R!-.p)m(M!-.p)e(I!-.p)^(B!-.p)X(;!-.p" +
    ")U(3!-.p)S()!-.p)N'}!-.p)P'u!-.p)T'l!-.p)U'd!-.p+a(K!?.[-o(4!?.[.h(i!?.[+/&t!?.[-v''!?.[/C'f!?.[0r&1!?.[&0'(" +
    "!?.[&)&=!?.[)R'S!5.}"

/** What stands on it, from the far edge to the near one: the kind, x and y (two characters each, half units), the size. */
internal const val SIGHTS =
    "g:7!85f'P!88f&'!8<g7Y!95f(7!9Bf(O!9>g6N!94g4:!::f'?!;:g0D!;8f(a!;Dg4M!;4f&i!<<f)U!<=f*'!=<g9|!=<f%V!=@g1+!=5" +
    "g:K!==f*;!=Gf'a!>;g6r!>6f)E!>=f&5!?;g:_!?;f&E!@Ag;A!@9f*V!AFf)j!AAg:r!B=g0d!B6g9N!B8g6`!B=g9c!B:f&{!C8f%c!G?" +
    "g7:!H:g7(!H8f%q!I9f(E!I<g9&!I6g41!J9f))!J;g4P!K9g6v!K4g6P!L5f)O!MEf)x!MEf'8!N=f*2!OAM&e!P_g:Q!Q7g:s!S4f(v!T:" +
    "g;(!T<f'[!TDf)b!VDv(Q!YXf%j!Y:f*&![=w-R!]7w.l!_9g:0!_3f&J!a?v'P!aAf)-!b:f&5!dFM12!f]M1Q!lrf)C!p@M1o!qow-p!r:" +
    "v'T!s=f).!sAc'c!tAM2E!utv(q!yYf)j!z>w.@!z8w--!z8r9Y!zWw-P!{;f#=!|<M2Y!}Tw!;#!7f)Q##@c'u##7M%g#&SM%S#'`r8t#(G" +
    "f#]#)?w.a#)7v)|#*Bv'b#*Lf###*=f%7#+;M3e#+rf#5#.;M3!#/oM3;#0XM3}#2kv'l#3Ic'}#38e7{#5Ed6h#6If%H#79v)c#7Jf#G#8:" +
    "v)8#;Vf#%#;?f#}#><M4@#?dw5q#?<t*3#A?f#e#B>d71#CHf#9#C:t)r#E?t3W#F?v-c#INv.0#IPt*J#K;w!E#L7f-B#N@t43#N:t)g#N7" +
    "t)X#N8v(E#OMt3n#P;v.O#PQv/>#QCt3|#QAf+|#Q@v.r#RMt3^#S9v._#SDf-2#S<t;;#U;f+i#VFw!+#V7v-y#VMv/J#XHv)=#[[t:s#]>" +
    "w%r#^8v1E#^Fd8B#_Fv.}#aNv/y#aJt;_#c<g-T#e8M3)#fZg-l#g8w&@#g6w6*#h8t:f#i7t*W#i8t'3#j5g.*#l3w&a#l=d7q#nJg.9#n8" +
    "t;%#n?t;R#q:t:4#q5t:!#r7t*c#r<v)H#rFg.F#s3g03#u;M3=#x]t*s#{;g7R#|<g/S#}8g7;%!7t:8%!?t*[%#6w%b%%6g7&%%:g8)%%4" +
    "M;c%&]w!5%';w5g%(=g/u%*9M;G%*Yc)V%*6w&C%->w(}%-<g/e%-6t+#%-;g:r%05g-e%1<w![%19g.6%2=g6X%3<g6n%4;g;1%47g:X%53" +
    "t*s%9:m/>%:Om.a%:Ym/)%=Zm.L%?Fm.q%AUg;H%B4t*i%E:t(+%I7m+6%IRm-h%JWm+h%KRm.+%LNg2H%M5f5A%P:w*=%Q6g2b%R4f5V%T?" +
    "m-@%VQf5j%Z=g1|%_3g2p%_=f&<%d;g9.%d4f%q%e7w(C%h=g8u%h<M3c%iOf&+%i@M5u%lOg5*%l3M;g%l}M4(%lbg8Q%m5M69%nWw(|%o;" +
    "w(#%x8w)b%z7g8|%z5g8e%{5w)>%{9g4b%|<w!?&!<m&'&%Aw(c&&6m%s&&Ig5:&&5m&7&'Fg5/&.4M4B&.Nt-X&.3t-N&06w(J&37w)f&:6" +
    "M4L&;Tm%d&<?w(+&<6w(w&?<v.x&C<w)D&D7M4f&K`M54&Oed6+&RPw+A&R>w*3&S>w*Y&W=w+b&Z6d6b&[Bb8l&[4b8M&`4b8`&b4d7.&eF" +
    "b5o&f6m83&nLw*w&o9b63&x7b6H&{6m82&{At)['!9t)J'%5t!r')5b11'/9t;h'1:r7V'4Fb%g'5:m5i'6Yb&#'62e7+'7Hb0`';6p4A'=<" +
    "t!n'>9d&f'BOb17'C4d'1'IKe9r'LJm;8'MPt!o'N=d%t'UWd%A'VGb0r'X:o#U'YGe1m'[Jp5-'`>p4h'b>m:w'cId#z'gPb(c'h8m7<'hP" +
    "o'A'hLd&w'mOb)R'm4b3l'q:d&@'rIm:t'sNb2I't5o/m'tHb)/'v9m74'wAb(r'w:b2}'y3d:('{Eb2[('4m7*((Fd%A(+Ud%u(/Ip*4(/:" +
    "m:g(0Lm:P(7Im:>(CKd)2(DUd*)(IPm-j(J>m-z(MEr2((MLr1%(N^r1W(OKk/C(]Um:=(aJd#_(bTd(e(cRd%:(hQr4g(jOk/N(kCo%|(oI" +
    "r54(oCd;>(pHm:/(vVb7<(x7b6W(|6p-!(}>d)t)!Rk/^)'Ub7I)'4w6')(=d)8)+Np:j)-;d*o)1Ur4|)1Md(*)2Qp-*)3<d;Z)3Qk/m)4J" +
    "p;.)8@p1|)8Cm-d)9Gp:m)=<d#A)=Np97)@:p-9)@<p8f)B:m-h)C:d'@)C[m-U)DJd!b)D]p8})H;p2<)K=d&.)Ofm-l)WBd*4)[Qm&^)^G" +
    "m-x)_:m&y)_Ld#z)ead*c)fId%S)gQd(@)k]w//)k9m'*)kIm.+)kBd#?)ncd'c)tRt;a)t9m.:)u>o)T)zFt;i*#;t;U*%<e)3*&Kd*F*(J" +
    "p7%*)6w/4*/7m&4*0Wt;Y*46e%j*;Ip0t*;;m&=*?Tt;[*B;m&Q*BKd#k*Bbm7X*FBm&q*F]w/-*J:m7V*TMp4**[9p3o*_<p+}*f=d*i*iK" +
    "d#'*med+H*oXr6?*qQw:0*x;p+q*|?b.F*|8w9N+(7r6m+(Zm(F+)Mr*.++ad#Q+0Ob3c+4:b3D+48r)L+4hw:^+47w9-+5;w8g+56r5>+7Y" +
    "b.8+94m(s+9Xr%-+<Ww0%+=;d!K+=dd*t+?Rr6)+Acm(`+BKr&<+COp2E+I;w9W+K>r4g+Pgw:|+Q;d#1+Q]o3u+SJw8y+T:w:.+U8b3K+V4" +
    "r&b+YYb.G+Z:p2<+[<r%c+`fb3O+e4w9B+g7r6g+jpk2.+mQw/z+n:r*R+q[e5;+rIr's+shw:?+v:w9p+w9r)8+wVd!++x^t2L+x6r#d+yg" +
    "p+s+z;w:f+|=p+b+|@w8i+}>r&J-&Sr6&-(sw7a-(7r)m-*ak2>--Ht2Q--:p+|-.=w91-0>p+g-29d!t-3[r5&-5Nr%U-6Ur4Q-=dp6K-?;" +
    "w9Y-@7r(`-Dew7^-H<r'G-Hia/>-V=a/'-Z=p5Z-]<e*x-]Gw89-^7w8v-a9p54-b>p5C-b8w6k-g7w7W-g6w8X-h8w7w-q=w7>-t7a.|-tE" +
    "a%/-x>a!c-}Ja#*.#Cw8h.*=w66.+<a#F./Ga%@.0Ba'<.0?a%a.2Jw6|.4;a&k.7Ia%'.8Aa+G.8Aa(+.9Ga'k.:Ea&A.;Ga)Y.<Gw84.<=" +
    "a!Q.<Ca*}.>@a!-.>Ca(z.?Ew6U.?7a#%.AHw7F.D<a*2.DDm)q.EFa+a.HHa(C.JJa)E.LCa'T.MFw5;.N9v01.NMw7k.O8a#c.OHa%6.OH" +
    "a'3.OAa&t.RCa+6.R?a%V.SCa*n.THw5i.T=a&Z.VBa!W.W>w4t.X>a)].XBa%k.Z<a*!.Z<a!t.[Ga's.[>w70._7a+P._Fa*:._Dv0F.`Z" +
    "v0_.a]t0..b9g(..d<g#0.e<w68.e8g!4.f7a'K.fBa(Z.gLw7L.g:g%(.g5g#u.g8g&M.h7g*|.h:a);.i?g&o.i7g'`.i4g#_.j3a(z.kF" +
    "g%J.m9g%a.m=g#L.n:g'+.n5g%9.n4t/}.o=g+>.q6g)h.r4g*C.r9g*g.t<t0I.t8g*U.u6g'].u4a20.x@g*z.x3g#k.x<g)P.y3g'{.y;" +
    "t0-.{?g&o.{5a2[/#Dg'P/#6g(8/%9"

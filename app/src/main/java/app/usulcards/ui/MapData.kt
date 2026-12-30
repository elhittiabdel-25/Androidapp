package app.usulcards.ui

// Written by tools/map/gen.py (coastline: Natural Earth, public domain): do not edit by hand.

internal const val MAP_W = 1063f
internal const val MAP_H = 491f

/** Where each section's city stands: "id x y". */
internal const val SPOTS =
    "jinayat 74 96;muamalat 80 165;usra 187 142;quran 380 220;tahara 467 200;adhkar 523 151;manhaj 682 165;sira 5" +
    "72 289;hajj 575 372;tawhid 680 437;shirk 758 317;siyam 676 265;tajwid 827 232;iman 876 126;atima 927 217;had" +
    "ith 946 85;akhlaq 1006 134;anbiya 440 255;sahaba 752 219"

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
    "Z!Z!Z1W~760,441 vWbVYTidrr~880,510 n-b8SISAQ3~1364,330 }mVTrikgpo~1364,330 NtKlGc9uMYNYQYWdhw~1504,438 z@fLY" +
    "PZSh[}oRQ~1364,330 }=oCwEfL}MTP}JeLqDaMvN}O^P~1654,463 V6VFUNVPWQs_gU}N}KkM~1751,252 pl`cW[d}RTa}^t~1751,252" +
    " }AVNrAk=p1~1891,170 }SRPfVXUXW_he}TZ"

/** Names of seas, deserts and rivers: the text, x, y, its turn, its kind. */
internal const val PLACES =
    "البحر المتوسط,263,145,0,s;البحر الأسود,449,41,0,s;بحر الخزر,798,65,72,s;البحر الأحمر,497,324,57,s;بحر العرب,901,417,0,s;الصحراء الكبرى,176,352,0,d;الربع الخالد,812,391,0,d;النيل,364,291,78,r;الفرات,581,149,24,r;دجلة,648,108,48,r;جيحون,919,57,44,r"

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
    ")U(3!-.p)S()!-.p)N'}!-.p)P'u!-.p)T'l!-.p)U'd!-.p+a(K!?.[-o(4!?.[.h(i!?.[+/&t!?.[-v''!?.[/S'l!?.[0r&1!?.[&0'(" +
    "!?.[&)&=!?.[.c'_!?.[)R'S!5.}"

/** What stands on it, from the far edge to the near one: the kind, x and y (two characters each, half units), the size. */
internal const val SIGHTS =
    "f(h!8Ag6r!88f)H!9=f']!:8g0}!:5g;#!:;g7*!;7f(P!;Bg9x!;;g:M!;7g7X!<=g6F!<4g9J!<=f)d!<>f*5!<=f%p!<<g4[!<:g6S!=4" +
    "f(@!=?g:f!=;g0E!>3f'*!>>g0V!?4g9g!?4f&s!@Df&+!@>g0k!@6f&H!A9f*O!A9g4=!A;f)V!D>g7D!E7g;?!E:f*&!FEg:B!G9g6y!H5" +
    "g6c!I;g9|!J4f%|!K?f&}!L;f'V!L9f)G!M<f)&!M<f%f!N=g4I!N4f'F!O9g;&!O<f'4!O@g:l!P=M&e!P_g:J!S4f*@!S9g4;!S:f(m!TF" +
    "f&<!V=g:8!V7f)d!W?v(Q!YXf)y!ZEf%n!]?f%Z!`Gf&'!`Af)+!a9v'P!aAf&:!f:w.2!f9M12!f]M1Q!lrf)2!l:w-B!n7M1o!qoc'i!r7" +
    "v'T!s=w5h!t8w-(!t6M2E!utf)J!v9w/#!w>v(q!yYr90!{Rr9f!{QM2Y!}Tf)]#!?f#0##9w.%##7f%<##?w.T#%=M%g#&SM%S#'`f#U#)B" +
    "v)|#*Bv'b#*LM3e#+rw!K#->M3!#/oM3;#0Xf#.#1:M3}#2kv'l#3If#b#5@f#I#6>f#;#7=v)c#7Jf%G#78f#w#9?v)8#;Ve7h#>FM4@#?d" +
    "w5a#?6d7&#BVf#!#B@w5}#E6t)e#F7t*.#G<v-c#INv.0#IPt*N#L;t3y#N?t)s#N;d7J#NJt3R#OAf-##OBt3f#O8v(E#OMv.O#PQv/>#QC" +
    "t;8#Q?v.r#RMf-E#REv._#SDw&F#S8v-y#VMv/J#XHf0c#X8f0S#Y=t4*#Y=v)=#[[t3w#[7v1E#^Ft:m#`>v.}#aNw!+#a;t(J#a<t'/#a7" +
    "v/y#aJw%k#d6M3)#fZt*p#f6w&^#g7t+!#k8g-[#l9t;X#mAt*l#p7d7a#qEg.P#q4t;H#qAg..#q:t'.#q3v)H#rFt;!#r>t:-#t?g-v#t5" +
    "d8B#uWw5o#v:w%W#w9w!A#w7c)V#w8t;6#w7t*a#x<M3=#x]g/7#|7g7I#}5g0.%!9g6e%#:g6{%%7M;c%&]t*h%'6g/x%';g.3%(7t:5%):" +
    "w&d%)9g-F%)3w61%*9g/Z%*8c)L%*6M;G%*Yt*|%+8w&C%.<g-i%04w&#%16w(z%26g:y%36m/>%:Om.a%:Ym/)%=Zt*}%=9w!8%?<m.L%?F" +
    "m.q%AUt(5%C:t('%E<g2B%E3f5@%F9g2g%H8g20%I3m+6%IRm-h%JWm+h%KRm.+%LNw*6%P:f5K%R@f5_%T8g2M%U:m-@%VQw(M%Y:w)+%^7" +
    "g8H%_9f6N%_9g2l%a5f&@%aAf&1%b=w!R%c;g96%f5g8q%g9f%p%g9M3c%iOM5u%lOw(g%l8M;g%l}M4(%lbg4r%m8M69%nWw(%%o;w*&%o7" +
    "g9+%u=g54%u8g8g%u9t/!%x5w)C&#>m&'&%Am%s&&Im&7&'Ft4*&)?g5+&):g4b&-5M4B&.Nt-V&.8w'v&29w(G&3>w(n&4:M4L&;Tm%d&<?" +
    "w)^&=7v.x&C<w!1&F=d6c&HCw(^&J6w+)&J=M4f&K`b9;&O3M54&Oed63&QHw*#&S:w+O&V9w*C&Y6b9A&]8w*^&c9o7'&hJb8d&j:d6P&lM" +
    "w+/&l7b5y&l7m83&nLb62&v9t)Y&z7m82&{Ab5k&}5b%i'#:t)D'#3e6w'(Jt!u')9r7P'3Mb%|'45t;g'5<b0y'54b%c'67t!s'>5d&t'CL" +
    "b%c'E5r7z'FLb1Y'F7t!w'L5e2/'MJm;8'MPb0{'Q9e9s'QJb14'Q5p#Z'Q<d&I']Lb(2'c4m:w'cIb(^'d4d%f'dEb)Y'f5d'+'gSb(M'm7" +
    "m:t'sNb3G'v7d&)'vLb3e'x3d#|'yId:*'}Gb3*(#9o'C(*Fd%P(.Qm:g(0Lo/N(1Gb2q(18p*:(5;m:P(7Im:>(CKr1z(DLd)((EXd)u(Jk" +
    "r1-(TXk/C(]Um:=(aJp+K(d:d;Z(hOk/N(kCd%W(lUd(](oPd#h(oYr4g(sCw5c(t7m:/(vVb6j(x2d)J(yjr53(zEd*7({Zw6'(|6p20(}C" +
    "p(@)#=p+|)&;p;*)&Ak/^)'Ud!t))kb7A))4d%y)+Vb6^).5d'u)4ik/m)4Jp1o)4>r4v)6Jp8s)9>p2%)9=d%-)<dp8d)?8p9&)C=e#G)DK" +
    "d(b)Hip1{)I;d*U)JWd'A)J^p;))K@p24)M<w/&)O8m-x)U:d*y)[Im&^)^Gm&y)_Ld(4)iad*3)jZd&1)jQm-|)jBe)@)kFm'*)kId#8)nP" +
    "w/%)o:m..)q:d#w)rYd%X)uPp44)w<t;^)x<d*z*!Jd'Q*%]t;i*'7p6v*);o)o*.Km&4*0Wp7'*8>t;Y*=?d#Q*=Tm&=*?Tt;i*?<m&Q*BK" +
    "d%3*CSw/9*D=m7X*FBm&q*F]m7V*TMp+_*X@p3s*Z:d+%*^Mp4**_<r6n*eSd#7*o_d!V*o]p+s*p=d+E*tQr66*xZw:S*y6w9s*}9p+n+%9" +
    "d*k+%Md!-+&Lm(F+)Mr*/+*Pw8x+*=w9G++;r4t+0Tb3Q+0:b3;+14r)?+3_r5M+6im(s+9Xw0&+;6w:h+;;m(`+BKr6z+Blb.[+B9b2p+E:" +
    "w9o+J>w93+K<r4@+Lro3`+NFb.E+O:r&A+OPp2U+R=r*^+Tiw8m+X9w:H+]9d#%+]Or5!+_[p2B+`<w/z+c9b3^+c7b.Q+d7d!9+d_r'#+ea" +
    "d#R+eZr%d+e`w9a+f6w;!+j9k2.+mQw:++n;r6;+skw9A+u>r(`+ufr%0+vfw8a+z9p+a+}<r5Z-%dr*6-'[t2T-)<r)D-)Yk2>--Hw7O--7" +
    "p+z-.9r&L-/gp+h-09r(#-0_r4N-0Nw82-1;d!s-2Lw9j-:>w:?-:8t2N-;9r';-=ip6[->@p6D-B:r4q-DSe*w-MEw8B-R<a/1-VDp5D-Y=" +
    "w7:-]8p5b-d=a.z-f<w8g-k7p5G-l;a/B-s9w7N-x6a%1-x<w80-x=w6d-y;w7+-y9a#).'Da&0.(?a%S.(@a!;./Fa'a.0Fw8t.1=a'E.2>" +
    "a#J.2@a!W.3>a(0.6Ga&R.6Da+l.7Da''.8>a%8.9=a#k.:@a!s.=?a&o.?=w7^.?8a+F.AHa+#.AAv0).BXa(n.BAw6<.C=w5f.C7a#5.F<" +
    "a)..FFa*9.GAw6}.H>a!Z.H>a)T.IJa%'.JBw8R.J<a&A.JFa#^.L>v0A.MQa(S.M>a't.N=m)t.NIa(6.OFw8'.P6a%d.PEa'D.UCa!y.U?" +
    "w4u.U6a+j.VIa').WCa!I.XHa%=.XEw5L.Y8a(n.ZCa*+.]=a+'.]Ka)@._Gg'x._4a'[._>g*m.`3w7P.`:g#T.b<g(V.b7v0R.cMw6l.d8" +
    "t0#.e8g%X.e4w66.e:a+P.fAg#x.g9g*Q.h;g!6.j4w73.j:a)b.kDt0F.k8g&M.l<g!j.m5g&d.m<g%-.n4g(E.n<g+f.n6g##.n3t0/.o>" +
    "g+;.p8g%P.q7g#L.q8t0T.s8g)I.s4t/u.s9g'p.v=g(k.w8g!b.y5g*R.y5g&t.z8g)-.z4g'`/#7g'@/#4a2]/#Ea27/(F"

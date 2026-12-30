"""The coastline of the cities' map (ui/MapData.kt), from Natural Earth's public-domain outline.

    npm pack world-atlas@2 && tar xzf world-atlas-*.tgz        (land-50m.json; pip install shapely)
    python3 tools/map/gen.py package/land-50m.json

The map is a drawing, not a survey: east and west are pressed together and the heartland (Egypt to Iraq, then
Khurasan) is widened, so that its cities have room. No borders are drawn. A place's position is place(lon, lat).
"""
import json, math, os, random, sys
from shapely.geometry import Polygon, Point, box
from shapely.ops import unary_union

LON0, LON1, LAT0, LAT1 = -13.5, 72.5, 10.6, 47.0


def bump(v, a, b, soft):
    s = lambda t: 1 / (1 + math.exp(-t))
    return s((v - a) / soft * 4) * s((b - v) / soft * 4)


def sx(lon): return 8.2 + 15.0 * bump(lon, 30.5, 48.5, 4) + 6.8 * bump(lon, 57, 70, 3)
def sy(lat): return 11.2 + 5.2 * bump(lat, 19.5, 35.5, 3)


STEP = 0.05
_X = [0.0]
for i in range(int((LON1 + 4 - (LON0 - 4)) / STEP)): _X.append(_X[-1] + sx(LON0 - 4 + (i + .5) * STEP) * STEP)
_Y = [0.0]
for i in range(int((LAT1 + 4 - (LAT0 - 4)) / STEP)): _Y.append(_Y[-1] + sy(LAT0 - 4 + (i + .5) * STEP) * STEP)


def at(tab, v, v0):
    t = (v - (v0 - 4)) / STEP
    i = max(0, min(len(tab) - 2, int(t)))
    return tab[i] + (tab[i + 1] - tab[i]) * (t - i)


X0, X1, Y0, Y1 = at(_X, LON0, LON0), at(_X, LON1, LON0), at(_Y, LAT0, LAT0), at(_Y, LAT1, LAT0)
W, H = round(X1 - X0), round(Y1 - Y0)


def place(lon, lat): return at(_X, lon, LON0) - X0, Y1 - at(_Y, lat, LAT0)


def land(path):
    t = json.load(open(path)); sc, tr = t["transform"]["scale"], t["transform"]["translate"]; arcs = []
    for a in t["arcs"]:
        x = y = 0; o = []
        for dx, dy in a: x += dx; y += dy; o.append((x * sc[0] + tr[0], y * sc[1] + tr[1]))
        arcs.append(o)
    out = []
    for g in t["objects"]["land"]["geometries"]:
        for poly in (g["arcs"] if g["type"] == "MultiPolygon" else [g["arcs"]]):
            rings = []
            for r in poly:
                o = []
                for i in r:
                    a = arcs[i] if i >= 0 else arcs[~i][::-1]
                    o += a if not o else a[1:]
                rings.append(o)
            if len(rings[0]) > 3: out.append(Polygon(rings[0], rings[1:]).buffer(0))
    return unary_union(out)


def projected(path):
    g = land(path).intersection(box(LON0 - 3, LAT0 - 3, LON1 + 3, LAT1 + 3))
    out = []
    for p in (g.geoms if hasattr(g, "geoms") else [g]):
        q = Polygon([place(*c) for c in p.exterior.coords], [[place(*c) for c in h.coords] for h in p.interiors]).buffer(0)
        out.append(q)
    return unary_union(out)


# two characters a point: the step from the last one in half units, -44 to 44; no $ " \ so it fits a Kotlin string
ALPHA = [c for c in map(chr, range(33, 127)) if c not in "$\"\\~,"][:89]


def encode(ring):
    pts = [(round(x * 2), round(y * 2)) for x, y in ring]
    x, y = pts[0]
    s = f"{x},{y} "
    for a, b in pts[1:-1]:
        while (a, b) != (x, y):
            dx, dy = max(-44, min(44, a - x)), max(-44, min(44, b - y))
            if abs(a - x) > 44 or abs(b - y) > 44:          # a long straight side: equal parts
                k = max(abs(a - x), abs(b - y)) / 44
                dx, dy = round((a - x) / k), round((b - y) / k)
            s += ALPHA[dx + 44] + ALPHA[dy + 44]
            x += dx; y += dy
    return s



# ---------------------------------------------------------------- the nineteen cities: where, and how far moved for room

CITIES = {
    "jinayat": (-4.78, 37.89, 2, -6), "muamalat": (-5.0, 34.03, 10, 12), "usra": (10.1, 35.68, -7, 13), "quran": (31.24, 30.04, -4, 2),
    "tahara": (35.23, 31.78, -4, 10), "adhkar": (36.29, 33.51, 28, -11), "manhaj": (44.36, 33.31, 0, 0), "sira": (39.61, 24.47, 0, -21),
    "hajj": (39.83, 21.42, -2, 13), "tawhid": (44.19, 15.37, 2, 0), "shirk": (46.58, 24.73, 26, 12), "siyam": (43.99, 26.09, 2, -18),
    "tajwid": (52.5, 29.6, 16, 6), "iman": (58.8, 36.21, 0, 4), "atima": (61.86, 30.96, 6, 14), "hadith": (64.43, 39.77, -14, 4),
    "akhlaq": (67.28, 37.22, 4, 24), "anbiya": (33.97, 28.54, -2, 12), "sahaba": (47.8, 30.5, -4, 8),
}
SPOT = {k: (place(a, b)[0] + dx, place(a, b)[1] + dy) for k, (a, b, dx, dy) in CITIES.items()}

RIVERS = [   # width, then the course
    (3.4, [(32.5, 9), (32.5, 15.6), (33.9, 17.2), (33.6, 18.6), (31.6, 19.3), (30.6, 18.2), (30.4, 19.8), (31.2, 21.6), (32.9, 23.9), (32.7, 25.6), (31.3, 27.1), (30.8, 28.6), (31.2, 30.0)]),
    (2.4, [(31.2, 30.0), (30.7, 30.8), (30.4, 31.5)]), (2.4, [(31.2, 30.0), (31.5, 30.9), (31.8, 31.6)]),
    (2.2, [(32.5, 15.6), (33.6, 14.0), (34.9, 11.8), (37.3, 11.9)]),
    (2.6, [(39.6, 39.7), (38.4, 38.6), (38.2, 37.3), (38.1, 36.4), (39.1, 35.9), (40.9, 34.6), (42.6, 33.9), (43.7, 32.9), (44.6, 31.9), (46.2, 31.1), (47.4, 31.0), (48.5, 30.0)]),
    (2.6, [(40.2, 38.1), (41.6, 37.3), (43.1, 36.3), (43.7, 35.0), (44.5, 33.7), (44.7, 33.0), (45.9, 32.5), (46.9, 31.8), (47.4, 31.0)]),
    (3.0, [(74, 37.4), (71.4, 37.9), (69.4, 37.1), (67.3, 37.1), (65.4, 37.7), (63.7, 39.0), (62.0, 40.7), (60.6, 42.2), (59.3, 43.6)]),
    (2.4, [(74, 41.0), (71.3, 40.8), (69.2, 40.3), (68.2, 41.9), (66.4, 43.6), (64.4, 44.7), (61.4, 46.2)]),
    (2.8, [(74, 35.2), (72.0, 33.6), (71.0, 31.4), (70.0, 29.0), (68.5, 27.4), (68.4, 25.6), (67.6, 24.0)]),
    (2.0, [(-2.9, 38.0), (-4.4, 37.7), (-5.8, 37.3), (-6.4, 36.8)]), (1.9, [(-3.6, 43.0), (-1.4, 41.8), (0.8, 40.7)]),
    (2.4, [(15, 48), (19, 46.4), (20.5, 44.9), (23, 43.8), (26.5, 43.9), (28.2, 45.2), (29.7, 45.2)]),
    (2.2, [(38, 48.6), (41, 47.6), (39.4, 47.1)]), (2.6, [(45, 48.6), (47.2, 46.8), (48.3, 45.8)]),
    (2.0, [(-11, 14.4), (-13.2, 16.4), (-16.4, 16.0)]), (2.4, [(-7, 10), (-4.2, 14.4), (-1.6, 16.8), (0.6, 16.0), (2.4, 13.4), (4, 10)]),
]

# soft patches of colour over the sand: lon, lat, radius, colour (see GROUND in MapArt.kt), strength
MEADOW, WOOD, OLIVE, PALE, DEEP, ROSE, STEPPE, SAVANNA, HIGH, SALT, LUSH = range(11)
PATCHES = [
    (3, 46, 78, MEADOW, 95), (10, 47, 70, WOOD, 85), (18, 46, 80, MEADOW, 95), (28, 47.5, 80, MEADOW, 90), (38, 48, 92, STEPPE, 95), (50, 48, 95, STEPPE, 95), (62, 47, 110, STEPPE, 95), (72, 45, 80, STEPPE, 90),
    (-4, 41, 62, OLIVE, 95), (-7, 42.8, 40, MEADOW, 90), (-1, 39, 34, OLIVE, 85), (-5.5, 37.5, 30, MEADOW, 90),
    (12, 43.6, 44, MEADOW, 95), (15.5, 41, 34, OLIVE, 95), (15, 38, 24, OLIVE, 90), (9, 41, 24, OLIVE, 90), (9, 39.5, 20, OLIVE, 90),
    (20, 43.4, 52, WOOD, 90), (24, 42, 48, MEADOW, 95), (22, 38.8, 40, OLIVE, 95), (25, 35.2, 18, OLIVE, 90), (33, 35, 14, OLIVE, 90),
    (29, 40, 42, MEADOW, 92), (33.5, 40.8, 44, WOOD, 70), (34, 38.7, 50, STEPPE, 85), (39, 40.6, 48, MEADOW, 85), (31, 37.2, 30, OLIVE, 90), (36, 37.4, 36, OLIVE, 80), (41, 38.6, 40, STEPPE, 75),
    (41, 43.4, 48, WOOD, 85), (45, 42.4, 52, MEADOW, 90), (47.6, 40.2, 40, MEADOW, 80),
    (-6.4, 34.6, 34, MEADOW, 95), (-8.6, 32.2, 24, OLIVE, 90), (-3, 34.6, 26, OLIVE, 90), (0, 35.6, 26, OLIVE, 90), (4, 36.4, 30, MEADOW, 92), (8.6, 36.6, 28, MEADOW, 90), (10.4, 35.2, 18, OLIVE, 80),
    (21.8, 32.4, 17, OLIVE, 85), (13.6, 32.6, 12, OLIVE, 60),
    (35.8, 33.9, 28, MEADOW, 88), (35.2, 32, 20, OLIVE, 90), (36.8, 35.8, 30, OLIVE, 85),
    (43, 36.8, 34, OLIVE, 85), (45.3, 35.6, 28, OLIVE, 70), (44.2, 33.2, 20, LUSH, 55), (45.6, 32.1, 20, LUSH, 70), (47.2, 31.0, 20, LUSH, 80),
    (49.4, 37.2, 20, WOOD, 95), (52.6, 36.7, 18, WOOD, 95), (54.6, 36.9, 14, WOOD, 85), (47.4, 34.6, 40, STEPPE, 75), (50.6, 31.6, 34, HIGH, 60), (52.6, 29.6, 20, OLIVE, 70),
    (54.6, 34.4, 38, SALT, 85), (58.4, 30.8, 36, ROSE, 60), (61.6, 31.2, 16, LUSH, 55), (64, 30.2, 34, DEEP, 60),
    (57.6, 37.4, 36, STEPPE, 90), (61.6, 35.8, 38, STEPPE, 85), (60, 39.6, 42, DEEP, 55), (64.6, 39.9, 26, LUSH, 65), (67.4, 38.4, 40, STEPPE, 80), (69.6, 40.4, 38, MEADOW, 88), (71.6, 38.2, 44, HIGH, 60), (63.6, 42.6, 40, ROSE, 45),
    (67.6, 34.6, 48, HIGH, 70), (72.4, 33, 40, MEADOW, 90), (71.8, 27.8, 38, DEEP, 60), (73, 23.6, 40, MEADOW, 85), (68.8, 27.6, 22, LUSH, 70), (66, 26.4, 34, HIGH, 40),
    (43.6, 24.4, 66, DEEP, 45), (50.6, 20.4, 78, ROSE, 80), (46.6, 21.6, 40, ROSE, 40), (41, 28.6, 36, ROSE, 65), (46.8, 26.6, 20, ROSE, 45), (49.7, 25.4, 16, LUSH, 60),
    (44.1, 14.4, 26, MEADOW, 80), (43.1, 17.2, 18, OLIVE, 75), (41.6, 19.6, 13, OLIVE, 55), (49.4, 16, 20, OLIVE, 45), (54.2, 17.2, 13, LUSH, 80), (57.4, 23.2, 20, HIGH, 55), (56.6, 24.4, 9, LUSH, 60),
    (-4, 27, 78, DEEP, 60), (8, 27.4, 82, PALE, 80), (1, 22, 80, ROSE, 45), (13, 22.6, 80, DEEP, 50), (22, 26.6, 74, PALE, 80), (20, 20, 70, ROSE, 45), (28.4, 23.6, 48, DEEP, 45), (-9.6, 23, 54, PALE, 70),
    (-11, 13.4, 58, SAVANNA, 95), (-3, 13, 62, SAVANNA, 95), (6, 13, 64, SAVANNA, 95), (15, 12.8, 64, SAVANNA, 95), (24, 12.6, 64, SAVANNA, 95), (33, 13, 52, SAVANNA, 90), (-6, 10.4, 60, MEADOW, 80), (8, 10.4, 60, MEADOW, 80), (22, 10.4, 60, MEADOW, 75),
    (38.4, 12, 42, MEADOW, 95), (36, 15.2, 26, SAVANNA, 75), (42, 10.6, 26, SAVANNA, 80), (47, 10.4, 26, SAVANNA, 60),
]
NILE_GREEN = 9.5

# the caravan roads between the cities: a city by its section, or a point on the way
ROADS = [
    ["jinayat", (-5.4, 35.9), "muamalat"], ["muamalat", (-2.4, 34.4), (3.4, 35.0), (7.4, 35.2), "usra"], ["usra", (11.6, 33.2), (14.6, 31.2), (18.8, 29.7), (24.0, 30.6), "quran"],
    ["quran", (33.0, 30.6), "tahara"], ["tahara", (36.6, 32.4), "adhkar"], ["adhkar", (38.6, 34.4), (41.4, 34.8), "manhaj"], ["tahara", (36.2, 30.6), (36.4, 28.8), (37.6, 26.8), "sira"], ["sira", (39.0, 23.0), "hajj"],
    ["hajj", (41.4, 19.6), (43.6, 17.6), "tawhid"], ["hajj", (42.8, 22.6), "shirk"], ["shirk", "siyam"], ["siyam", "sira"], ["quran", (32.6, 29.4), "anbiya"], ["anbiya", (34.9, 29.6), "tahara"], ["manhaj", (46.2, 31.6), "sahaba"], ["manhaj", (44.2, 31.4), (43.4, 29.2), "siyam"], ["sahaba", (50.0, 30.6), "tajwid"],
    ["manhaj", (46.6, 34.6), (48.8, 34.9), (51.4, 35.2), (54.6, 35.8), "iman"], ["tajwid", (55.4, 30.4), (58.4, 29.8), "atima"], ["iman", (60.6, 34.0), "atima"], ["iman", (61.6, 37.2), "hadith"], ["hadith", (66.0, 38.8), "akhlaq"],
]
# names written on the land: lon, lat, turn in degrees, kind (s = sea, d = desert, r = river)
NAMES = [("البحر المتوسط", 18.6, 34.6, 0, "s"), ("البحر الأسود", 34.3, 43.35, 0, "s"), ("بحر الخزر", 51.0, 41.2, 72, "s"), ("البحر الأحمر", 36.35, 23.6, 57, "s"), ("بحر العرب", 60.5, 17.2, 0, "s"),
         ("الصحراء الكبرى", 8.0, 21.9, 0, "d"), ("الربع الخالد", 52.6, 19.3, 0, "d"), ("النيل", 30.0, 25.6, 78, "r"), ("الفرات", 40.0, 34.3, 24, "r"), ("دجلة", 42.9, 37.4, 48, "r"), ("جيحون", 61.7, 41.9, 44, "r")]
OASES = ["sira", "siyam", "shirk", "adhkar", "manhaj", "tajwid", "hadith", "muamalat", "jinayat", "sahaba"]          # cities among their gardens

rnd = random.Random(1447)
sights, taken = [], []


def far(x, y, r, room=1.0):
    """Nothing else stands there, and no city or its name."""
    for cx, cy in SPOT.values():
        if abs(x - cx) < 27 + r and -34 - r * .3 < y - cy < 5 + r * 1.2: return False         # the city
        if abs(x - cx) < 34 + r and 0 < y - cy < 27 + r * 1.2: return False                    # its name
    return all(math.hypot(x - a, y - b) > (r + c) * room for a, b, c in taken)


def put(kind, x, y, s, room=1.0, sea=False, dry=True):
    if not (4 < x < W - 4 and 10 < y < H + 6): return False
    p = Point(x, y)
    if sea != (not LAND.contains(p)): return False
    if LAND.boundary.distance(p) < s * (1.1 if sea else 0.42 if kind in "mMvk" else 0.7): return False
    if dry and not sea and STREAM.distance(p) < s * 0.7 + 1.6: return False
    if not far(x, y, s, room): return False
    sights.append((kind, x, y, s)); taken.append((x, y, s * (0.62 if kind in "mMvk" else 1.15 if kind in "dr" else 0.8)))
    return True


def chain(kind, pts, size, step=0.82, wide=5, room=0.40, vary=0.28):
    """A mountain range: peaks along a line, with foothills on both sides."""
    q = [place(*p) for p in pts]
    for (x0, y0), (x1, y1) in zip(q, q[1:]):
        n = max(1, round(math.hypot(x1 - x0, y1 - y0) / (size * step)))
        for i in range(n):
            t = (i + rnd.uniform(.2, .8)) / n
            s = size * rnd.uniform(1 - vary, 1 + vary)
            put(kind, x0 + (x1 - x0) * t + rnd.uniform(-wide, wide), y0 + (y1 - y0) * t + rnd.uniform(-wide, wide), s, room)


def scatter(kind, lon, lat, rx, ry, count, size, room=1.0, vary=0.25, sea=False):
    cx, cy = place(lon, lat)
    for _ in range(count * 7):
        if count <= 0: return
        a, r = rnd.uniform(0, 2 * math.pi), math.sqrt(rnd.random())
        if put(kind, cx + math.cos(a) * r * rx, cy + math.sin(a) * r * ry, size * rnd.uniform(1 - vary, 1 + vary), room, sea): count -= 1


def landscape():
    # ranges first (M = snow, m = brown, v = green, k = the dark rock of the Hijaz), then dunes, then what grows
    chain("M", [(-9.2, 30.9), (-7.2, 31.6), (-5.4, 32.6)], 13); chain("m", [(-5, 33), (-2.4, 33.8), (1, 34.8), (5, 35.5)], 9)
    chain("M", [(-4, 37.0), (-2.6, 37.2)], 8); chain("v", [(-6, 40.4), (-3.4, 41)], 10); chain("M", [(-1.6, 42.9), (2.2, 42.5)], 12)
    chain("M", [(6.2, 45.2), (8, 46.4), (12, 47)], 15); chain("v", [(10, 44.3), (13.2, 42.6), (15.6, 40.6)], 8.5)
    chain("v", [(15.6, 44.8), (18.6, 43.2), (20.6, 41.4), (21.6, 39.6)], 11); chain("v", [(23, 42.6), (26, 42.7)], 9)
    chain("m", [(29.6, 37.1), (32.4, 36.9), (34.8, 37.5), (37, 38.2)], 11); chain("v", [(33.6, 41.2), (37, 40.6), (41, 40.8)], 10)
    chain("M", [(38.6, 44.0), (41.6, 43.4), (44.6, 42.8), (47.2, 41.8)], 16); chain("M", [(43.6, 39.7), (44.6, 39.7)], 12)
    chain("v", [(35.9, 34.4), (36.1, 33.95)], 7.5, wide=1)
    chain("k", [(36.4, 28.2), (37.6, 26.6), (38.6, 25.2), (38.7, 23.6)], 10); chain("k", [(40.9, 20.6), (42, 19.2), (43, 17.6)], 12); chain("k", [(43.6, 13.7), (45.4, 14.2)], 9)
    chain("M", [(45, 36.6), (46.8, 34.6), (48.8, 33.2)], 13); chain("m", [(49.6, 32.4), (51, 31.2)], 12); chain("m", [(53.4, 28.4), (56.4, 28)], 10)
    chain("M", [(50, 36.5), (51.6, 35.9), (53.8, 36.2)], 14); chain("m", [(56.2, 37.9), (58.6, 37.5)], 10); chain("m", [(60.2, 33.6), (60.4, 32.6)], 8)
    chain("M", [(64.6, 34.7), (67, 34.9), (69.4, 35.4), (72, 36.2)], 18); chain("M", [(66.2, 33.6), (69, 33.6)], 13); chain("M", [(70, 38.7), (72.4, 39.2)], 17); chain("M", [(70.4, 41.8), (72.6, 42.2)], 14)
    chain("m", [(66.2, 27), (67, 29), (69.6, 31.2)], 10); chain("m", [(56.3, 25.2), (57.4, 23.6), (58.8, 22.9)], 9); chain("m", [(57, 29.4), (57.4, 30.6)], 9)
    chain("m", [(3.6, 24.2), (5.4, 23.0), (8.4, 23.6)], 12); chain("m", [(5.4, 25.2), (9.2, 25.0)], 9); chain("m", [(15.4, 21.6), (17.4, 20.4), (19.6, 21.2)], 13); chain("m", [(33.2, 26.6), (34.6, 24.4)], 7.5)
    chain("v", [(38, 13.4), (39.4, 11.6)], 13); chain("m", [(24, 13), (24.6, 13.4)], 9)
    for lon, lat, rx, ry, n, s, k in [
        (-3, 25.6, 60, 40, 12, 14, "d"), (0.8, 30.2, 34, 14, 6, 11, "d"), (7.4, 30.6, 30, 16, 6, 12, "d"), (13, 25.4, 44, 22, 8, 14, "d"), (22.6, 27.6, 46, 24, 9, 14, "d"), (-9.6, 20.4, 40, 34, 8, 13, "d"),
        (1.6, 19.6, 60, 24, 9, 14, "r"), (12, 18, 60, 20, 8, 14, "r"), (23, 20, 44, 30, 8, 14, "r"), (27.6, 25.4, 22, 26, 5, 12, "d"), (29.6, 21.4, 20, 20, 3, 12, "d"),
        (50.6, 20.2, 74, 26, 17, 16, "r"), (53.4, 22.2, 30, 10, 4, 13, "r"), (41, 28.5, 32, 11, 7, 12, "r"), (47.6, 27.2, 16, 13, 4, 10, "r"), (47.6, 22.6, 30, 12, 4, 13, "r"), (46.6, 18, 30, 12, 4, 13, "r"),
        (54.8, 33.6, 30, 10, 4, 10, "d"), (58.6, 31.8, 22, 10, 3, 11, "r"), (64.4, 29.8, 26, 9, 4, 11, "d"), (60.4, 39.4, 28, 12, 5, 11, "d"), (64, 42.6, 26, 10, 4, 11, "r"), (71.4, 27.4, 20, 14, 3, 12, "d"), (57, 41.6, 26, 12, 3, 11, "d"),
    ]: scatter(k, lon, lat, rx, ry, n, s, room=0.8)
    # oases and caravans of the desert
    for lon, lat in [(25.4, 29.0), (9.4, 30.0), (-3.6, 31.0), (2.4, 27.0), (23.2, 24.2), (12.8, 18.6), (49.6, 25.2), (37.4, 29.6), (-6.4, 21.4), (57.4, 33.6), (45.6, 20.2), (51.6, 17.4)]: scatter("o", lon, lat, 14, 9, 1, 9, room=0.8, vary=0.1)
    for lon, lat in [(1.6, 24.4), (18.4, 24.6), (47.8, 19.4), (41.4, 31.4), (55.6, 32.4), (60.2, 41.2), (29.4, 17.2), (-6.6, 26.6), (64.4, 31.6)]: scatter("e", lon, lat, 22, 14, 1, 9, room=0.8, vary=0.1)
    # palms on the rivers and in the oases
    for lon, lat, rx, ry, n, s in [
        (30.9, 30.9, 13, 8, 5, 6.5), (31.0, 28.4, 9, 12, 4, 6.5), (32.2, 26.4, 9, 12, 4, 6.5), (31.6, 22.4, 10, 14, 3, 6), (31.6, 18.6, 16, 8, 4, 6), (25.5, 29.2, 7, 5, 3, 6), (-4.4, 31.4, 8, 5, 3, 6), (5.4, 33.6, 8, 5, 3, 6), (9.5, 30.2, 6, 4, 2, 6), (14.6, 27, 7, 5, 3, 6),
        (46.2, 31.8, 18, 9, 6, 7), (47.6, 30.7, 9, 6, 3, 7), (43.2, 33.6, 9, 6, 3, 6), (49.6, 25.4, 10, 9, 6, 7), (51.2, 25.3, 5, 6, 1, 5), (39.9, 24.9, 26, 24, 5, 7), (43.2, 26.4, 40, 18, 6, 7), (47.6, 24.1, 40, 16, 5, 7), (42.6, 20.2, 9, 8, 2, 6), (56.7, 24.2, 8, 8, 3, 5.5), (54.4, 17.3, 10, 4, 4, 6), (49, 15.9, 14, 5, 3, 6), (62.6, 26.2, 14, 6, 3, 6), (68.6, 26.4, 9, 14, 4, 6.5), (45.6, 22.6, 10, 6, 2, 6),
    ]: scatter("p", lon, lat, rx, ry, n, s, room=0.72, vary=0.18)
    # t = olive and oak, c = cypress, f = fir, a = acacia, g = grass, b = bushes
    for lon, lat, rx, ry, n, s, k in [
        (-5.5, 38.9, 34, 14, 7, 5.5, "t"), (-1.2, 39, 14, 16, 5, 5.5, "t"), (-7.8, 42.6, 12, 16, 7, 6.5, "f"), (-3, 42.4, 26, 10, 6, 6, "f"), (3, 45.8, 40, 20, 12, 7, "f"), (11, 45.4, 30, 8, 6, 6.5, "f"), (12.4, 43.2, 14, 14, 4, 6, "c"), (16.4, 41, 14, 8, 3, 5.5, "t"), (14.4, 37.6, 10, 5, 3, 5, "t"), (9.1, 41.6, 4, 9, 3, 5, "f"), (9, 39.8, 5, 9, 3, 5, "t"),
        (18, 46, 46, 14, 14, 7, "f"), (24, 45.6, 34, 14, 12, 7, "f"), (22, 43.8, 26, 10, 6, 6.5, "f"), (24.6, 41.3, 22, 7, 5, 6, "t"), (22.2, 38.4, 14, 14, 5, 5.5, "c"), (30, 47, 34, 9, 7, 6.5, "f"), (25, 35.2, 12, 3, 2, 5, "t"), (33.2, 35.1, 9, 3, 2, 5, "t"),
        (28.6, 39, 14, 18, 7, 5.5, "t"), (32, 41.3, 26, 6, 8, 7, "f"), (38.6, 41, 28, 5, 7, 6.5, "f"), (40.6, 42.3, 10, 9, 4, 6.5, "f"), (45.6, 41.2, 22, 8, 5, 6, "t"), (33.6, 39.2, 40, 12, 7, 5, "g"), (37.4, 39.4, 26, 10, 4, 5, "g"),
        (-6.6, 34.9, 18, 10, 5, 5.5, "t"), (-8.8, 31.9, 14, 12, 4, 5.5, "t"), (-2, 35.1, 18, 5, 4, 5.5, "t"), (3, 36.4, 24, 4, 6, 6, "f"), (7.4, 36.6, 14, 5, 5, 6, "f"), (9.6, 36.6, 8, 5, 3, 5.5, "t"), (21.7, 32.6, 12, 3, 4, 5, "t"),
        (36.6, 35.4, 14, 14, 6, 5.5, "t"), (35.3, 33.0, 8, 8, 4, 5.5, "c"), (35.6, 31.0, 14, 6, 2, 5, "t"), (42.6, 36.9, 26, 8, 5, 5, "g"), (45.4, 35.4, 12, 8, 3, 5.5, "t"), (37.6, 34.6, 20, 10, 3, 4.5, "g"),
        (49.2, 37.2, 9, 7, 6, 6.5, "f"), (52.4, 36.7, 20, 4, 7, 6.5, "f"), (47.6, 35.6, 22, 10, 4, 5, "g"), (52, 30.4, 12, 7, 3, 6.5, "c"), (53.4, 29.2, 14, 7, 3, 6.5, "c"),
        (58, 38.6, 40, 8, 6, 5, "g"), (62, 36.2, 24, 12, 5, 5, "g"), (65.6, 39, 20, 8, 3, 5.5, "t"), (69.4, 40.2, 22, 10, 7, 6, "t"), (68.4, 37.8, 24, 8, 4, 5, "g"), (55, 46, 46, 10, 9, 5, "g"), (66, 45.6, 60, 14, 13, 5, "g"), (47, 45.6, 24, 12, 5, 5, "g"), (39, 46.4, 34, 9, 6, 5, "g"),
        (72.2, 32.6, 14, 14, 6, 6, "t"), (72, 24, 12, 14, 6, 6, "t"), (43.6, 14.6, 10, 8, 3, 5.5, "t"), (42.6, 18.2, 8, 8, 3, 5.5, "t"),
        (-9, 13.4, 34, 16, 9, 8, "a"), (0, 13.6, 48, 16, 12, 8, "a"), (11, 13, 50, 14, 11, 8, "a"), (21, 12.6, 46, 14, 10, 8, "a"), (31, 13, 34, 14, 7, 8, "a"), (36.4, 15.6, 14, 10, 3, 7, "a"), (38.4, 11.4, 18, 8, 5, 6.5, "t"), (42.4, 10.8, 18, 6, 3, 7, "a"),
        (-6, 11.6, 60, 9, 10, 5, "g"), (14, 11.4, 80, 9, 12, 5, "g"), (29, 11.6, 40, 9, 6, 5, "g"), (44, 29.8, 40, 10, 4, 4.5, "b"), (40, 31.6, 34, 12, 4, 4.5, "b"), (44.6, 20.4, 34, 14, 4, 4.5, "b"), (57, 27, 30, 8, 3, 4.5, "b"), (52.6, 32.8, 26, 10, 3, 4.5, "b"), (18, 30.4, 40, 8, 4, 4.5, "b"), (-1, 32, 34, 10, 4, 4.5, "b"), (62.4, 33.6, 24, 10, 3, 4.5, "b"), (35, 20.4, 12, 22, 3, 4.5, "b"),
    ]: scatter(k, lon, lat, rx, ry, n, s, room=0.62 if k in "tcf" else 0.85)
    # small waves, away from the shore
    for lon, lat, rx, ry, n in [(-12, 38, 16, 60, 6), (-12.6, 22, 6, 60, 2), (4, 39.6, 40, 16, 7), (18, 35.4, 60, 20, 12), (29, 33.6, 44, 12, 8), (18.4, 39.4, 14, 14, 3), (34, 43.6, 50, 14, 8), (51, 41, 14, 40, 6), (38.4, 19.8, 14, 34, 4), (36.4, 24.6, 10, 26, 3), (51.4, 27, 22, 12, 4), (58, 15, 70, 40, 18), (65, 20, 60, 34, 16), (50, 12.4, 40, 10, 5), (25, 37.6, 12, 12, 2)]:
        scatter("w", lon, lat, rx, ry, n, 5.5, room=1.5, vary=0.2, sea=True)
    sights.sort(key=lambda s: s[2])


def two(v): return ALPHA[int(v) // 89] + ALPHA[int(v) % 89]


if __name__ == "__main__":
    from shapely.geometry import LineString
    g = projected(sys.argv[1])
    parts = [p for p in (g.geoms if hasattr(g, "geoms") else [g]) if p.area > 26]
    LAND = unary_union(parts)
    rings = []
    for p in parts:
        q = p.simplify(0.9)
        rings.append(q.exterior.coords)
        rings += [h.coords for h in q.interiors if Polygon(h).area > 30]

    def smooth(pts, n=5):
        """A bending course through the points (Catmull-Rom)."""
        q = [pts[0]] + pts + [pts[-1]]; out = []
        for a, b, c, d in zip(q, q[1:], q[2:], q[3:]):
            for i in range(n):
                t = i / n
                out.append(tuple(.5 * (2 * b[k] + (c[k] - a[k]) * t + (2 * a[k] - 5 * b[k] + 4 * c[k] - d[k]) * t * t + (3 * b[k] - a[k] - 3 * c[k] + d[k]) * t ** 3) for k in (0, 1)))
        return out + [pts[-1]]

    courses = []
    for w, pts in RIVERS:
        q = [place(*p) for p in pts]
        bend = []
        for (x0, y0), (x1, y1) in zip(q, q[1:]):                  # a little wandering between the known points
            bend.append((x0, y0)); d = math.hypot(x1 - x0, y1 - y0)
            if d > 16: k = rnd.choice((-1, 1)) * d * .09; bend.append(((x0 + x1) / 2 - (y1 - y0) / d * k, (y0 + y1) / 2 + (x1 - x0) / d * k))
        courses.append((w, LineString(smooth(bend + [q[-1]])).simplify(0.35)))
    STREAM = unary_union([c for _, c in courses])
    roads = [LineString(smooth([SPOT[p] if isinstance(p, str) else place(*p) for p in r], 8)).simplify(0.4) for r in ROADS]
    landscape()
    patches = [(*place(a, b), r, c, k) for a, b, r, c, k in PATCHES]
    nile = courses[0][1]
    for i in range(34):                                          # the green banks of the Nile
        p = nile.interpolate(0.30 + 0.70 * i / 33, normalized=True); patches.append((p.x, p.y, NILE_GREEN, LUSH, 85))
    patches += [(SPOT[k][0], SPOT[k][1] - 4, 27, LUSH, 62) for k in OASES]
    p = place(31.05, 30.95); patches.append((*p, 17, LUSH, 100))
    data = [encode(list(r)) for r in rings]
    def course(w, c):
        q = list(c.coords); return ALPHA[round(w * 10)] + encode(q + [q[-1]])
    kinds = {}
    for s in sights: kinds[s[0]] = kinds.get(s[0], 0) + 1
    put_ = lambda parts, sep: (" +\n".join(f'    "{sep.join(parts[i:i + 1])}"' for i in range(len(parts))))
    def block(text, n=108): return " +\n".join(f'    "{text[i:i + n]}"' for i in range(0, len(text), n))
    out = os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "..", "app", "src", "main", "java", "app", "usulcards", "ui", "MapData.kt")
    open(out, "w", encoding="utf-8").write(
        "package app.usulcards.ui\n\n"
        "// Written by tools/map/gen.py (coastline: Natural Earth, public domain): do not edit by hand.\n\n"
        f"internal const val MAP_W = {W}f\ninternal const val MAP_H = {H}f\n\n"
        "/** Where each section's city stands: \"id x y\". */\n"
        f"internal const val SPOTS =\n{block(';'.join(f'{k} {x:.0f} {y:.0f}' for k, (x, y) in SPOT.items()))}\n\n"
        "/** Land and inland seas: each outline its first point, then two characters a step, in half units. */\n"
        f"internal const val COAST =\n{block('~'.join(data))}\n\n"
        "/** Rivers: the width in tenths, then the course written like the coast. */\n"
        f"internal const val STREAMS =\n{block('~'.join(course(w, c) for w, c in courses))}\n\n"
        "/** The caravan roads, written like the coast. */\n"
        f"internal const val ROADS =\n{block('~'.join(encode(list(r.coords) + [r.coords[-1]]) for r in roads))}\n\n"
        "/** Names of seas, deserts and rivers: the text, x, y, its turn, its kind. */\n"
        f"internal const val PLACES =\n    \"{';'.join(f'{t},{place(a, b)[0]:.0f},{place(a, b)[1]:.0f},{r},{k}' for t, a, b, r, k in NAMES)}\"\n\n"
        "/** Soft patches of colour: x, y, radius (two characters each), the colour, its strength. */\n"
        f"internal const val GROUNDS =\n{block(''.join(two(x + 200) + two(y + 200) + two(r) + ALPHA[c] + ALPHA[round(k * .88)] for x, y, r, c, k in patches))}\n\n"
        "/** What stands on it, from the far edge to the near one: the kind, x and y (two characters each, half units), the size. */\n"
        f"internal const val SIGHTS =\n{block(''.join(k + two(x * 2) + two(y * 2) + ALPHA[min(88, round(s * 4))] for k, x, y, s in sights))}\n")
    print("map", W, "x", H, "| outlines", len(rings), "| patches", len(patches), "| sights", len(sights), kinds, "| file", os.path.getsize(out))

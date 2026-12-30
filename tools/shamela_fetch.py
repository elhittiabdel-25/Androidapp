"""Fetch whole books from shamela.ws as text: one '=== PAGE n ===' block per page.
usage: python3 shamela_fetch.py LIST OUTDIR   (LIST lines: <name> <book id> [first page] [last page])"""
import re, sys, os, time, html, urllib.request

UA = "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0 Safari/537.36"


def get(url):
    for t in range(4):
        try:
            req = urllib.request.Request(url, headers={"User-Agent": UA})
            return urllib.request.urlopen(req, timeout=40).read().decode("utf-8", "ignore")
        except Exception as e:
            err = e
            time.sleep(3 + 5 * t)
    print("FAIL", url, err)
    return ""


def text_of(page):
    m = re.search(r'<div class="nass[^"]*"[^>]*>(.*?)</div>\s*(?:<div class="hamesh|<hr|<div class="text-center|</div>)', page, re.S)
    body = m.group(1) if m else ""
    ham = re.search(r'<div class="hamesh[^"]*"[^>]*>(.*?)</div>', page, re.S)
    if ham:
        body += "\n[حاشية] " + ham.group(1)
    body = re.sub(r"<br\s*/?>|</p>", "\n", body)
    body = re.sub(r"<[^>]+>", "", body)
    return html.unescape(body).strip()


def main(lst, out):
    os.makedirs(out, exist_ok=True)
    for line in open(lst, encoding="utf-8"):
        p = line.split()
        if len(p) < 2:
            continue
        name, bid = p[0], p[1]
        first = get(f"https://shamela.ws/book/{bid}")
        title = re.search(r"<title>(.*?)</title>", first, re.S)
        last = max([int(x) for x in re.findall(rf"/book/{bid}/(\d+)", first)] or [1])
        p1 = get(f"https://shamela.ws/book/{bid}/1")
        last = max([last] + [int(x) for x in re.findall(rf"/book/{bid}/(\d+)", p1)])
        info = re.sub(r"<[^>]+>", " ", first)
        info = " ".join(html.unescape(info).split())
        with open(os.path.join(out, f"{name}.txt"), "w", encoding="utf-8") as f:
            f.write(f"# shamela {bid}: {title.group(1).strip() if title else ''}\n# pages: {last}\n")
            i = info.find("الكتاب")
            f.write("# card: " + info[max(0, i):i + 600] + "\n")
            for n in range(int(p[2]) if len(p) > 2 else 1, (int(p[3]) if len(p) > 3 else last) + 1):
                f.write(f"\n=== PAGE {n} ===\n{text_of(get(f'https://shamela.ws/book/{bid}/{n}'))}\n")
                time.sleep(0.4)
        print("done", name, bid, last)


if __name__ == "__main__":
    main(sys.argv[1], sys.argv[2])

"""Genera las páginas de soluciones de la UP04 (src/up04/ejercicios/solucion-N.md) y los zip de
descarga (src/public/descargas/up04/) a partir de los proyectos de soluciones/up04.

Uso, desde la raíz del repositorio: python3 soluciones/build_solutions_up04.py . [N ...]
Sin números genera las cuatro actividades; con números, solo esas (p. ej. «. 1 2» para publicar
las soluciones por partes).

Los .zip contienen la carpeta completa del proyecto de Android Studio, sin los archivos que genera
el propio IDE (.gradle, .idea, build, local.properties) ni copias comprimidas.
"""
import os, re, sys, zipfile

ROOT = sys.argv[1] if len(sys.argv) > 1 else "."
SOL = os.path.join(ROOT, "soluciones", "up04")
OUT = os.path.join(ROOT, "src", "up04", "ejercicios")
DL = os.path.join(ROOT, "src", "public", "descargas", "up04")
os.makedirs(DL, exist_ok=True)

# actividad: (título, proyecto)
ACTIVITIES = {
    1: ("Perfil personal", "ProfileTuNombre"),
    2: ("Conversor", "ConverterTuNombre"),
    3: ("Registro", "SignUpTuNombre"),
    4: ("Dragon Ball", "DragonBallTuNombre"),
}
SKIP_DIRS = {".gradle", ".idea", "build", ".kotlin", ".cxx"}
SKIP_FILES = {"local.properties", ".DS_Store"}
# Carpetas del paquete cuyo código se muestra en la página, en este orden
CODE_DIRS = ["model", "ui/screens", "ui/components"]

readme = open(os.path.join(SOL, "README.md"), encoding="utf-8").read()


def section(text, start_pat):
    """Contenido de una sección de nivel 2 del README (hasta el siguiente título de nivel 1-2)."""
    m = re.search(start_pat, text, re.M)
    if not m:
        return ""
    rest = text[m.end():]
    n = re.search(r"^#{1,2} ", rest, re.M)
    return (rest[:n.start()] if n else rest).strip()


common = section(readme, r"^## Decisiones comunes$")
structure = section(readme, r"^## Estructura$")
checks = section(readme, r"^## Comprobaciones para corregir.*$")


def checks_for(a):
    rows = [l for l in checks.splitlines() if re.match(r"^\| %d \|" % a, l)]
    if not rows:
        return ""
    table = ["| Prueba | Resultado esperado |", "|:---|:---|"]
    table += ["| " + " | ".join(c.strip() for c in r.strip("|").split("|")[1:]) + " |" for r in rows]
    return "\n".join(table)


def project_files(base):
    for r, ds, fs in os.walk(base):
        ds[:] = sorted(d for d in ds if d not in SKIP_DIRS)
        for f in sorted(fs):
            if f in SKIP_FILES or f.endswith(".zip"):
                continue
            yield os.path.join(r, f)


def zip_activity(a, project):
    name = f"soluciones-up04-actividad-{a}.zip"
    parent = os.path.join(SOL, f"actividad-{a}")
    with zipfile.ZipFile(os.path.join(DL, name), "w", zipfile.ZIP_DEFLATED) as z:
        for p in project_files(os.path.join(parent, project)):
            z.write(p, os.path.relpath(p, parent).replace(os.sep, "/"))
    return name


def block(path, lang, label):
    code = open(path, encoding="utf-8").read().replace("\r\n", "\n").rstrip("\n")
    return f"```{lang} [{label}]\n{code}\n```"


def gradle_lines(project_dir):
    """Líneas de Gradle que la solución añade a la plantilla (iconos y Coil)."""
    out = []
    for rel, lang in [("gradle/libs.versions.toml", "toml"), ("app/build.gradle.kts", "kotlin")]:
        lines = [l for l in open(os.path.join(project_dir, rel), encoding="utf-8").read().splitlines()
                 if re.search(r"icons|coil", l)]
        if lines:
            out.append(f"```{lang} [{rel}]\n" + "\n".join(l.strip() if lang == "toml" else l for l in lines) + "\n```")
    return out


ONLY = {int(n) for n in sys.argv[2:]}

for a, (title, project) in ACTIVITIES.items():
    if ONLY and a not in ONLY:
        continue
    zname = zip_activity(a, project)
    project_dir = os.path.join(SOL, f"actividad-{a}", project)
    app = os.path.join(project_dir, "app")
    main = os.path.join(app, "src", "main")
    java = os.path.join(main, "java")
    pkg_dir = next(r for r, _, fs in os.walk(java) if "MainActivity.kt" in fs)
    pkg = os.path.relpath(pkg_dir, java).replace(os.sep, ".")

    lines = [
        "---", "layout: doc", f"title: \"Solución Actividad {a} — {title}\"", "sidebar: true",
        "outline: [2, 3]", "aside: true", "---", "",
        "<script setup>", "import { withBase } from 'vitepress'", "</script>", "",
        f"# ✅ Solución Actividad {a} — {title}", "",
        f"Solución de referencia de la [Actividad {a}](./#actividad-{a}) del boletín. "
        "Hay muchas soluciones correctas: úsala para **comparar** con la tuya después de intentarlo, no para copiarla.", "",
        "::: tip-box Descarga",
        f"Proyecto completo: <a :href=\"withBase('/descargas/up04/{zname}')\" download>{zname}</a>. "
        f"Descomprímelo y, en Android Studio, elige **File → Open** y selecciona la carpeta `{project}`. "
        "Al sincronizar, Android Studio descarga Gradle; si tu versión es más reciente, acepta la "
        "actualización que propone el *AGP Upgrade Assistant*.",
        ":::", "",
        f"Paquete: `{pkg}` · SDK mínimo: API 28.", "",
    ]
    if a == 1:
        trees = re.findall(r"```txt\n.*?```", structure, re.S)
        lines += ["## Organización y decisiones comunes", "",
                  "Se aplican a las cuatro soluciones de la unidad. Todas organizan el código igual:", "",
                  trees[-1] if trees else "", "", common, ""]
    notes = section(readme, r"^## Actividad %d\b.*$" % a)
    lines += ["## Claves de la solución", "", notes, ""]
    table = checks_for(a)
    if table:
        lines += ["## Comprueba tu versión", "", table, ""]

    lines += ["## Código", ""]
    kt = [os.path.join(pkg_dir, "MainActivity.kt")]
    for sub in CODE_DIRS:
        d = os.path.join(pkg_dir, sub)
        if os.path.isdir(d):
            kt += [os.path.join(d, f) for f in sorted(os.listdir(d)) if f.endswith(".kt")]
    for path in kt:
        rel = os.path.relpath(path, pkg_dir).replace(os.sep, "/")
        lines += [f"### `{rel}`", "", block(path, "kotlin", rel), ""]
    if os.path.isdir(os.path.join(pkg_dir, "data")):
        lines += ["### `data/DragonBallCharacter.kt`", "",
                  "Es el archivo de partida del enunciado; solo cambia la primera línea:", "",
                  "```kotlin", f"package {pkg}.data", "```", ""]

    tests = [p for p in project_files(os.path.join(app, "src", "test")) if p.endswith(".kt")]
    if tests:
        lines += ["## Tests unitarios", "",
                  "La lógica del paquete `model` no depende de Android, así que se prueba con JUnit sin emulador: "
                  "clic derecho sobre la carpeta `test` → **Run 'Tests in ...'**.", ""]
        for path in tests:
            lines += [block(path, "kotlin", os.path.basename(path)), ""]

    lines += ["## Recursos", "", "::: code-group"]
    res = os.path.join(main, "res")
    for rel in ["values/strings.xml", "values/dimens.xml", "values/colors.xml"]:
        path = os.path.join(res, rel)
        if os.path.exists(path):
            lines.append(block(path, "xml", rel))
    lines += [":::", ""]

    extra = gradle_lines(project_dir)
    if a == 4:
        extra.insert(0, block(os.path.join(main, "AndroidManifest.xml"), "xml", "AndroidManifest.xml"))
    if extra:
        lines += ["## Gradle" + (" y manifiesto" if a == 4 else ""), "",
                  "Además de la plantilla *Empty Activity*, la solución necesita estas líneas:", "",
                  "::: code-group", *extra, ":::", ""]

    out = os.path.join(OUT, f"solucion-{a}.md")
    open(out, "w", encoding="utf-8", newline="\n").write("\n".join(lines).rstrip() + "\n")
    print("ok", out, zname)

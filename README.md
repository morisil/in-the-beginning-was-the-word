# in-the-beginning-was-the-word

An animated web page telling the story of what [Xemantic](https://xemantic.com) is building.

[<img alt="license" src="https://img.shields.io/github/license/xemantic/in-the-beginning-was-the-word?color=blue">](https://github.com/xemantic/in-the-beginning-was-the-word/blob/main/LICENSE)

[<img alt="GitHub Actions Workflow Status" src="https://img.shields.io/github/actions/workflow/status/xemantic/in-the-beginning-was-the-word/build-main.yml">](https://github.com/xemantic/in-the-beginning-was-the-word/actions/workflows/build-main.yml)
[<img alt="GitHub last commit" src="https://img.shields.io/github/last-commit/xemantic/in-the-beginning-was-the-word">](https://github.com/xemantic/in-the-beginning-was-the-word/commits/main/)
[<img alt="GitHub Created At" src="https://img.shields.io/github/created-at/xemantic/in-the-beginning-was-the-word">](https://github.com/xemantic/in-the-beginning-was-the-word/commits)
[<img alt="kotlin version" src="https://img.shields.io/badge/dynamic/toml?url=https%3A%2F%2Fraw.githubusercontent.com%2Fxemantic%2Fin-the-beginning-was-the-word%2Fmain%2Fgradle%2Flibs.versions.toml&query=versions.kotlin&label=kotlin">](https://kotlinlang.org/docs/releases.html)
[<img alt="discord users online" src="https://img.shields.io/discord/811561179280965673">](https://discord.gg/vQktqqN2Vn)
[![Bluesky](https://img.shields.io/badge/Bluesky-0285FF?logo=bluesky&logoColor=fff)](https://bsky.app/profile/xemantic.com)

## Why?

Explaining what Xemantic is building takes more than a slide deck.
This project is the source of a video / presentation,
authored as a self-contained, dynamically generated web page —
an animation which unfolds the story in the browser,
and can be screen-recorded to produce the final video.

The whole animation is written in Kotlin,
compiled to JavaScript,
and rendered into a single HTML page.
There is no runtime dependency on any web framework,
and no build artifact to publish anywhere —
the deliverable is the page itself.

## Running

To open the animation in a browser with live reload on every source change:

```shell
./gradlew jsBrowserDevelopmentRun --continuous
```

To produce the distributable page in `build/dist/js/productionExecutable`:

```shell
./gradlew build
```

The [index.html](src/jsMain/resources/index.html) lives in `src/jsMain/resources`,
so it is copied into the distribution next to the generated bundle.

## Development

See [DEVELOPMENT.md](DEVELOPMENT.md) for maintenance notes —
updating the gradle wrapper and the project dependencies.

## Documentation conventions

All the Markdown files in this project are authored with
[semantic line breaks](https://sembr.org/).
Each sentence starts on its own line,
and long sentences may be split further at clause boundaries.
This keeps `git diff` and code review focused on the sentence that actually changed,
instead of on a whole reflowed paragraph.

There is no maximum line length,
and paragraphs are never hard-wrapped to a fixed column.
Line length is a rendering concern,
so it is left to the editor.

### Markdown soft wrapping in the IDE

**IntelliJ IDEA**:
`Settings` → `Editor` → `General` → `Soft Wraps`,
enable `Soft-wrap these files` and make sure the mask contains `*.md`
(the default mask already does).
To toggle it for the file at hand only,
use `View` → `Active Editor` → `Soft-Wrap`.

**VS Code**:
add the following to your `settings.json`:

```json
{
  "[markdown]": {
    "editor.wordWrap": "on"
  }
}
```

Alternatively toggle it for the current file with `Alt`+`Z` (`Option`+`Z` on macOS).

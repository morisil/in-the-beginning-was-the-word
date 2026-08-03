# Development

Maintenance notes for working on this project itself.
From time to time, it is worth to update the build tooling and dependencies.

## Update gradlew wrapper

```shell
./gradlew wrapper --gradle-version latest --distribution-type bin
```

## Update all the dependencies to the latest versions

All the gradle dependencies are managed by the
[libs.versions.toml](gradle/libs.versions.toml) file in the `gradle` dir.

To resolve the latest versions,
and apply them automatically to [libs.versions.toml](gradle/libs.versions.toml),
run the [version-catalog-update](https://github.com/littlerobots/version-catalog-update-plugin) plugin:

```shell
./gradlew versionCatalogUpdate
```

To review and pick the updates one by one instead of applying them all,
use the interactive mode:

```shell
./gradlew versionCatalogUpdate --interactive
```

then apply the staged changes with:

```shell
./gradlew versionCatalogApplyUpdates
```

> [!NOTE]
> The plugin is configured in [build.gradle.kts](build.gradle.kts)
> to preserve the manual ordering of `libs.versions.toml` (`sortByKey = false`),
> and to keep the `kotlinTarget` version constant,
> which has no `version.ref` and would otherwise be removed as unused.

## Update the yarn lock file

The npm dependencies of the Kotlin/JS toolchain are pinned in
[kotlin-js-store/yarn.lock](kotlin-js-store/yarn.lock).
When the Kotlin version changes, the build fails with
`Lock file was changed. Run the kotlinUpgradeYarnLock task to actualize lock file`.
Regenerate and commit it with:

```shell
./gradlew kotlinUpgradeYarnLock
```
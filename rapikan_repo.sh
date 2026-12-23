#!/bin/bash
# Jalankan di dalam folder hasil clone/repo:  bash rapikan_repo.sh
set -e
[ -d "modul 1" ] || { echo "Folder 'modul 1' tidak ada. Jalankan di folder repo."; exit 1; }
for n in 1 2 3 4 5 6 7 8; do
  d="modul-0$n"
  mv "modul $n" "$d"
  mkdir -p "$d/screenshots"
  find "$d" -maxdepth 1 -name '*.png' -exec mv {} "$d/screenshots/" \;
done
rm -rf modul-0*/modul*/build modul-08/server_modul8/node_modules

for n in 3 4 5 6 7 8; do
  d="modul-0$n"
  mkdir -p "$d/gradle/wrapper"
  echo 'distributionUrl=https\://services.gradle.org/distributions/gradle-8.9-bin.zip' > "$d/gradle/wrapper/gradle-wrapper.properties"
  printf 'android.useAndroidX=true\norg.gradle.jvmargs=-Xmx2048m\n' > "$d/gradle.properties"
  cat > "$d/build.gradle" <<'G'
plugins {
    id 'com.android.application' version '8.7.3' apply false
    id 'org.jetbrains.kotlin.android' version '2.0.21' apply false
}
subprojects {
    pluginManager.withPlugin('com.android.application') {
        dependencies {
            implementation platform('org.jetbrains.kotlin:kotlin-bom:1.8.22')
        }
    }
}
G
  {
    echo "pluginManagement { repositories { google(); mavenCentral(); gradlePluginPortal() } }"
    echo "dependencyResolutionManagement { repositories { google(); mavenCentral() } }"
    for m in "$d"/modul*/; do echo "include ':$(basename "$m")'"; done
  } > "$d/settings.gradle"
done

sed -i -E 's#\./modul[ -]0?([1-8])/#./modul-0\1/#g' README.md
printf 'build/\n.gradle/\n.idea/\nlocal.properties\nnode_modules/\n' > .gitignore
git rm -r -q --cached .
git add .
git commit -q -m "Rapikan struktur folder"
git push
echo "Selesai"

# Astroforge

Minecraft **1.21.1 / NeoForge** の「読み込み専用（中身なし）」mod です。
ブロック・アイテム・イベント・コンフィグは一切登録せず、ゲーム起動時に mod として認識されるだけの最小構成です。

## 仕様

| 項目 | 値 |
| --- | --- |
| Minecraft | 1.21.1 |
| NeoForge | 21.1.235 (`neo_version`) |
| Java | 21 |
| Mod ID | `astroforge` |
| ビルド | Gradle Wrapper 9.2.1 + NeoGradle 7.1.38 |

## ビルド（ローカル）

```bash
./gradlew build
```

出力: `build/libs/astroforge-1.0.0.jar`

## リリース（GitHub Actions + GitHub CLI）

`.github/workflows/build-release.yml` が `push` / `v*` タグ / 手動実行（`workflow_dispatch`）で以下を行います：

1. JDK 21 + Gradle で JAR をビルド
2. `gh` CLI (`gh release create` / `gh release upload`) で GitHub Release を作成し、JAR を添付

タグを押した場合はそのタグ名がリリース名になります：

```bash
git tag v1.0.0
git push origin v1.0.0
```

手動実行や通常のブランチ push では `v<mod_version>-<run_number>` のタグが自動生成されます。

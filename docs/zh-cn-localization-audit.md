# Simplified Chinese localization audit

Run `python3 scripts/audit_zh_cn.py` from the repository root. The CI artifact
`zh-cn-translation-audit` contains an inventory of unmatched literal `tr()`
keys and interpolated call sites. It checks dictionary duplicate keys and the
Android XML resource key sets. Use `--strict` for a stricter check of literal
keys after intentional English/protocol strings have been reviewed.

This lexical check does not establish full translation coverage: it does not
parse Kotlin ASTs, evaluate interpolation or templates, identify every
hard-coded label, or verify screenshots, layout, or model-generated content.
English fallback is intentional for missing translations and for API identifiers,
model IDs, protocol text, and user-provided values.

Chinese speech input uses the installed recognition service; Chinese spoken
alarm approval remains unavailable. Manual alarm confirmation is retained.

Release verification: run the Gradle CI (unit tests, debug and release lint,
debug APK build), install on a Chinese-language Android device, and visit each
screen, including permission and destructive-action confirmation screens.

# Cimeri

Mobilna aplikacija za organizaciju zajedničkog stanovanja: raspored kućanskih poslova, zajednička kupnja, troškovi i izračun međusobnih dugovanja, sinkronizirano između svih cimera u stvarnom vremenu.

## Tehnologije

- Kotlin, Jetpack Compose, Material 3
- Firebase Authentication i Cloud Firestore (spajaju se u sljedećem koraku)
- minSdk 26, targetSdk 35

## Pokretanje

1. Otvori mapu projekta u Android Studiju (File › Open).
2. Pričekaj da Gradle sinkronizira projekt.
3. Pokreni konfiguraciju `app` na emulatoru ili uređaju.

Testovi: `./gradlew testDebugUnitTest`

## Struktura

```
app/src/main/java/hr/cimeri/app/
├── MainActivity.kt          ulazna točka, edge-to-edge, tema
└── ui/
    ├── theme/               boje, tipografija i oblici iz dizajn-sustava
    └── auth/                ekran Prijava / Registracija (UI, ViewModel, validacija)
```

## Dizajn

- Svijetla tema: topla lanena podloga, kadulja zelena kao primarna boja, marelica za glavne akcije.
- Tamna tema: maslinasta, prati postavku sustava.
- Fontovi: DM Serif Display (naslovi, iznosi) i Manrope (tekst). Oba su pod licencom SIL Open Font License 1.1.

## Napredak

- [x] Ekran Prijava / Registracija (UI, validacija, animacije, svijetla i tamna tema)
- [ ] Firebase Authentication
- [ ] Kreiranje stana i pozivni kod
- [ ] Početna, Poslovi, Kupnja, Troškovi, Saldo, Stan

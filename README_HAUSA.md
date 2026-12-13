# Phone Repair Assistant

Samfurin app na Android mai harsuna biyu: Hausa da Turanci.

## Abin da yake yi
- Jagorar aminci ga wayar da aka manta PIN.
- Hanyar hukuma ta dawo da Google Account.
- Jerin binciken matsalolin waya.
- Hanyar tuntuɓar Carlcare.
- Ba ya fasa PIN, satar asusu, ko kewaye Google Factory Reset Protection (FRP).

## Muhimmi
Wannan shi ne samfurin farko na source code; ba APK da aka riga aka gina ba ne. Kada a yi Factory Reset ko flashing idan ana son kiyaye bayanai.

## Gina APK
Ana buƙatar Android SDK, JDK 17, da Gradle 8.9 da ya dace da Android Gradle Plugin 8.7.3.
Daga babban fayil ɗin aikin:
`gradle assembleDebug`

Idan ginin ya yi nasara, APK zai kasance a:
`app/build/outputs/apk/debug/app-debug.apk`

Lura: wasu yanayin Termux/Android na iya buƙatar gyaran SDK ko Gradle kafin gini.

# Module Graph

```mermaid
%%{
  init: {
    'theme': 'neutral'
  }
}%%

graph LR
  subgraph :app
    :app:di["di"]
  end
  subgraph :core
    :core:network["network"]
    :core:ui["ui"]
    :core:common["common"]
  end
  subgraph :features:detail
    :features:detail:impl["impl"]
    :features:detail:api["api"]
  end
  subgraph :features:home
    :features:home:impl["impl"]
    :features:home:api["api"]
  end
  :features:home:impl --> :core:network
  :features:home:impl --> :features:home:api
  :features:home:impl --> :core:ui
  :features:home:impl --> :core:common
  :features:detail:impl --> :core:network
  :features:detail:impl --> :features:detail:api
  :features:detail:impl --> :core:ui
  :features:detail:impl --> :core:common
  :core:network --> :core:common
  :core:ui --> :core:common
  :androidApp --> :app:di
  :androidApp --> :features:home:api
  :androidApp --> :features:detail:api
  :androidApp --> :core:ui
  :androidApp --> :core:common
  :androidApp --> :core:network
  :app:di --> :features:home:impl
  :app:di --> :features:detail:impl
  :app:di --> :core:network
```
### Build and Run Android Application

To build and run the development version of the Android app, use the run configuration from the run widget
in your IDE’s toolbar or build it directly from the terminal:
- on macOS/Linux
  ```shell
  ./gradlew :composeApp:assembleDebug
  ```
- on Windows
  ```shell
  .\gradlew.bat :composeApp:assembleDebug
  ```

### Build and Run iOS Application

To build and run the development version of the iOS app, use the run configuration from the run widget
in your IDE’s toolbar or open the [/iosApp](./iosApp) directory in Xcode and run it from there.

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)…
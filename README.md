# CDI勉強会 TIPS04 Dependentスコープのインスタンスがメモリ解放されない （SpringFrameworkで似たようなアプリケーションを作るとどうなるかを確認）  

## セットアップ

1. git cloneする。

```
git clone https://github.com/jjugnsjeecditips202602/febtips04springaware.git
```

2. ビルドと起動

```
cd febtips04springaware
mvn spring-boot:run
```



標準出力に次のような文言が表示されることを確認

```
[INFO] Attaching agents: []
16:08:22,549 |-INFO in ch.qos.logback.classic.LoggerContext[default] - This is logback-classic version 1.5.24
16:08:22,549 |-INFO in ch.qos.logback.classic.LoggerContext[default] - This is logback-core version 1.5.25
16:08:22,549 |-WARN in ch.qos.logback.classic.LoggerContext[default] - Versions of logback-core and logback-classic are different!
16:08:22,549 |-INFO in ch.qos.logback.classic.util.ContextInitializer@25b485ba - Here is a list of configurators discovered as a service, by rank:
16:08:22,549 |-INFO in ch.qos.logback.classic.util.ContextInitializer@25b485ba -   org.springframework.boot.logging.logback.RootLogLevelConfigurator
16:08:22,549 |-INFO in ch.qos.logback.classic.util.ContextInitializer@25b485ba - They will be invoked in order until ExecutionStatus.DO_NOT_INVOKE_NEXT_IF_ANY is returned.
16:08:22,549 |-INFO in ch.qos.logback.classic.util.ContextInitializer@25b485ba - Constructed configurator of type class org.springframework.boot.logging.logback.RootLogLevelConfigurator
16:08:22,553 |-INFO in ch.qos.logback.classic.util.ContextInitializer@25b485ba - org.springframework.boot.logging.logback.RootLogLevelConfigurator.configure() call lasted 0 milliseconds. ExecutionStatus=INVOKE_NEXT_IF_ANY
16:08:22,553 |-INFO in ch.qos.logback.classic.util.ContextInitializer@25b485ba - Trying to configure with ch.qos.logback.classic.util.DefaultJoranConfigurator
16:08:22,553 |-INFO in ch.qos.logback.classic.util.ContextInitializer@25b485ba - Constructed configurator of type class ch.qos.logback.classic.util.DefaultJoranConfigurator
16:08:22,553 |-INFO in ch.qos.logback.classic.LoggerContext[default] - Could NOT find resource [logback-test.xml]
16:08:22,566 |-INFO in ch.qos.logback.classic.LoggerContext[default] - Found resource [logback.xml] at [file:/C:/gitjjug/febtips04springaware/target/classes/logback.xml]
16:08:22,644 |-INFO in ch.qos.logback.classic.model.processor.ConfigurationModelHandlerFull - Main configuration file URL: file:/C:/gitjjug/febtips04springaware/target/classes/logback.xml
16:08:22,644 |-INFO in ch.qos.logback.classic.model.processor.ConfigurationModelHandlerFull - FileWatchList= {C:\gitjjug\febtips04springaware\target\classes\logback.xml}
16:08:22,644 |-INFO in ch.qos.logback.classic.model.processor.ConfigurationModelHandlerFull - URLWatchList= {}
16:08:22,660 |-WARN in ch.qos.logback.core.model.processor.AppenderModelHandler - Appender named [STDOUT] not referenced. Skipping further processing.
16:08:22,660 |-INFO in ch.qos.logback.core.model.processor.DefaultProcessor@2b546384 - End of configuration.
16:08:22,660 |-INFO in ch.qos.logback.classic.joran.JoranConfigurator@5d740a0f - Registering current configuration as safe fallback point
16:08:22,660 |-INFO in ch.qos.logback.classic.util.ContextInitializer@25b485ba - ch.qos.logback.classic.util.DefaultJoranConfigurator.configure() call lasted 107 milliseconds. ExecutionStatus=DO_NOT_INVOKE_NEXT_IF_ANY

16:08:22,961 |-WARN in ch.qos.logback.core.model.processor.AppenderModelHandler - Appender named [STDOUT] not referenced. Skipping further processing.

  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/

 :: Spring Boot ::                (v4.0.2)

16:08:23,035 |-WARN in Logger[io.github.futokiyo.febtips04springaware.Febtips04springawareApplication] - No appenders present in context [default] for logger [io.github.futokiyo.febtips04springaware.Febtips04springawareApplication].
```


## 動作確認

ブラウザのURLに、
```
http://localhost:8080/rest4springaware/rqst
```
と打ち込み、「RequestScope Object (ctx.getBean(RqstSampleForDynamicLookup.class))」で始まる内容が表示されることを確認。

20回リロードして、OutOfMemoryが起きないことを確認


次に、ブラウザのURLに、
```
http://localhost:8080/rest4springaware/prttyp
```

と打ち込み、「Prototype Object (ctx.getBean(Sample.class))」で始まる内容が表示されることを確認。

20回リロードして、OutOfMemoryが起きないことを確認


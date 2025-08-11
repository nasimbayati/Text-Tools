# text-tools

Beginner Java CLI string utilities (no frameworks). Commands:
- `reverse` – reverse the input text
- `upper` – convert to uppercase
- `lower` – convert to lowercase
- `count` – report words, total chars, and non-space chars

## Build
```bat
build.bat
```
## Run
```bat
java -cp bin src.App reverse "Hello world"
java -cp bin src.App upper "Hello world"
java -cp bin src.App lower "Hello WORLD"
java -cp bin src.App count "Hello brave new world"
```

## Jar (optional)
```bat
jar cfe text-tools.jar src.App -C bin .
java -jar text-tools.jar reverse "Hello"
```

## Academic Honesty

This repository is a sanitized, original portfolio sample inspired by coursework.
Do not submit it as a solution for any class assignment.

## License

MIT
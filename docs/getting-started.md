# getting started

## what you need

- minecraft java edition, opened at least once on 26.4.1
- a text editor

you don't need to install java. minecraft comes with the right one and the loader uses that.

## install it

on windows:

1. get `daggry-installer.exe` from the [releases](https://github.com/graypfroot/daggry-loader/releases/latest)
2. close the minecraft launcher, open the installer and press install
3. open the launcher, pick daggry and play

it makes its own installation with its own folder, `.minecraft/daggry`, so your normal worlds stay out of it. your other installations aren't changed. the remove button takes it out again and leaves your worlds and mods where they are.

windows might warn you about the installer because it isn't signed.

on mac and linux, [do it by hand](#install-it-by-hand).

want your fabric mods too? use [dagbric](https://github.com/graypfroot/dagbric) instead.

## your first mod

open the `mods` folder in your game directory. with the installer that's `.minecraft/daggry/mods`. put a file called `Hello.java` in it:

```java
import daggry.api.*;

@Mod("hello")
class Hello {
    void load(Game game) {
        game.command("hello", e -> e.tell("hi " + e.player().name()));
    }
}
```

start the game, open a world, type `/hello`. the first start with new mods takes a bit longer because they have to be compiled. after that the loader keeps the result.

now leave the game running, change `hi` to something else and save the file. after about a second the chat says `hello reloaded` and `/hello` says the new thing. see [live reload](live-reload.md).

## what the parts mean

| | |
|-|-|
| `import daggry.api.*;` | gives you everything in the api |
| `@Mod("hello")` | the mod id. only `a-z`, `0-9`, `-` and `_` |
| `class Hello` | call it what you want. if you write `public class`, java wants the file to have the same name |
| `void load(Game game)` | runs once, before minecraft starts. set everything up in here |
| `e -> e.tell("hi")` | code for later, here for when someone types the command. `e` knows who it was and what happened. more than one line goes in `{ }` |

**pick an id and keep it.** items, blocks and saved data all belong to it. change the id and worlds that used the old one lose those things.

most of the code on the other pages leaves out the class and only shows what goes inside `load`. copy it in below what's there, and leave out lines you already have, like `Item ruby = ...`.

items, blocks, recipes, commands and keys can only be made inside `load`. the code you pass to things like `onUse` runs later, when it actually happens.

minecraft isn't running yet during `load`, so there's no world and no player there.

## where files go

```
your game directory
  mods
    Hello.java
    RubyMod.java
    ruby                  pictures and sounds for the mod with the id "ruby"
      ruby.png
      ruby_block.png
      ding.ogg
    ruby.txt              its settings, if it has any
  .daggry                 compiled mods, the loader makes this
  saves
    New World
      daggry              data your mods saved
        ruby.json
      daggry.txt          which mod items and blocks there were last time
```

the picture folder has the name of the mod id, not the file name. you can delete `.daggry` whenever the game is closed, it gets made again. leave the stuff in `saves` alone.

only files directly in `mods` are loaded, not ones in folders inside it. to turn a mod off, move it out or rename it to `Hello.java.off`.

## more than one class

a mod is one file, but you can put as many classes in it as you like. two classes with `@Mod` in one file are two mods.

## autocomplete in your editor

the loader doesn't care what you write mods in, notepad works. for autocomplete, give your editor `daggry-api.jar` from the [releases](https://github.com/graypfroot/daggry-loader/releases/latest):

- **intellij**: file, project structure, libraries, add the jar
- **vs code** with the java extension: open the `mods` folder and put this in its settings:

```json
{
  "java.project.referencedLibraries": ["C:\\daggry\\daggry-api.jar"]
}
```

## install it by hand

get `daggry-loader.jar` from the [releases](https://github.com/graypfroot/daggry-loader/releases/latest) first.

1. open the minecraft launcher, go to installations and make a new one
2. pick version 26.4.1
3. set the game directory to a new empty folder. that keeps your normal worlds away from mods you're still testing
4. open more options and find jvm arguments
5. put this at the start, with your own path, and leave a space before whatever was there:

```
-javaagent:C:\daggry\daggry-loader.jar
```

if the path has spaces in it, put quotes around the whole thing: `"-javaagent:C:\my stuff\daggry-loader.jar"`. a path without spaces is less trouble.

to get rid of it, delete that bit again. nothing in minecraft itself gets changed.

## build it yourself

only if you want to. the [releases](https://github.com/graypfroot/daggry-loader/releases/latest) have everything ready.

get both repos next to each other and build it:

```
git clone https://github.com/graypfroot/daggry-api
git clone https://github.com/graypfroot/daggry-loader
cd daggry-loader
java Build.java
```

this one needs java 25. on windows the one minecraft downloaded is usually here:

```
C:\Program Files (x86)\Minecraft Launcher\runtime\java-runtime-epsilon\windows-x64\java-runtime-epsilon\bin\java.exe
```

you get these in `daggry-loader/build`:

| file | what it's for |
|-|-|
| `daggry-loader.jar` | the loader, this is the one minecraft needs |
| `daggry-installer.exe` | the installer, only when you build on windows |
| `daggry-api.jar` | only for your editor, so it can autocomplete |

if your minecraft folder isn't in the normal place, add it: `java Build.java D:\games\.minecraft`

## next

[items](items.md) and [blocks](blocks.md) if you want to add things, [commands](commands.md) if you want to do things. or start with one of the [examples](README.md#examples) and change it.

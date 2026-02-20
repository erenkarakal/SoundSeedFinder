# SoundSeedFinder
Sound Seed Finder is a dump of all sounds in Minecraft, mapped to their seeds.

## The Problem
When you play the `entity.cow.ambient` sound, the game picks 1 of 4 random ambient sounds. To always get the same sound, Mojang added a seed field to the sound packet.
However, you would usually try random seeds until you get the sound you want.

## Example Usage
1. Open the [output.json](https://github.com/erenkarakal/SoundSeedFinder/blob/master/output.json) file and find the sound you want to play. <img width="815" height="644" alt="{6BA1F6E5-1BD0-47F8-BDE4-9ED2FFFB04CF}" src="https://github.com/user-attachments/assets/1ea00b9e-76c4-4f08-b940-ee23d255665a" />
2. To play the `ambient/nether/nether_wastes/addition8` sound, you would play `ambient.nether_wastes.additions` with seed `12288`

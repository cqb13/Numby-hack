<div align="center">
  <img src="https://raw.githubusercontent.com/cqb13/Numby-hack/main/src/main/resources/assets/numby-hack/textures/icon.png" alt="logo" width="20%"/>
  <h1>Numby Hack</h1>
  <p>A Meteor addon focused on adding utility modules and giving users more customization options. Made in honor of Number81.</p>

<a href="https://www.meteoraddons.com/?addon=cqb13%2FNumby-hack"><img src="https://img.shields.io/badge/Verified-Yes!-green" alt="Verified"></a>
<img src="https://img.shields.io/badge/Minecraft%20Version-26.4.1-green" alt="Minecraft Version">
<img src="https://img.shields.io/github/downloads/cqb13/Numby-hack/total?color=green">
<img src="https://img.shields.io/github/languages/code-size/cqb13/Numby-hack?color=green" alt="Code Size">

<p>Join for support<p>
<a href="https://discord.gg/TtmQs7BzPJ"><img src="https://invidget.switchblade.xyz/TtmQs7BzPJ"></a>

[Find more cool addons here](https://meteoraddons.com/)

</div>

<hr />

# How to use

- Download the latest [release](/../../releases) of this mod from the releases tab.
- Put it in your `.minecraft/mods` folder where you have installed Meteor.

_Note: Meteor Client is required for this addon_

# Modules

## General

<pre>
Auto Log Plus                 || Automatically disconnects you when a specific condition is met
Better Place                  || Allows you to place blocks in weird ways
Bayblade                      || People see you spin
Carpet Place                  || Helps with manual carpet placing for spawn proofing and mapart
Bonemeal Aura                 || Automatically bonemeal crops around the player
Bundle Copy                   || Automatically copies maps in bundles
Chat Encryption               || Encrypts messages using a user-provided key
Chunk Borders                 || Customizable chunk border rendering
Condition Toggle              || Toggles modules based on conditions
Confetti                      || Changes the color of totem pop particles
Mapart Selector               || Middle-click maps in item frames to select them, then use the .export-selected-map/s commands
Map Art Tracker               || Track and highlights map arts
No Strip                      || Prevents you from stripping logs
Number81                      || Counts to 81 in chat
Numby Chat                    || Improves your chat experience in various ways
NumbyRPC                      || Displays Numby Hack as your presence on Discord
Packet Delay                  || Allows you to delay the packets you send to a server
Ride Stats                    || Nametag with information about rideable entities
Safe Fire                     || Does not allow you to walk into fire sources
Safety Net                    || Places a block under you if your reach a set Y level
Shield Swap                   || Automatically swaps a shield into your offhand
Sculk Range ESP               || Draws a range indicator around the activation range of sculk sensors
Sign Text ESP                 || Shows you the text on signs from far away
Spawner ESP                   || Shows spawners of different mobs in different colors
Egap Finder                   || Searches for Egaps in single players and saves their location
TNT Fuse Esp                  || Shows the fuse time of lit tnt
Wurst Glide                   || Allows you to glide
</pre>
<h2>HUD:</h2>
<pre>
81                            || Number81 On Top!
Item Counter                  || Counts specific items from your inventory
Lava Warning                  || Warns you when there is lava under you
Kills                         || Shows the amount of player kills
Deaths                        || Shows the amount of deaths
KDR                           || Shows kill death ratio
High Score                    || Shows high score
Kill Streak                   || Shows your kill streak
Text Radar                    || Shows you the names of players in your render distance along with their stats
Server Brand                  || Shows the server brand
</pre>

## Commands

<pre>
.clear                        || Clears your chat
.coord-convert                || Converts coordinates to opposite dimensions (ow/end <-> nether)
.export-selected-map          || Exports and links maps selected via the Mapart Selector module
.export-selected-maps         || Exports each map selected via the Mapart Selector module individually
.export-map                   || Exports the map held in your hand
.export-inventory-maps        || Exports all maps in your inventory
.item-counts                  || Gives you the number of stacks and leftover blocks given a number of blocks
.export-linked-inventory-maps || Exports connected maps in your inventory
</pre>

## Features

<pre>
player particle               || Renders particles around specific players
Game Settings Tab             || Allows you to change some game settings
GUI Plus Theme                || Grid based meteor theme
</pre>

## GUI Plus Showcase

<img width="1710" height="1107" alt="Screenshot 2026-08-29 at 1 37 39 PM" src="https://github.com/user-attachments/assets/84e8899c-f12b-4fb8-aa6d-54286ae2706e" />

## Mapart Exporter Usage

Maps are saved to the `saved_maps` directory in the `.minecraft` folder

### Map Exporter Module

Exports all the maps you have selected as either a single image or a set of individual images

1. Turn on the `Mapart Selector` module
2. Middle click the maps you want to export
    - _To select a large amount of maps at once, select the top corner of the map then select the bottom corner while holding shift_
    - _Note: If exporting connected maps only select maps part of the mapart_
3. Export
    - If you are exporting 1x1 mapart run the `.export-selected-maps` command
    - If you are exporting mapart with larger dimensions run the `.export-selected-map [map-name]` command

### Inventory Map Export

Exports all the maps in your inventory as a set of individual images

1. Run the `.export-inventory-maps` command

### Linked Inventory Map Export

Exports maps in your inventory as a single image

1. Arrange maps in your inventory so that the top left corner of the mapart is in the top left corner of your inventory
2. Run the `.export-linked-inventory-maps` command

### Hand Map Export

Exports the map held in your hand

1. Run the `.export-hand` command

### Showcase

Selection:

<img width="3420" height="2138" alt="image" src="https://github.com/user-attachments/assets/354fcb68-0652-492d-b951-790db7bb61f3" />

Export Result:

<img width="640" height="512" alt="ruins" src="https://github.com/user-attachments/assets/03830012-b479-4454-a717-594be138c661" />

_Note: Not all the code was written by me_

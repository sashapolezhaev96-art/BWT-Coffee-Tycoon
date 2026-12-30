# BWT COFFEE TYCOON - Coffee City starter district
# Run: /function bwtcoffee:coffee_city
# Builds a compact town block around the command execution position.

# Clear the full 65x65 city footprint in safe /fill-sized vertical slices.
# Each clear command stays below Minecraft's 32768-block fill limit.
fill ~-32 ~1 ~-32 ~32 ~7 ~32 air
fill ~-32 ~8 ~-32 ~32 ~14 ~32 air
fill ~-32 ~15 ~-32 ~32 ~21 ~32 air
fill ~-32 ~22 ~-32 ~32 ~28 ~32 air
fill ~-32 ~29 ~-32 ~32 ~35 ~32 air
fill ~-32 ~-1 ~-32 ~32 ~-1 ~32 stone_bricks
fill ~-32 ~ ~-32 ~32 ~ ~32 smooth_stone

# Main roads and sidewalks
fill ~-32 ~ ~-5 ~32 ~ ~5 gray_concrete
fill ~-32 ~ ~-7 ~32 ~ ~-6 stone_bricks
fill ~-32 ~ ~6 ~32 ~ ~7 stone_bricks
fill ~-5 ~ ~-32 ~5 ~ ~32 gray_concrete
fill ~-7 ~ ~-32 ~-6 ~ ~32 stone_bricks
fill ~6 ~ ~-32 ~7 ~ ~32 stone_bricks
fill ~-32 ~ ~-1 ~32 ~ ~1 white_concrete
fill ~-1 ~ ~-32 ~1 ~ ~32 white_concrete

# Central BWT plaza
fill ~-4 ~ ~-4 ~4 ~ ~4 smooth_quartz
fill ~-3 ~1 ~-3 ~3 ~1 ~3 polished_andesite
fill ~-2 ~1 ~-2 ~2 ~1 ~2 water
setblock ~ ~1 ~ sea_lantern
fill ~-4 ~1 ~-4 ~-4 ~3 ~-4 oak_leaves
fill ~4 ~1 ~-4 ~4 ~3 ~-4 oak_leaves
fill ~-4 ~1 ~4 ~-4 ~3 ~4 oak_leaves
fill ~4 ~1 ~4 ~4 ~3 ~4 oak_leaves

# BWT flagship coffee shop - northwest block
fill ~-25 ~ ~-25 ~-11 ~ ~-11 smooth_quartz
fill ~-25 ~1 ~-25 ~-11 ~7 ~-11 white_concrete hollow
fill ~-25 ~1 ~-25 ~-11 ~7 ~-25 dark_oak_planks
fill ~-25 ~1 ~-11 ~-11 ~7 ~-11 dark_oak_planks
fill ~-25 ~1 ~-25 ~-25 ~7 ~-11 dark_oak_planks
fill ~-11 ~1 ~-25 ~-11 ~7 ~-11 dark_oak_planks
fill ~-24 ~2 ~-24 ~-12 ~5 ~-24 glass
fill ~-18 ~1 ~-25 ~-18 ~4 ~-25 air
fill ~-18 ~1 ~-25 ~-18 ~3 ~-25 glass
fill ~-20 ~8 ~-23 ~-16 ~8 ~-13 blackstone
fill ~-20 ~9 ~-23 ~-16 ~9 ~-13 smooth_quartz
setblock ~-18 ~9 ~-18 sea_lantern

# Coffee House competitor - northeast block
fill ~11 ~ ~-25 ~25 ~ ~-11 smooth_quartz
fill ~11 ~1 ~-25 ~25 ~6 ~-11 white_concrete hollow
fill ~11 ~1 ~-25 ~25 ~6 ~-25 spruce_planks
fill ~11 ~1 ~-11 ~25 ~6 ~-11 spruce_planks
fill ~11 ~1 ~-25 ~11 ~6 ~-11 spruce_planks
fill ~25 ~1 ~-25 ~25 ~6 ~-11 spruce_planks
fill ~13 ~2 ~-24 ~23 ~4 ~-24 glass
fill ~17 ~1 ~-25 ~19 ~3 ~-25 glass
fill ~14 ~7 ~-22 ~22 ~7 ~-14 red_concrete

# BLACK BEAN - southwest block
fill ~-25 ~ ~11 ~-11 ~ ~25 smooth_quartz
fill ~-25 ~1 ~11 ~-11 ~7 ~25 gray_concrete hollow
fill ~-25 ~1 ~11 ~-11 ~7 ~11 black_concrete
fill ~-25 ~1 ~25 ~-11 ~7 ~25 black_concrete
fill ~-25 ~1 ~11 ~-25 ~7 ~25 black_concrete
fill ~-11 ~1 ~11 ~-11 ~7 ~25 black_concrete
fill ~-24 ~2 ~12 ~-12 ~5 ~12 tinted_glass
fill ~-20 ~8 ~14 ~-16 ~8 ~22 black_concrete

# DARK ROAST - southeast block
fill ~11 ~ ~11 ~25 ~ ~25 smooth_quartz
fill ~11 ~1 ~11 ~25 ~6 ~25 white_concrete hollow
fill ~11 ~1 ~11 ~25 ~6 ~11 brown_concrete
fill ~11 ~1 ~25 ~25 ~6 ~25 brown_concrete
fill ~11 ~1 ~11 ~11 ~6 ~25 brown_concrete
fill ~25 ~1 ~11 ~25 ~6 ~25 brown_concrete
fill ~13 ~2 ~12 ~23 ~4 ~12 glass
fill ~16 ~7 ~14 ~20 ~7 ~22 copper_block

# Park and trees along the outer edge
fill ~-30 ~ ~-30 ~-26 ~ ~-26 grass_block
fill ~26 ~ ~26 ~30 ~ ~30 grass_block
fill ~-30 ~ ~26 ~-26 ~ ~30 grass_block
fill ~26 ~ ~-30 ~30 ~ ~-26 grass_block
fill ~-29 ~1 ~-29 ~-29 ~4 ~-29 oak_leaves
fill ~29 ~1 ~29 ~29 ~4 ~29 oak_leaves
fill ~-29 ~1 ~29 ~-29 ~4 ~29 oak_leaves
fill ~29 ~1 ~-29 ~29 ~4 ~-29 oak_leaves
setblock ~-29 ~ ~-29 oak_log
setblock ~29 ~ ~29 oak_log
setblock ~-29 ~ ~29 oak_log
setblock ~29 ~ ~-29 oak_log

# Street lamps
setblock ~-9 ~1 ~-9 iron_bars
setblock ~-9 ~2 ~-9 sea_lantern
setblock ~9 ~1 ~-9 iron_bars
setblock ~9 ~2 ~-9 sea_lantern
setblock ~-9 ~1 ~9 iron_bars
setblock ~-9 ~2 ~9 sea_lantern
setblock ~9 ~1 ~9 iron_bars
setblock ~9 ~2 ~9 sea_lantern

# Welcome marker
setblock ~ ~2 ~-8 polished_blackstone_wall
setblock ~ ~3 ~-8 lantern
tellraw @a {"text":"BWT COFFEE | Добро пожаловать в Coffee City!","color":"gold"}

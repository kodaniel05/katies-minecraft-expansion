# Katie's Minecraft Expansion

A personal Minecraft Java mod focused on adding new animals, foods, crops, decorative blocks, and small gameplay improvements.

The main purpose of this project is to experiment, learn Minecraft mod development, and gradually build a collection of features that make Minecraft feel more alive and customizable.

This project does not need to become one giant finished mod immediately. Features can be added one at a time whenever I have an idea or feel like creating something new.

---

## Project Information

| Setting | Value |
|---|---|
| Minecraft Version | 26.2 |
| Mod Loader | Fabric |
| Programming Language | Java |
| Java Version | 25 |
| IDE | IntelliJ IDEA |
| Development Assistant | Codex |
| Current Mod Version | 0.1.0 |
| Project Status | Initial setup |

---

## Main Goals

- Learn how Minecraft Java mods are structured.
- Add features one at a time without rushing.
- Create items and systems I would personally enjoy using.
- Keep different features organized so they can work together.
- Test the mod inside real Minecraft worlds.
- Maintain a record of ideas, progress, bugs, and completed features.
- Potentially separate features into individual mods later.

---

## Feature Categories

### Food and Cooking

Possible additions:

- New fruits
- New vegetables
- New meals
- Desserts
- Drinks
- Cooking ingredients
- Kitchen blocks
- New furnace or cooking systems

### Crops and Farming

Possible additions:

- Strawberries
- Blueberries
- Tomatoes
- Corn
- Rice
- Fruit trees
- New seeds
- Seasonal crops
- Improved animal farming

### Animals

Possible additions:

- Ducks
- Deer
- Butterflies
- Different dog breeds
- Additional cat variants
- Small birds
- Farm animals
- Fantasy animals

Animal features may include:

- Taming
- Breeding
- Custom food preferences
- Unique drops
- Custom sounds
- Different colors or variants
- Special behaviors
- Custom animations

### Decorative Blocks

Possible additions:

- Kitchen counters
- Cabinets
- Tables
- Chairs
- Shelves
- Animal beds
- Decorative wood variants
- New flowers
- Lamps
- Storage blocks

### Gameplay Improvements

Possible additions:

- Better pet interactions
- New crafting recipes
- More uses for existing Minecraft items
- Expanded farming
- Cooking progression
- Animal care systems
- New achievements
- Quality-of-life improvements

---

## Current Roadmap

### Version 0.1 — Project Setup

- [x] Install Java 25
- [x] Create Fabric 26.2 project
- [x] Open the project in IntelliJ IDEA
- [ ] Confirm the project builds successfully
- [ ] Launch the development Minecraft client
- [ ] Confirm the mod appears in Minecraft
- [ ] Create the first Git commit

### Version 0.2 — First Custom Item

- [ ] Add one custom food item
- [ ] Register the item
- [ ] Add an English display name
- [ ] Add a texture
- [ ] Add an item model
- [ ] Add the item to a creative inventory group
- [ ] Test the item in Minecraft

### Version 0.3 — First Recipe

- [ ] Add a crafting recipe
- [ ] Confirm the recipe appears in the recipe book
- [ ] Test the recipe in survival mode
- [ ] Add recipe data generation if helpful

### Version 0.4 — First Crop

- [ ] Add a seed item
- [ ] Add a crop block
- [ ] Add crop growth stages
- [ ] Add crop textures
- [ ] Add harvesting behavior
- [ ] Add crop drops
- [ ] Test planting and harvesting

### Version 0.5 — First Animal

- [ ] Choose the first animal
- [ ] Create the model
- [ ] Create the texture
- [ ] Register the entity
- [ ] Add health and attributes
- [ ] Add basic movement behavior
- [ ] Add spawning
- [ ] Add breeding behavior
- [ ] Add a spawn egg
- [ ] Test the animal in Minecraft

---

## Idea Backlog

Use this section for ideas that are not ready to be developed yet.

| Idea | Category | Priority | Difficulty | Status | Notes |
|---|---|---:|---:|---|---|
| Strawberry | Food/Crop | High | Easy | Planned | Good first crop |
| Strawberry pie | Food | Medium | Easy | Idea | Uses strawberries |
| Duck | Animal | High | Hard | Idea | Swim, follow seeds, lay eggs |
| Kitchen counter | Decoration | Medium | Medium | Idea | Multiple wood variants |
| Pet bed | Decoration | Low | Medium | Idea | Cats and dogs could sit nearby |
| Butterfly | Animal | Low | Hard | Idea | Several color variants |
| Blueberry bush | Crop | Medium | Medium | Idea | Could behave like sweet berries |

Priority options:

- High
- Medium
- Low

Status options:

- Idea
- Researching
- Planned
- In Progress
- Testing
- Completed
- Paused

---

## Feature Planning Template

Copy this section whenever beginning a new feature.

### Feature Name

**Category:**  
**Priority:**  
**Target Version:**  
**Status:** Idea

#### Purpose

Explain why this feature should exist and what it adds to Minecraft.

#### Intended Behavior

Describe exactly how the feature should work.

#### Required Files

- [ ] Registration class
- [ ] Java implementation
- [ ] Translation
- [ ] Texture
- [ ] Model
- [ ] Recipe
- [ ] Loot table
- [ ] Tags
- [ ] Data generation
- [ ] Client-side registration
- [ ] Sound
- [ ] Animation

#### Testing Checklist

- [ ] Project builds
- [ ] Minecraft launches
- [ ] Feature appears in the game
- [ ] Texture displays correctly
- [ ] Feature works in creative mode
- [ ] Feature works in survival mode
- [ ] Feature works after leaving and reopening the world
- [ ] No errors appear in the game log
- [ ] Existing features still work

#### Notes

Add implementation notes, useful links, errors, or future improvements here.

---

## Active Feature

### Feature

None yet.

### Current Task

Confirm that the untouched Fabric project builds and launches correctly.

### Next Action

Run:

```bash
./gradlew build
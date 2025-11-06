# Project Documentation

## Overview

Sistema de pizzaria implementado em Java que demonstra o uso dos padrões de projeto **Abstract Factory** e **Factory Method** trabalhando juntos. O projeto simula uma rede de pizzarias com lojas em diferentes regiões (Nova Iorque e Chicago), onde cada região utiliza ingredientes específicos para suas pizzas.

**Objetivo:** Demonstrar como separar a criação de produtos (pizzas) da criação de suas partes/ingredientes (massa, molho, queijo, etc.), permitindo que diferentes regiões tenham suas próprias variações sem modificar o código das pizzas.

**Última atualização:** Novembro 2025

## User Preferences

Preferred communication style: Simple, everyday language.

## System Architecture

### Design Patterns

O projeto implementa dois padrões de projeto fundamentais trabalhando em conjunto:

**1. Abstract Factory Pattern (Criação de Ingredientes)**
- Interface `PizzaIngredientFactory` define métodos para criar todos os tipos de ingredientes
- Fábricas concretas (`NYPizzaIngredientFactory`, `ChicagoPizzaIngredientFactory`) criam ingredientes específicos de cada região
- Cada fábrica retorna implementações concretas dos ingredientes (ex: NY usa `ThinCrustDough`, Chicago usa `ThickCrustDough`)

**2. Factory Method Pattern (Criação de Pizzas)**
- Classe abstrata `PizzaStore` define o método `orderPizza()` e declara o Factory Method `createPizza()`
- Subclasses concretas (`NYPizzaStore`, `ChicagoPizzaStore`) implementam `createPizza()` para instanciar pizzas regionais
- Cada store injeta a fábrica de ingredientes correta nas pizzas

### Structure

```
src/
├── ingredients/          # Interfaces e implementações de ingredientes
│   ├── Dough.java       # Interface para massa
│   ├── Sauce.java       # Interface para molho
│   ├── Cheese.java      # Interface para queijo
│   ├── Veggies.java     # Interface para vegetais
│   ├── Pepperoni.java   # Interface para pepperoni
│   ├── Clams.java       # Interface para frutos do mar
│   └── [implementations]# Implementações concretas (ThinCrustDough, etc.)
│
├── factories/           # Padrão Abstract Factory
│   ├── PizzaIngredientFactory.java
│   ├── NYPizzaIngredientFactory.java
│   └── ChicagoPizzaIngredientFactory.java
│
├── pizzas/              # Classe Pizza e subclasses
│   ├── Pizza.java       # Classe abstrata base
│   ├── CheesePizza.java
│   ├── ClamPizza.java
│   ├── VeggiePizza.java
│   └── PepperoniPizza.java
│
├── stores/              # Padrão Factory Method
│   ├── PizzaStore.java  # Classe abstrata
│   ├── NYPizzaStore.java
│   └── ChicagoPizzaStore.java
│
└── Main.java            # Demonstração do sistema

bin/                     # Arquivos compilados (.class)
```

### Key Architectural Decisions

**Separação de Responsabilidades:**
- **PizzaStore:** Responsável por criar pizzas (Factory Method)
- **PizzaIngredientFactory:** Responsável por criar ingredientes (Abstract Factory)
- **Pizza:** Contém a lógica de preparação, mas delega a criação de ingredientes para a fábrica

**Extensibilidade:**
- Novas regiões podem ser adicionadas criando uma nova fábrica de ingredientes e uma nova store
- Novos tipos de pizza podem ser adicionados sem modificar as fábricas existentes
- Novos ingredientes podem ser adicionados estendendo as interfaces e implementando nas fábricas

### Regional Variations

**Nova Iorque:**
- Massa: Thin Crust (fina e crocante)
- Molho: Marinara
- Queijo: Reggiano
- Vegetais: Garlic, Onion, Mushroom, Red Pepper
- Frutos do mar: Fresh Clams

**Chicago:**
- Massa: Thick Crust (grossa, estilo deep dish)
- Molho: Plum Tomato
- Queijo: Mozzarella
- Vegetais: Black Olives, Spinach, Eggplant
- Frutos do mar: Frozen Clams

## External Dependencies

**Linguagem:** Java 17+ (GraalVM)

**Build e Execução:**
- Compilação: `javac` (Java Compiler)
- Execução: `java` (Java Runtime)
- Workflow configurado para compilar automaticamente todos os arquivos e executar o Main

**Sem dependências externas** - projeto utiliza apenas bibliotecas padrão do Java (java.lang)
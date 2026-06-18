# most_effective_chess_opening

Find out the most effect chess opening by win rate so I can win more elo points.

## Source Feature Definition

Each row represents a single game.

- id - UID
- rated - TRUE/FALSE if game is rated (playing a bullet, blitz, rapid or classical)
- created_at - the timestamp in milliseconds when the game created.
- last_move_at - the timestamp in milliseconds when the game ended
- turns - the total number of turns until end of game.
- victory_status - method of victory
- winner - which side won or drew.
- increment_code - time control of the game. Base+Increment and the values are in seconds (e.g, 600+0 = 10 minutes and 0 seconds bonus time added to a player's clock after they complete a move)
- white_id - white's username
- white_rating - white's lichess elo rating
- black_id - black's username
- black_rating - black's lichess elo rating
- moves - Moves recorded made by black and white.
- opening_eco - classification system used to identify specific chess opening played in a game. ([more detail](https://en.wikipedia.org/wiki/Encyclopaedia_of_Chess_Openings))
- opening_name - human-readable title of the chess opening.
- opening_ply - moves made by black or white played before the game left the known opening theory database.

## Star Schema

Recommended by Microsoft as the standard to approach data modelling for analytical reporting and Power BI.

```mermaid
erDiagram

    dim_opening      ||--o{ fact_game : classifies
    dim_elo_band     ||--o{ fact_game : buckets
    dim_time_control ||--o{ fact_game : buckets

    dim_elo_band     ||--o{ fact_opening_position : buckets
    dim_time_control ||--o{ fact_opening_position : buckets

    fact_game {
        string game_id PK
        int opening_id FK
        int white_elo
        int black_elo
        int elo_band_id FK
        int time_control_id FK
        string result
        date played_on
    }

    fact_opening_position {
        string parent_key
        int parent_ply
        string reply
        int elo_band_id FK
        int time_control_id FK
        int games
        int white_wins
        int black_wins
        int draws
    }

    dim_opening {
        int opening_id PK
        string eco
        string name
        string family
    }

    dim_elo_band {
        int elo_band_id PK
        string label
        int min_elo
        int max_elo
    }

    dim_time_control {
        int time_control_id PK
        string category
        int base_seconds
        int increment_seconds
    }


```

## Architecture

Read left to right: data comes in --> Java ETL process --> relational database (thinking of using Postgres) --> Power BI (or more exciting to use JavaFX instead and learn how to utilize it)

The models are immutable so that, once a game is loaded in from the csv file, its data reference can never change as it's passed through Game's list and analyzer.

```mermaid
flowchart LR

    Source["games.csv (Kaggle, Chess Game Dataset)"]

    subgraph ETL["Java ETL"]
        direction TB
        CSV["CsvLoader"]
        Model["GameObjects"]
        Analyzer["OpeningAnalyzer"]
        CSV --> Model
        Model --> Analyzer
        Analyzer --> Rows
    end

    subgraph RelationalDB["PostgreSQL"]
        Fact["fact_game<br/>fact_opening_position"]
        Dim["dim_opening<br/>dim_elo_band<br/>dim_time_control"]
    end

    BI["Power BI or JavaFX"]

    Source --> CSV
    Rows --> Fact
    Rows --> Dim
    Fact --> BI
    Dim --> BI
    


```

#### Citation

Mitchell J. (datasnaek). Chess Game Dataset (Lichess), Version 1 https://www.kaggle.com/datasets/datasnaek/chess, 2017. Kaggle
Lichess. (n.d.). Frequently asked questions. Retrieved June 17, 2026, from https://lichess.org/faq#time-controls
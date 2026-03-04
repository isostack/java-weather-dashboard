# Wx - Java Weather Dashboard

A desktop weather application built in Java/JavaFX that combines **7-day forecast** and **5-day historical weather** data for any U.S. ZIP code.

## Resume Showcase

- Built a JavaFX desktop app using an MVC-style structure (`WxMain`, `WxController`, `WxModel`).
- Integrated two external APIs (OpenWeather + Weatherbit) and normalized their responses into a single UI flow.
- Implemented robust ZIP-code lookup and user feedback for invalid searches.
- Parsed and transformed JSON weather payloads into user-friendly daily summaries (conditions, highs/lows, icons, dates).
- Added unit tests (`WxModelTest`) for location lookup, data validity ranges, conditions, icon URLs, and date formatting.
- Secured credentials by supporting environment variables and an untracked local secrets file.

## Features

- ZIP code search for city-level weather
- 7-day forecast view
- 5-day historical view
- Dynamic weather icons and condition labels
- Scene switching between forecast and historical dashboards

## Tech Stack

- Java
- JavaFX (FXML-based UI)
- Gson (JSON parsing)
- JUnit (tests)
- OpenWeather Geocoding + One Call APIs
- Weatherbit Historical Daily API

## Project Structure

- `WxMain.java`: JavaFX application entry point
- `WxController.java`: UI event handling + scene orchestration
- `WxModel.java`: API calls, parsing, weather data transformation
- `WxView.fxml`, `WxView2.fxml`: Forecast and historical UI layouts
- `WxModelTest.java`: Model-layer test coverage
- `wx-secrets.example.properties`: Example local secrets template

## Setup

1. Create a local secrets file from the example:
   - Copy `wx-secrets.example.properties` to `wx-secrets.properties`
2. Add API keys:
   - `OPENWEATHER_API_KEY=...`
   - `WEATHERBIT_API_KEY=...`
3. Alternatively, set the same keys as environment variables.

## Run

This project is source-based (no build file included). Run with your IDE or compile manually with JavaFX + Gson on the classpath/module-path.

Main class:

- `WxMain`

## Testing

Test class:

- `WxModelTest`

Note: Tests call live weather APIs, so they require valid keys and network access.

## Notes

- `wx-secrets.properties` is gitignored to keep credentials out of version control.
- Weather icons are loaded from OpenWeather icon URLs.

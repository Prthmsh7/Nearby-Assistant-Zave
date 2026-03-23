# Zave Android Assignment - Nearby Shopping Assistant

## Assignment Goal

Build an **Android app using Jetpack Compose** that helps users discover nearby stores for a searched product using **Google APIs and Firebase** with minimal backend work.

The app must integrate:

- Gmail Login (Firebase Auth)
- Google Places API (to get nearby stores)
- Firebase Remote Config (to control search radius or featured category)
- Local Storage (Room / SharedPreferences)
- Efficient Image Loading (Glide / Coil)
- Location Permission + Maps Integration

The goal is to simulate a **modern shopping discovery experience** with real API data, but without building your own backend.

## What You’ll Build

An **Android app built entirely with Jetpack Compose** that:

- Lets users sign in with Gmail
- Detects current location
- Lets them search for a product or brand (e.g., “Shoes”, “Laptop”)
- Shows nearby stores related to that query (via Google Places API)
- Displays store details, distance, and logo
- Uses Firebase Remote Config to change app behavior dynamically (e.g., default radius, featured category)
- Saves recent searches locally for offline recall

## APIs You’ll Use

### Google Places API

To search nearby stores (e.g., electronics, grocery, clothing)

**Endpoints:**

- `place/nearbysearch`
- `place/details`

**Documentation:** https://developers.google.com/maps/documentation/places/web-service/overview

### Firebase Auth

For login with Gmail (Google Sign-In)

### Firebase Remote Config

To control settings like:

- Default radius (e.g., 3 km or 5 km)
- Featured category (e.g., Electronics / Fashion)
- App banner text

### Firebase Firestore (optional)

To store favourites or search history online (optional; use local if preferred)

**No custom backend APIs are required.**

## Required App Components

### 1. Authentication Screen

- Google Sign-In via Firebase
- Store user info locally (name, email, profile image)
- Built with **Jetpack Compose** UI elements

### 2. Home Screen

- Search bar (text input for product or category)
- Button to trigger nearby store search
- Show featured banner (from Firebase Remote Config)
- Display last 3 searches (from local storage)
- Designed using **Compose layouts**

### 3. Search Results Screen

- List of nearby stores (name, distance, type, image)
- Click to view details on a map or open Google Maps directly
- Uses Google Places API for results
- Cache results locally for offline access
- Implemented with **LazyColumn**, **Card**, and **Image** composables for smooth UI rendering

### 4. Settings Screen

- Allow changing search radius (overrides Remote Config)
- Toggle “use location automatically”
- Show Remote Config values for debugging
- Compose-based toggle switches, sliders, and text displays

## Local Data Handling

Use **Room Database** or **SharedPreferences** to store:

- User info
- Last known location
- Last 5 search queries
- Cached results (store name, location, type)

This ensures the app works even if offline or when API quota limits hit.

## Firebase Remote Config Parameters

| Parameter | Type | Example | Description |
| --- | --- | --- | --- |
| `default_radius_km` | Number | 3 | Default search radius |
| `featured_category` | String | `"electronics"` | Featured search category |
| `banner_message` | String | `"Explore deals near you!"` | Top banner message |

## Technical Requirements

| Feature | Tech |
| --- | --- |
| **Language** | Kotlin |
| **Architecture** | MVVM + Repository |
| **UI** | **Jetpack Compose (mandatory)** |
| **Auth** | Firebase Auth (Google Sign-In) |
| **Remote Config** | Firebase Remote Config SDK |
| **Database** | Room / SharedPreferences |
| **API Integration** | Retrofit (for Google Places) |
| **Image Loading** | Glide / Coil |
| **Location** | Fused Location Provider + Maps SDK |

## Example User Flow

1. User opens app → Logs in with Gmail
2. App requests location permission
3. User types “Electronics” → App calls Google Places Nearby Search
4. Results show stores like “Croma”, “Reliance Digital”, etc.
5. Each store shows name, distance, type, and image
6. On tap, user can open store on Google Maps
7. Banner text and default radius come from Firebase Remote Config
8. App caches last search locally

## Example API Call

**Request (Retrofit)**

```
GET https://maps.googleapis.com/maps/api/place/nearbysearch/json
?location=12.935,77.614
&radius=3000
&type=store
&keyword=electronics
&key=YOUR_API_KEY

```



**Response (simplified)**

```json
{
  "results": [
    {
      "name": "Croma",
      "vicinity": "Koramangala",
      "geometry": { "location": { "lat": 12.933, "lng": 77.616 } },
      "rating": 4.3,
      "icon": "https://maps.gstatic.com/mapfiles/place_api/icons/shopping-71.png"
    }
  ]
}

```

## Bonus Ideas

- “Save Store” feature using Firestore
- “Get Directions” with Maps Intent
- “Nearby Offers” section powered by Remote Config
- Animated marker display on Google Maps
- **Compose animations or transitions for list and map interactions**

## Testing Requirements

- Login with Gmail
- Search for a product or category
- Show nearby stores sorted by distance
- Modify Remote Config and verify app updates dynamically
- Test offline mode (cached results visible)
- Handle “no results found” gracefully
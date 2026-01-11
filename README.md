# How to run the project?

Open the `app/src/main/res/values/strings.xml` file, place your Google News API key

and replace the value of the `news_api_key` string resource with your key:

```xml
<string name="news_api_key">YOUR_API_KEY</string>
```

## Why in strings.xml and not BuildConfig?

To make it easier for you to test the app with your own API key without changing the code or going through
build configurations as I assume most users will open their IDE and run the app directly.

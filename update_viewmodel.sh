#!/bin/bash
sed -i 's/RetrofitClient.supabaseService.insertSegment(/supabaseService.saveStorySegment(/g' /app/applet/app/src/main/java/com/example/StoryViewModel.kt
sed -i '/apiKey = key,/d' /app/applet/app/src/main/java/com/example/StoryViewModel.kt
sed -i '/authorization = "Bearer $key",/d' /app/applet/app/src/main/java/com/example/StoryViewModel.kt

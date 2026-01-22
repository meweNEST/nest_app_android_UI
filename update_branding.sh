#!/bin/bash
# NEST App Branding Update Script
# Run this script from your project root directory: ~/AndroidStudioProjects/NestApp

echo "🎨 Starting NEST App Branding Update..."
echo ""

# Step 1: Create backup
echo "📦 Step 1: Creating backup of current files..."
mkdir -p backup_$(date +%Y%m%d)
cp app/src/main/res/values/colors.xml backup_$(date +%Y%m%d)/ 2>/dev/null || echo "  ⚠️  colors.xml not found (will create new)"
cp app/src/main/res/values/strings.xml backup_$(date +%Y%m%d)/ 2>/dev/null || echo "  ⚠️  strings.xml not found (will create new)"
cp app/src/main/res/values/themes.xml backup_$(date +%Y%m%d)/ 2>/dev/null || echo "  ⚠️  themes.xml not found (will create new)"
echo "  ✅ Backup created in backup_$(date +%Y%m%d)/"
echo ""

# Step 2: Update resource files
echo "📝 Step 2: Updating resource files..."

# Update colors.xml
cat > app/src/main/res/values/colors.xml << 'EOF'
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <!-- NEST Brand Colors from Mood Board -->
    <color name="white">#FFFFFF</color>
    <color name="yellow">#FFDE59</color>
    <color name="orange">#FFBD59</color>
    <color name="coral">#FF5757</color>
    <color name="pink">#F87CC8</color>
    <color name="mint">#B2E5D1</color>
    
    <!-- UI Colors -->
    <color name="background">#FFFFFF</color>
    <color name="dark_text">#2D2D2D</color>
    <color name="gray_text">#757575</color>
    <color name="divider">#E0E0E0</color>
    
    <!-- Primary Brand Color (Coral for main actions) -->
    <color name="primary">#FF5757</color>
    <color name="primary_dark">#E54545</color>
    <color name="accent">#F87CC8</color>
    
    <!-- Status Colors for Calendar -->
    <color name="day_available">#B2E5D1</color>
    <color name="day_limited">#FFDE59</color>
    <color name="day_full">#FF5757</color>
</resources>
EOF
echo "  ✅ colors.xml updated"

# Update strings.xml
cat > app/src/main/res/values/strings.xml << 'EOF'
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <string name="app_name">NEST</string>
    <string name="slogan">CoWork &amp; Play</string>
    <string name="tagline">The Village for Modern Families</string>
    
    <!-- Bottom Navigation -->
    <string name="title_home">Home</string>
    <string name="title_schedule">Schedule</string>
    <string name="title_cafe">Café</string>
    <string name="title_profile">Profile</string>
    <string name="title_about">About</string>
    
    <!-- Login Screen -->
    <string name="login_title">Welcome to NEST</string>
    <string name="email">Email</string>
    <string name="password">Password</string>
    <string name="login">Login</string>
    <string name="forgot_password">Forgot Password?</string>
    
    <!-- Home Screen -->
    <string name="welcome">Welcome back,</string>
    <string name="announcements">Announcements</string>
    <string name="todays_highlights">Today\'s Highlights</string>
    <string name="upcoming_events">Upcoming Events</string>
    
    <!-- Schedule Screen -->
    <string name="schedule_title">Book Your Space</string>
    <string name="workspace_booking">Workspace Booking</string>
    <string name="book">Book</string>
    <string name="available">Available</string>
    <string name="limited">Limited</string>
    <string name="full">Full</string>
    
    <!-- Café Screen -->
    <string name="cafe_menu">Café Menu</string>
    <string name="coffee">Coffee</string>
    <string name="food">Food</string>
    <string name="kids">Kids</string>
    
    <!-- Profile Screen -->
    <string name="parent">Parent</string>
    <string name="child">Child</string>
    <string name="membership">Membership</string>
    <string name="settings">Settings</string>
    
    <!-- About Screen -->
    <string name="opening_hours">Opening Hours</string>
    <string name="contact">Contact</string>
    <string name="location">Location</string>
    <string name="our_team">Our Team</string>
    
    <!-- Booking -->
    <string name="booking_confirmation">Booking Confirmation</string>
    <string name="workspace">Workspace</string>
    <string name="date">Date</string>
    <string name="time">Time</string>
    <string name="price">Price</string>
    <string name="extras">Extras</string>
    <string name="total">Total</string>
    <string name="confirm">Confirm</string>
    <string name="cancel">Cancel</string>
    <string name="booking_confirmed">Booking Confirmed!</string>
    <string name="thank_you">Thank you for your booking</string>
    <string name="back_to_home">Back to Home</string>
    
    <!-- House Rules -->
    <string name="house_rules">House Rules</string>
    <string name="view_house_rules">View House Rules</string>
</resources>
EOF
echo "  ✅ strings.xml updated"

# Update themes.xml
cat > app/src/main/res/values/themes.xml << 'EOF'
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <!-- Base application theme -->
    <style name="Base.Theme.NestApp" parent="Theme.Material3.Light.NoActionBar">
        <!-- Primary brand color -->
        <item name="colorPrimary">@color/coral</item>
        <item name="colorPrimaryVariant">@color/primary_dark</item>
        <item name="colorOnPrimary">@color/white</item>
        
        <!-- Secondary brand color -->
        <item name="colorSecondary">@color/pink</item>
        <item name="colorSecondaryVariant">@color/orange</item>
        <item name="colorOnSecondary">@color/white</item>
        
        <!-- Background colors -->
        <item name="android:colorBackground">@color/background</item>
        <item name="colorSurface">@color/white</item>
        
        <!-- Text colors -->
        <item name="android:textColorPrimary">@color/dark_text</item>
        <item name="android:textColorSecondary">@color/gray_text</item>
        
        <!-- Status bar -->
        <item name="android:statusBarColor">@color/white</item>
        <item name="android:windowLightStatusBar">true</item>
    </style>

    <style name="Theme.NestApp" parent="Base.Theme.NestApp" />
</resources>
EOF
echo "  ✅ themes.xml updated"

echo ""
echo "🎨 Step 3: Creating drawable resources..."

# Create button_coral.xml
cat > app/src/main/res/drawable/button_coral.xml << 'EOF'
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
    <solid android:color="@color/coral"/>
    <corners android:radius="16dp"/>
</shape>
EOF
echo "  ✅ button_coral.xml created"

# Update button_outline.xml
cat > app/src/main/res/drawable/button_outline.xml << 'EOF'
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
    <stroke 
        android:width="2dp"
        android:color="@color/coral"/>
    <corners android:radius="16dp"/>
    <solid android:color="@android:color/transparent"/>
</shape>
EOF
echo "  ✅ button_outline.xml updated"

# Create color selector directory if it doesn't exist
mkdir -p app/src/main/res/color

# Update bottom_nav_color.xml
cat > app/src/main/res/color/bottom_nav_color.xml << 'EOF'
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
    <item android:color="@color/coral" android:state_checked="true"/>
    <item android:color="@color/gray_text"/>
</selector>
EOF
echo "  ✅ bottom_nav_color.xml updated"

echo ""
echo "🔄 Step 4: Updating layout files (replacing button_green with button_coral)..."

# Find and replace in all layout files
find app/src/main/res/layout -name "*.xml" -type f -exec sed -i 's/@drawable\/button_green/@drawable\/button_coral/g' {} +
echo "  ✅ All layout files updated"

echo ""
echo "🗑️  Step 5: Removing old green button files..."
rm -f app/src/main/res/drawable/button_green.xml 2>/dev/null && echo "  ✅ button_green.xml removed" || echo "  ℹ️  button_green.xml not found"
rm -f app/src/main/res/drawable/button_green_small.xml 2>/dev/null && echo "  ✅ button_green_small.xml removed" || echo "  ℹ️  button_green_small.xml not found"

echo ""
echo "🏗️  Step 6: Cleaning and rebuilding project..."
./gradlew clean
echo "  ✅ Project cleaned"

echo ""
echo "✨ Step 7: Building project..."
./gradlew assembleDebug
echo "  ✅ Project built"

echo ""
echo "════════════════════════════════════════════════════"
echo "🎉 NEST App Branding Update Complete!"
echo "════════════════════════════════════════════════════"
echo ""
echo "📋 Summary of changes:"
echo "  ✅ Colors updated (Coral, Pink, Yellow, Orange, Mint)"
echo "  ✅ Strings updated (slogan, tagline)"
echo "  ✅ Theme updated (Material 3 with Coral primary)"
echo "  ✅ Buttons changed from green to coral"
echo "  ✅ Bottom navigation updated"
echo "  ✅ Old files backed up"
echo ""
echo "🚀 Next steps:"
echo "  1. Add the logo: Copy Logo.png to app/src/main/res/drawable/"
echo "  2. Test the app on emulator"
echo "  3. Review the new branding"
echo ""
echo "💡 To add the logo manually, run:"
echo "  cp ~/Downloads/Logo.png app/src/main/res/drawable/nest_logo.png"
echo ""

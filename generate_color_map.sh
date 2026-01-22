#!/bin/bash

# NEST App - Complete Color Mapping Generator
echo "🎨 NEST App Color Mapping Generator"
echo "===================================="

PROJECT_DIR="$HOME/AndroidStudioProjects/NestApp/app/src/main"
OUTPUT_FILE="$HOME/AndroidStudioProjects/NestApp/COLOR_MAPPING_REPORT.md"

# Create the report header
cat > "$OUTPUT_FILE" << 'HEADER'
# NEST App - Complete Color Usage Report

## Color Definitions (colors.xml)

| Color Name | Hex Value | Usage |
|------------|-----------|-------|
| white | #FFFFFF | Backgrounds, text on dark |
| yellow | #FFDE59 | Calendar limited days |
| orange | #FFBD59 | Warm accents |
| coral | #FF5757 | Accent color, calendar full |
| pink | #F87CC8 | Secondary accents |
| mint | #B2E5D1 | Calendar available days |
| green | #7CAE7A | PRIMARY - All action buttons |
| green_dark | #6B9C69 | Primary dark variant |
| dark_text | #2D2D2D | Main text color |
| gray_text | #757575 | Secondary text |
| divider | #E0E0E0 | Divider lines |

---

## Color Usage by File

HEADER

echo "📁 Scanning layout files..."

# Scan all layout XML files
find "$PROJECT_DIR/res/layout" -name "*.xml" 2>/dev/null | sort | while read file; do
    filename=$(basename "$file")
    echo "" >> "$OUTPUT_FILE"
    echo "### 📄 $filename" >> "$OUTPUT_FILE"
    echo "" >> "$OUTPUT_FILE"
    echo "| Line | Component | Attribute | Color |" >> "$OUTPUT_FILE"
    echo "|------|-----------|-----------|-------|" >> "$OUTPUT_FILE"
    
    grep -n "@color/\|#[0-9A-Fa-f]\{6,8\}" "$file" | while IFS=: read line_num line_content; do
        # Extract color value
        if echo "$line_content" | grep -q "@color/"; then
            color=$(echo "$line_content" | grep -o '@color/[a-z_]*' | head -1)
        else
            color=$(echo "$line_content" | grep -o '#[0-9A-Fa-f]\{6,8\}' | head -1)
        fi
        
        # Extract attribute
        attr=$(echo "$line_content" | sed 's/.*\(android:[a-zA-Z]*\|app:[a-zA-Z]*\)=.*/\1/')
        
        # Get component from previous lines
        comp=$(awk -v ln=$line_num 'NR<=ln && /<[A-Z]|<com\.|<androidx\./ {c=$0} NR==ln {print c}' "$file" | sed 's/.*<\([^ >]*\).*/\1/' | sed 's/.*\.\([^.]*\)$/\1/')
        
        echo "| $line_num | $comp | $attr | \`$color\` |" >> "$OUTPUT_FILE"
    done
done

echo "🎨 Scanning drawable files..."

# Scan drawable files
find "$PROJECT_DIR/res/drawable" -name "*.xml" 2>/dev/null | sort | while read file; do
    filename=$(basename "$file")
    
    if grep -q "@color/\|#[0-9A-Fa-f]\{6,8\}" "$file"; then
        echo "" >> "$OUTPUT_FILE"
        echo "### 🎨 $filename" >> "$OUTPUT_FILE"
        echo "" >> "$OUTPUT_FILE"
        echo "| Line | Attribute | Color |" >> "$OUTPUT_FILE"
        echo "|------|-----------|-------|" >> "$OUTPUT_FILE"
        
        grep -n "android:color\|android:tint" "$file" | while IFS=: read line_num line_content; do
            if echo "$line_content" | grep -q "@color/"; then
                color=$(echo "$line_content" | grep -o '@color/[a-z_]*')
            else
                color=$(echo "$line_content" | grep -o '#[0-9A-Fa-f]\{6,8\}')
            fi
            
            attr=$(echo "$line_content" | sed 's/.*android:\([^=]*\)=.*/\1/')
            echo "| $line_num | $attr | \`$color\` |" >> "$OUTPUT_FILE"
        done
    fi
done

echo "" >> "$OUTPUT_FILE"
echo "---" >> "$OUTPUT_FILE"
echo "## 🎯 Quick Fix Guide" >> "$OUTPUT_FILE"
echo "" >> "$OUTPUT_FILE"
echo "**Login button:** Change \`colorPrimary\` in themes.xml" >> "$OUTPUT_FILE"
echo "**Book buttons:** Change button_coral.xml" >> "$OUTPUT_FILE"
echo "**Bottom nav:** Change bottom_nav_color.xml" >> "$OUTPUT_FILE"

echo ""
echo "✅ Report generated: $OUTPUT_FILE"
cat "$OUTPUT_FILE"

# SonarQube Setup Guide for Code Metrics Analysis

**Project:** Flight Reservation System  
**Date:** March 3, 2026  
**Purpose:** Measure code quality metrics BEFORE and AFTER design pattern implementation

---

sqa_315103579265e97d4ece7954a7d6408975431184

## 🚀 Quick Start (Docker Method - Recommended)

### Prerequisites
- Docker installed (check with `docker --version`)
- Maven installed (check with `mvn --version`)
- Java 11 installed (check with `java -version`)

---

## Step 1: Start SonarQube Server

```bash
# Pull and run SonarQube in Docker
docker run -d --name sonarqube -p 9000:9000 sonarqube:latest

# Wait ~2 minutes for SonarQube to start
echo "Waiting for SonarQube to start..."
sleep 120
```

**Check if running:**
```bash
docker ps | grep sonarqube
```

---

## Step 2: Access SonarQube Web Interface

Open browser: **http://localhost:9000**

**Default Login:**
- Username: `admin`
- Password: `admin`
- (You'll be prompted to change password on first login)

---

## Step 3: Create Authentication Token

1. Login to SonarQube
2. Click on **User Profile** (top right, click on 'A')
3. Go to **Security** tab
4. Under "Generate Tokens":
   - Name: `flight-reservation-token`
   - Type: User Token
   - Click **Generate**
5. **COPY THE TOKEN** (you won't see it again!)

Example token: `squ_a1b2c3d4e5f6g7h8i9j0k1l2m3n4o5p6q7r8s9t0`

---

## Step 4: Run First Analysis (BEFORE Patterns)

```bash
# Navigate to project directory
cd "/home/sohailtsm/M Tech Contents/SEM II/SE/Activities/Take Home Activity 2/Reservation-System-Starter"

# Compile the project
mvn clean compile test-compile

# Run SonarQube analysis (replace YOUR_TOKEN with actual token)
mvn sonar:sonar \
  -Dsonar.projectKey=flight-reservation \
  -Dsonar.projectName="Flight Reservation System" \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.token=YOUR_TOKEN
```

---

## Step 5: View Results in Browser

1. Go to **http://localhost:9000**
2. Click on **Projects**
3. Select **Flight Reservation System**

You'll see:
- **Bugs** 🐛
- **Vulnerabilities** 🔒
- **Code Smells** 👃
- **Coverage** 📊
- **Duplications** 📋
- **Security Hotspots** 🔥

---

## 📊 Metrics to Record for Your Report

### Main Dashboard Metrics:
1. **Bugs** - Count
2. **Vulnerabilities** - Count
3. **Code Smells** - Count
4. **Coverage** - Percentage
5. **Duplications** - Percentage
6. **Technical Debt** - Time (days/hours)
7. **Reliability Rating** - A to E
8. **Security Rating** - A to E
9. **Maintainability Rating** - A to E
10. **Lines of Code** - Total

### Detailed Metrics (Click on each):
- **Complexity** - Cyclomatic complexity
- **Cognitive Complexity**
- **Comment Lines** - %
- **Duplicated Blocks**

---

## 📸 Taking Screenshots for Report

### Required Screenshots:

**1. Main Dashboard:**
- Overall project health
- All ratings visible

**2. Issues Tab:**
- Filter by: Bugs
- Filter by: Code Smells
- Filter by: Vulnerabilities

**3. Measures Tab:**
- Complexity metrics
- Size metrics
- Duplication metrics

**4. Code Tab:**
- Show specific problematic files
- Highlight code smells

---

## 💾 Export Metrics Data

### Method 1: Manual Copy
From the SonarQube dashboard, manually note down:
```
=== BEFORE PATTERN IMPLEMENTATION ===
Date: [DATE]
Bugs: [NUMBER]
Vulnerabilities: [NUMBER]
Code Smells: [NUMBER]
Coverage: [%]
Duplications: [%]
Technical Debt: [TIME]
Lines of Code: [NUMBER]
Cyclomatic Complexity: [NUMBER]
Cognitive Complexity: [NUMBER]
Reliability Rating: [A-E]
Security Rating: [A-E]
Maintainability Rating: [A-E]
```

### Method 2: API Export (Advanced)
```bash
# Get project metrics via API
curl -u YOUR_TOKEN: \
  "http://localhost:9000/api/measures/component?component=flight-reservation&metricKeys=bugs,vulnerabilities,code_smells,coverage,duplicated_lines_density,sqale_index,ncloc,complexity,cognitive_complexity" \
  | jq '.' > before_metrics.json
```

---

## 🔄 After Implementing Design Patterns

1. **Implement your design patterns**
2. **Commit your changes to git**
3. **Run analysis again:**

```bash
mvn clean compile test-compile

mvn sonar:sonar \
  -Dsonar.projectKey=flight-reservation \
  -Dsonar.projectName="Flight Reservation System" \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.token=YOUR_TOKEN \
  -Dsonar.branch.name=after-patterns
```

4. **Compare metrics** (SonarQube shows history automatically)

---

## 📊 Comparison Table Template

| Metric | Before | After | Change | % Change |
|--------|--------|-------|--------|----------|
| **Bugs** | ??? | ??? | ??? | ???% |
| **Vulnerabilities** | ??? | ??? | ??? | ???% |
| **Code Smells** | ??? | ??? | ??? | ???% |
| **Coverage** | ???% | ???% | ??? | ??? pts |
| **Duplications** | ???% | ???% | ??? | ??? pts |
| **Technical Debt** | ??? | ??? | ??? | ???% |
| **Complexity** | ??? | ??? | ??? | ???% |
| **Cognitive Complexity** | ??? | ??? | ??? | ???% |
| **Reliability Rating** | ??? | ??? | ??? | - |
| **Security Rating** | ??? | ??? | ??? | - |
| **Maintainability Rating** | ??? | ??? | ??? | - |
| **Lines of Code** | ??? | ??? | ??? | ???% |

---

## 🛠️ Troubleshooting

### SonarQube not starting?
```bash
# Check Docker logs
docker logs sonarqube

# Restart container
docker restart sonarqube

# Stop and remove, then start fresh
docker stop sonarqube
docker rm sonarqube
docker run -d --name sonarqube -p 9000:9000 sonarqube:latest
```

### Analysis fails?
```bash
# Make sure project compiles first
mvn clean compile

# Check if SonarQube is running
curl http://localhost:9000/api/system/status

# Verify token is correct
```

### Port 9000 already in use?
```bash
# Use different port
docker run -d --name sonarqube -p 9001:9000 sonarqube:latest

# Update sonar.host.url to http://localhost:9001
```

---

## 🎯 Expected Metrics (Baseline Prediction)

Based on the code review, expect:

**Likely Issues:**
- **Code Smells:** 20-40 (indentation, missing docs, complexity)
- **Bugs:** 0-5 (code looks relatively clean)
- **Vulnerabilities:** 0-2 (minimal security risks)
- **Coverage:** 40-60% (has some tests)
- **Duplications:** 0-5% (minimal duplication)
- **Technical Debt:** 1-3 hours
- **Complexity:** Medium (some methods have high complexity)

**After Patterns (Expected):**
- **Code Smells:** 10-25 (reduced, better structure)
- **Coverage:** Need to add tests for new classes
- **Complexity:** Lower per method
- **Maintainability:** Better rating

---

## 📝 Analysis Tips for Your Report

### For Each Metric Change, Explain:

**1. What Changed:**
```
"Code Smells decreased from 35 to 22 (-37%)"
```

**2. Why It Changed:**
```
"The Strategy Pattern eliminated duplicated payment logic in FlightOrder.java,
reducing the 'Duplicated Code' smell. The Factory Pattern removed the complex
switch statement in PassengerPlane constructor, reducing cyclomatic complexity."
```

**3. Evidence:**
```
"See screenshot showing FlightOrder.java code smells before (8) and after (3).
The 'Long Method' smell was resolved by extracting payment strategies into
separate classes."
```

---

## 🎨 Alternative: SonarCloud (No Docker Required)

If Docker doesn't work, use SonarCloud (free for open source):

1. Go to **https://sonarcloud.io**
2. Sign in with GitHub
3. Click **Analyze new project**
4. Select your repository
5. Follow setup instructions
6. Run: `mvn sonar:sonar -Dsonar.organization=YOUR_ORG -Dsonar.token=YOUR_TOKEN`

---

## 🔧 Quick Commands Cheat Sheet

```bash
# Start SonarQube
docker run -d --name sonarqube -p 9000:9000 sonarqube:latest

# Run analysis BEFORE
mvn clean compile test-compile
mvn sonar:sonar -Dsonar.token=YOUR_TOKEN

# View results
firefox http://localhost:9000

# Stop SonarQube when done
docker stop sonarqube

# Clean up completely
docker rm sonarqube
```

---

## 📦 Complete Workflow

```bash
# === STEP 1: Start SonarQube ===
docker run -d --name sonarqube -p 9000:9000 sonarqube:latest
sleep 120

# === STEP 2: Get Token ===
# Open http://localhost:9000
# Login (admin/admin)
# Generate token from Security tab

# === STEP 3: Run BEFORE Analysis ===
cd "/home/sohailtsm/M Tech Contents/SEM II/SE/Activities/Take Home Activity 2/Reservation-System-Starter"
mvn clean compile test-compile
mvn sonar:sonar -Dsonar.token=YOUR_TOKEN

# === STEP 4: Record Metrics ===
# Take screenshots
# Export data

# === STEP 5: Implement Patterns ===
# ... code changes ...

# === STEP 6: Run AFTER Analysis ===
mvn clean compile test-compile
mvn sonar:sonar -Dsonar.token=YOUR_TOKEN

# === STEP 7: Compare Results ===
# View in SonarQube dashboard
# Create comparison table

# === STEP 8: Cleanup ===
docker stop sonarqube
docker rm sonarqube
```

---

## ✅ Checklist for Your Assignment

- [ ] Install Docker
- [ ] Start SonarQube container
- [ ] Login and create token
- [ ] Run BEFORE analysis
- [ ] Take screenshots (dashboard, issues, measures)
- [ ] Record all metrics in table
- [ ] Implement design patterns
- [ ] Run AFTER analysis
- [ ] Take new screenshots
- [ ] Record new metrics
- [ ] Create comparison table
- [ ] Write analysis explaining changes
- [ ] Stop SonarQube container

---

## 🎓 For Your Report

Include:
1. **Screenshots** of SonarQube dashboard (before/after)
2. **Metrics table** with numerical comparison
3. **Analysis** linking pattern implementation to metric improvements
4. **Code examples** showing specific improvements SonarQube detected

Example analysis:
> "SonarQube identified 8 code smells in FlightOrder.java before refactoring,
> including 'Too Many Methods' and 'Duplicated Code'. After implementing the
> Strategy Pattern, these reduced to 3 smells. The Cognitive Complexity of the
> payment processing method decreased from 15 to 4, as shown in the SonarQube
> detailed view."

---

**Good luck with your assignment! 🚀**

Need help? Check SonarQube docs: https://docs.sonarqube.org/latest/

*Last updated: March 3, 2026*

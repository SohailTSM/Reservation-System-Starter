# Code Metrics - BEFORE Pattern Implementation

**Project:** Flight Reservation System  
**Date:** March 3, 2026  
**Team:** 37  
**Analysis Tools:** CKJM Extended v2.10, SonarQube v26.2

---

## 📊 Object-Oriented Metrics (CKJM)

### Summary Table

| Class                 | WMC | DIT | NOC | CBO | RFC | LCOM | Ca  | Ce  | LOC | AMC       | Pattern Target  |
| --------------------- | --- | --- | --- | --- | --- | ---- | --- | --- | --- | --------- | --------------- |
| **FlightOrder** 🔴    | 13  | 2   | 0   | 7   | 39  | 64   | 1   | 7   | 231 | 16.62     | Strategy        |
| **ScheduledFlight**   | 11  | 2   | 0   | 8   | 18  | 9    | 3   | 5   | 140 | 11.45     | Adapter         |
| **Customer**          | 12  | 1   | 0   | 6   | 38  | 42   | 2   | 5   | 154 | 11.58     | -               |
| **Flight**            | 9   | 1   | 1   | 9   | 21  | 4    | 3   | 6   | 117 | 11.56     | Adapter         |
| **Order**             | 10  | 1   | 1   | 2   | 12  | 31   | 1   | 1   | 55  | 4.00      | -               |
| **Schedule**          | 8   | 1   | 0   | 5   | 30  | 0    | 1   | 4   | 112 | 12.88     | -               |
| **Airport**           | 8   | 1   | 0   | 4   | 9   | 8    | 4   | 0   | 91  | 9.75      | -               |
| **CreditCard**        | 5   | 1   | 0   | 1   | 10  | 0    | 1   | 0   | 58  | 9.60      | Strategy        |
| **Helicopter**        | 3   | 1   | 0   | 3   | 7   | 0    | 3   | 0   | 45  | 13.33     | Adapter/Factory |
| **Passenger**         | 2   | 1   | 0   | 0   | 3   | 0    | 0   | 0   | 12  | 4.50      | -               |
| **Paypal**            | 2   | 1   | 0   | 1   | 5   | 1    | 1   | 0   | 21  | 9.00      | Strategy        |
| **PassengerPlane** 🔴 | 1   | 1   | 0   | 3   | 6   | 0    | 3   | 0   | 86  | **82.00** | Adapter/Factory |
| **PassengerDrone**    | 1   | 1   | 0   | 3   | 5   | 0    | 3   | 0   | 25  | 23.00     | Adapter/Factory |

### Metric Definitions

| Metric   | Full Name                   | Description                | Threshold | Formula                   |
| -------- | --------------------------- | -------------------------- | --------- | ------------------------- |
| **WMC**  | Weighted Methods per Class  | Sum of method complexities | < 20      | Σ(complexity)             |
| **DIT**  | Depth of Inheritance Tree   | Inheritance depth          | 2-5       | Max depth                 |
| **NOC**  | Number of Children          | Direct subclasses          | < 10      | Count                     |
| **CBO**  | Coupling Between Objects    | Classes coupled            | < 5       | Dependencies              |
| **RFC**  | Response For a Class        | Methods invoked            | < 50      | Local + Called            |
| **LCOM** | Lack of Cohesion in Methods | Methods not sharing fields | < 20      | Pairs not sharing         |
| **Ca**   | Afferent Coupling           | Incoming dependencies      | -         | Classes depending on this |
| **Ce**   | Efferent Coupling           | Outgoing dependencies      | -         | Classes this depends on   |
| **LOC**  | Lines of Code               | Total lines                | < 200     | Line count                |
| **AMC**  | Average Method Complexity   | Avg complexity/method      | < 10      | Total / # methods         |

### Statistics Summary

| Metric   | Average | Min  | Max   | Std Dev |
| -------- | ------- | ---- | ----- | ------- |
| **WMC**  | 6.93    | 1    | 13    | 4.14    |
| **CBO**  | 4.07    | 0    | 9     | 2.70    |
| **RFC**  | 17.71   | 3    | 39    | 12.47   |
| **LCOM** | 15.43   | 0    | 64    | 19.53   |
| **LOC**  | 102.29  | 12   | 231   | 63.48   |
| **AMC**  | 21.26   | 4.00 | 82.00 | 23.18   |

### Critical Issues (OO Metrics)

#### 🔴 Extreme Complexity

- **PassengerPlane**: AMC = 82.00 (820% over threshold!)
  - 82-line switch statement in constructor
  - Target: **Adapter + Factory Pattern**

#### 🔴 Poor Cohesion

- **FlightOrder**: LCOM = 64 (320% over threshold)
  - Payment methods don't belong with order logic
  - Target: **Strategy Pattern**

- **Customer**: LCOM = 42 (210% over threshold)
  - Order creation mixed with customer data

#### 🔴 High Coupling

- **Flight**: CBO = 9 (180% over threshold)
- **ScheduledFlight**: CBO = 8 (160% over threshold)
- **FlightOrder**: CBO = 7 (140% over threshold)
  - Target: **Strategy Pattern** (will reduce CBO)

#### 🟡 High Response Set

- **FlightOrder**: RFC = 39 (78% of threshold)
- **Customer**: RFC = 38 (76% of threshold)

---

## 🔍 SonarQube Quality Metrics

### Overall Quality Gate: ✅ **PASSED**

| Metric                | Value     | Rating | Status |
| --------------------- | --------- | ------ | ------ |
| **Security**          | 0 issues  | A      | ✅     |
| **Reliability**       | 0 issues  | A      | ✅     |
| **Maintainability**   | 35 issues | A      | ⚠️     |
| **Security Hotspots** | 2 issues  | E      | ⚠️     |
| **Coverage**          | 0.0%      | -      | ⚠️     |
| **Duplications**      | 0.0%      | -      | ✅     |
| **Lines of Code**     | 601       | -      | -      |
| **Technical Debt**    | 184 min   | -      | ⚠️     |

### Code Smells by Severity

| Severity     | Count  | Effort      |
| ------------ | ------ | ----------- |
| **CRITICAL** | 5      | 25 min      |
| **MAJOR**    | 9      | 74 min      |
| **MINOR**    | 8      | 59 min      |
| **INFO**     | 13     | 26 min      |
| **Total**    | **35** | **184 min** |

### Issues by File (Top 10)

| File                    | Issues | Category | Primary Issues                                           |
| ----------------------- | ------ | -------- | -------------------------------------------------------- |
| **FlightOrder.java**    | 6      | MAIN     | Unused parameters (2), System.out (3), Unused method (1) |
| **PassengerPlane.java** | 3      | MAIN     | Public fields (3) - encapsulation violation              |
| **ScenarioTest.java**   | 10     | TEST     | Unnecessary public modifiers (8), Test structure (2)     |
| **Paypal.java**         | 2      | MAIN     | Missing constructor, public static field                 |
| **Customer.java**       | 1      | MAIN     | Redundant boolean expression                             |
| **Flight.java**         | 1      | MAIN     | String format issue                                      |
| **CreditCard.java**     | 1      | MAIN     | Use isEmpty() instead of length()                        |
| **PassengerDrone.java** | 1      | MAIN     | Unused private field                                     |
| **ScheduleTest.java**   | 3      | TEST     | Package naming, public modifiers                         |
| **Runner.java**         | 2      | MAIN     | Empty method, missing package                            |

### Pattern-Related Issues

#### Strategy Pattern (FlightOrder.java) - 6 Issues

1. **Unused method** `isOrderValid()` (MAJOR)
2. **Redundant expression** - always true (MAJOR)
3. **Unused parameter** `amount` in `payWithCreditCard()` (MAJOR)
4. **Unused parameter** `amount` in `payWithPayPal()` (MAJOR)
5. **System.out.println** usage × 3 (MAJOR) - should use logger
6. **High complexity** - payment logic embedded

#### Adapter Pattern (Aircraft Classes) - 4 Issues

1. **PassengerPlane.model** - public field (MINOR)
2. **PassengerPlane.passengerCapacity** - public field (MINOR)
3. **PassengerPlane.crewCapacity** - public field (MINOR)
4. **PassengerDrone.model** - unused field (MAJOR)

#### Factory Pattern (Aircraft) - 0 Direct Issues

- No SonarQube issues, but design problems exist (scattered validation)

---

## 🎯 Pattern Implementation Priorities

### Priority 1: Strategy Pattern (FlightOrder) 🔴

**Why:** Highest LCOM (64), Multiple SonarQube issues (6), High RFC (39)

**Current Metrics:**

- LCOM: 64 (worst in codebase)
- CBO: 7 (high coupling)
- RFC: 39 (many method calls)
- LOC: 231 (large class)
- AMC: 16.62 (high complexity)
- SonarQube Issues: 6

**Expected Improvements:**

- LCOM: 64 → ~10 (85% improvement)
- CBO: 7 → ~4 (43% reduction)
- RFC: 39 → ~20 (49% reduction)
- LOC: 231 → ~120 (48% reduction)
- SonarQube Issues: 6 → ~0 (100% resolution)

### Priority 2: Adapter Pattern (Aircraft) 🔴

**Why:** PassengerPlane AMC = 82.00 (worst complexity), Encapsulation violations

**Current Metrics:**

- PassengerPlane AMC: 82.00 (extreme!)
- PassengerPlane LOC: 86 (switch statement)
- SonarQube Issues: 4 (public fields, unused field)

**Expected Improvements:**

- AMC: 82.00 → ~5-10 (90% reduction!)
- Uniform interface across all aircraft
- SonarQube Issues: 4 → ~0 (100% resolution)

### Priority 3: Factory Pattern (Aircraft) 🟡

**Why:** Scattered creation logic, complements Adapter pattern

**Current Issues:**

- No centralized creation
- Validation in constructors
- Client knows concrete types

**Expected Improvements:**

- Centralized aircraft creation
- Consistent validation
- Reduced client coupling

---

## 📈 Expected Overall Impact

### OO Metrics Improvements

| Metric       | Before | After  | Change |
| ------------ | ------ | ------ | ------ |
| **Avg AMC**  | 21.26  | ~12.00 | -44%   |
| **Avg LCOM** | 15.43  | ~8.00  | -48%   |
| **Avg CBO**  | 4.07   | ~3.20  | -21%   |
| **Avg RFC**  | 17.71  | ~14.00 | -21%   |

### SonarQube Improvements

| Metric              | Before        | After         | Change |
| ------------------- | ------------- | ------------- | ------ |
| **Code Smells**     | 35            | ~16           | -54%   |
| **Technical Debt**  | 184 min       | ~60 min       | -67%   |
| **Maintainability** | A (35 issues) | A (16 issues) | Better |

---

## 📁 Related Documentation

- **UML Diagrams (Before):** `docs/UML/before/`
  - `strategy_pattern_before.puml`
  - `adapter_pattern_before.puml`
  - `factory_pattern_before.puml`

- **Raw Metrics Data:**
  - `oo_metrics_before.txt` - CKJM raw output
  - `sonarqube_issues_before.json` - SonarQube JSON export

- **Detailed Analysis:**
  - `OO_METRICS_SUMMARY.md` - Detailed OO metrics breakdown
  - `DESIGN_PATTERNS_ANALYSIS.md` - Pattern recommendations

---

## 🔧 Commands to Reproduce Metrics

### CKJM Metrics

```bash
mvn clean compile
bash run_ckjm.sh
```

### SonarQube Analysis

```bash
mvn sonar:sonar -Dsonar.token=YOUR_TOKEN
```

---

## 📝 Notes

- **Focus Areas:** FlightOrder (Strategy) and PassengerPlane (Adapter/Factory)
- **Quick Wins:** Remove public modifiers in test classes (13 issues)
- **Test Coverage:** Currently 0% - add tests after refactoring
- **Technical Debt:** 184 minutes (3.07 hours) of estimated work

---

**Generated by:** CKJM Extended v2.10 + SonarQube v26.2  
**Analysis Date:** March 3, 2026  
**Next Step:** Implement Strategy and Adapter patterns, then re-run metrics
